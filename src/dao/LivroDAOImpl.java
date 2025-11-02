package dao;

import model.Livro;
import util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAOImpl implements LivroDAO {

    @Override
    public void salvar(Livro livro) throws Exception {
        String sql = "INSERT INTO livros (nome) VALUES (?)";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, livro.getNome());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) livro.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public List<Livro> listar() throws Exception {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM livros";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Livro(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return lista;
    }

    @Override
    public Livro buscarPorId(int id) throws Exception {
        String sql = "SELECT id, nome FROM livros WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Livro(rs.getInt("id"), rs.getString("nome"));
            }
        }
        return null;
    }
}
