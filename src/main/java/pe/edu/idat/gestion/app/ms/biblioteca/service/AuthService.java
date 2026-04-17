package pe.edu.idat.gestion.app.ms.biblioteca.service;

import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginRequest;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.auth.LoginResponse;
import pe.edu.idat.gestion.app.ms.biblioteca.dto.request.RegistroUsuarioRequest;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);
    LoginResponse registro(RegistroUsuarioRequest registroRequest);
}
