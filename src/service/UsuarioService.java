package service;

import dao.UsuarioDAO;
import dao.UsuarioDAOImpl;
import model.Usuario;

import java.util.List;

public class UsuarioService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    public void cadastrarUsuario(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) throw new Exception("Nome do usuario vazio");
        Usuario u = new Usuario(nome.trim());
        usuarioDAO.salvar(u);
    }

    public List<Usuario> listarUsuarios() throws Exception {
        return usuarioDAO.listar();
    }
}
