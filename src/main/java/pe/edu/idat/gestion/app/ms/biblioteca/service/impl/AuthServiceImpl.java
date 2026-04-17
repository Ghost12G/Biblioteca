package pe.edu.idat.gestion.app.ms.biblioteca.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.RegistroUsuarioRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Rol;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Usuario;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceConflictException;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.RolRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.UsuarioRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.security.JwtUtil;
import pe.edu.idat.gestion.app.ms.biblioteca.service.AuthService;

@Slf4j
@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;
    
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        try {
            Authentication authenticate = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword())
            );
            
            String token = jwtUtil.generateToken(authenticate);
            
            Usuario usuario = usuarioRepository.findByUsername(loginRequest.getUsername())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            
            return LoginResponse.builder()
                    .token(token)
                    .type("Bearer")
                    .idUsuario(usuario.getIdUsuario())
                    .nombre(usuario.getNombre())
                    .apellido(usuario.getApellido())
                    .username(usuario.getUsername())
                    .rol(usuario.getRol().getNombreRol())
                    .mensaje("Login exitoso")
                    .build();
            
        } catch (Exception e) {
            log.error("Error en login: " + e.getMessage());
            throw new RuntimeException("Credenciales inválidas");
        }
    }
    
    @Override
    public LoginResponse registro(RegistroUsuarioRequest registroRequest) {
        // Validar que el usuario no exista
        if (usuarioRepository.existsByUsername(registroRequest.getUsername())) {
            throw new ResourceConflictException("El username ya está registrado");
        }
        
        if (usuarioRepository.existsByEmail(registroRequest.getEmail())) {
            throw new ResourceConflictException("El email ya está registrado");
        }
        
        // Obtener el rol USUARIO (rol por defecto)
        Rol rolUsuario = rolRepository.findByNombreRol("USUARIO")
                .orElseThrow(() -> new RuntimeException("El rol USUARIO no existe en el sistema"));
        
        // Crear nuevo usuario
        Usuario nuevoUsuario = Usuario.builder()
                .nombre(registroRequest.getNombre())
                .apellido(registroRequest.getApellido())
                .email(registroRequest.getEmail())
                .username(registroRequest.getUsername())
                .password(passwordEncoder.encode(registroRequest.getPassword()))
                .codigoEstudiante(registroRequest.getCodigoEstudiante())
                .rol(rolUsuario)
                .estado(1)
                .build();
        
        usuarioRepository.save(nuevoUsuario);
        
        log.info("Usuario registrado: " + registroRequest.getUsername());
        
        // Generar token
        String token = jwtUtil.generateTokenFromUsername(nuevoUsuario.getUsername());
        
        return LoginResponse.builder()
                .token(token)
                .type("Bearer")
                .idUsuario(nuevoUsuario.getIdUsuario())
                .nombre(nuevoUsuario.getNombre())
                .apellido(nuevoUsuario.getApellido())
                .username(nuevoUsuario.getUsername())
                .rol(nuevoUsuario.getRol().getNombreRol())
                .mensaje("Registro exitoso")
                .build();
    }
}
