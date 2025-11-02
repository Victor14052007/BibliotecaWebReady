package dao;

import model.Usuario;
import java.util.List;

public interface UsuarioDAO {
    void salvar(Usuario usuario) throws Exception;
    List<Usuario> listar() throws Exception;
    Usuario buscarPorId(int id) throws Exception;
}
