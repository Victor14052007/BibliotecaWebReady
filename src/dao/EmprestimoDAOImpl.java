package dao;

import model.Emprestimo;
import util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAOImpl implements EmprestimoDAO {
    @Override
    public void salvar(Emprestimo e) throws Exception {
        String sql = "INSERT INTO emprestimos (id_livro, id_usuario, data_emprestimo) VALUES (?, ?, NOW())";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getIdLivro());
            ps.setInt(2, e.getIdUsuario());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public List<Emprestimo> listar() throws Exception {
        List<Emprestimo> lista = new ArrayList<>();
        String sql = "SELECT id, id_livro, id_usuario, data_emprestimo FROM emprestimos";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Emprestimo e = new Emprestimo();
                e.setId(rs.getInt("id"));
                e.setIdLivro(rs.getInt("id_livro"));
                e.setIdUsuario(rs.getInt("id_usuario"));
                // data em texto simples - ajustar caso precise
                lista.add(e);
            }
        }
        return lista;
    }
}
