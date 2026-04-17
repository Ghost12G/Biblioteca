package pe.edu.idat.gestion.app.ms.biblioteca.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.UsuarioResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.entity.Usuario;
import pe.edu.idat.gestion.app.ms.biblioteca.exception.ResourceNotFoundException;
import pe.edu.idat.gestion.app.ms.biblioteca.mapper.UsuarioMapper;
import pe.edu.idat.gestion.app.ms.biblioteca.repository.UsuarioRepository;
import pe.edu.idat.gestion.app.ms.biblioteca.service.UsuarioService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class UsuarioServiceImpl implements UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private UsuarioMapper usuarioMapper;
    
    @Override
    @Transactional(readOnly = true)
    public UsuarioResponse obtenerUsuarioPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        
        return usuarioMapper.toResponse(usuario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public UsuarioResponse obtenerUsuarioPorUsername(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + username));
        
        return usuarioMapper.toResponse(usuario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponse> obtenerTodosUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuarioMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public void cambiarEstadoUsuario(Long id, Integer estado) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        
        usuario.setEstado(estado);
        usuarioRepository.save(usuario);
        
        log.info("Estado del usuario actualizado: " + usuario.getUsername());
    }
}
