package ui;

import service.LivroService;
import service.UsuarioService;
import service.EmprestimoService;
import model.Livro;
import model.Usuario;

import java.util.List;

public class TestMain {
    public static void main(String[] args) {
        try {
            LivroService ls = new LivroService();
            UsuarioService us = new UsuarioService();
            EmprestimoService es = new EmprestimoService();

            // cadastrar (teste)
            ls.cadastrarLivro("Teste - O Livro");
            us.cadastrarUsuario("Teste - Usuario");

            // listar e exibir
            List<Livro> livros = ls.listarLivros();
            System.out.println("Livros cadastrados:");
            for (Livro l : livros) System.out.println(l);

            List<Usuario> usuarios = us.listarUsuarios();
            System.out.println("\nUsuarios cadastrados:");
            for (Usuario u : usuarios) System.out.println(u);

            // emprestar primeiro livro para primeiro usuário
            if (!livros.isEmpty() && !usuarios.isEmpty()) {
                es.emprestar(livros.get(0).getId(), usuarios.get(0).getId());
                System.out.println("\nEmprestimo realizado com sucesso!");
            } else {
                System.out.println("\nCadastre livros e usuarios antes do emprestimo.");
            }

        } catch (Exception e) {
            System.out.println("Erro no teste: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
