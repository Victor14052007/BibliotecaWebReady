package dao;

import model.Emprestimo;
import java.util.List;

public interface EmprestimoDAO {
    void salvar(Emprestimo e) throws Exception;
    List<Emprestimo> listar() throws Exception;
}
