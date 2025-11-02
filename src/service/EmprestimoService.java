package service;

import dao.EmprestimoDAO;
import dao.EmprestimoDAOImpl;
import dao.LivroDAOImpl;
import model.Emprestimo;
import model.Livro;

public class EmprestimoService {
    private final EmprestimoDAO emprestimoDAO = new EmprestimoDAOImpl();
    private final LivroDAOImpl livroDAO = new LivroDAOImpl();

    public void emprestar(int idLivro, int idUsuario) throws Exception {
        // Exemplo simples: só verifica se livro existe
        Livro l = livroDAO.buscarPorId(idLivro);
        if (l == null) throw new Exception("Livro nao encontrado");
        Emprestimo e = new Emprestimo(idLivro, idUsuario);
        emprestimoDAO.salvar(e);
    }
}
