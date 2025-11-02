package dao;

import model.Livro;
import java.util.List;

public interface LivroDAO {
    void salvar(Livro livro) throws Exception;
    List<Livro> listar() throws Exception;
    Livro buscarPorId(int id) throws Exception;
}
