package pe.edu.idat.gestion.app.ms.biblioteca.service;

import pe.edu.idat.gestion.app.ms.biblioteca.dto.response.UsuarioResponse;

import java.util.List;

public interface UsuarioService {
    UsuarioResponse obtenerUsuarioPorId(Long id);
    UsuarioResponse obtenerUsuarioPorUsername(String username);
    List<UsuarioResponse> obtenerTodosUsuarios();
    void cambiarEstadoUsuario(Long id, Integer estado);
}
