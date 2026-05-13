package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Usuario;
import vallegrande.edu.pe.model.UsuarioDAO;

import java.util.List;

public class UsuarioController {
    private UsuarioDAO dao;

    public UsuarioController() {
        dao = new UsuarioDAO();
    }

    public List<Usuario> obtenerUsuarios() {
        return dao.listar();
    }

    public boolean insertarUsuario(Usuario usuario) {
        return dao.insertar(usuario);
    }

    public boolean eliminarUsuario(int id) {
        return dao.eliminar(id);
    }

    public boolean actualizarUsuario(Usuario usuario) {
        return dao.actualizar(usuario);
    }

    public Usuario buscarUsuario(int id) {
        return dao.buscarPorId(id);
    }
}
