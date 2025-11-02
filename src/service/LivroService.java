package service;

import dao.LivroDAO;
import dao.LivroDAOImpl;
import model.Livro;

import java.util.List;

public class LivroService {
    private final LivroDAO livroDAO = new LivroDAOImpl();

    public void cadastrarLivro(String nome) throws Exception {
        if (nome == null || nome.trim().isEmpty()) throw new Exception("Nome do livro vazio");
        Livro l = new Livro(nome.trim());
        livroDAO.salvar(l);
    }

    public List<Livro> listarLivros() throws Exception {
        return livroDAO.listar();
    }
}
