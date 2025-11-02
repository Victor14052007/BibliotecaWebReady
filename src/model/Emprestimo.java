package model;

import java.time.LocalDateTime;

public class Emprestimo {
    private int id;
    private int idLivro;
    private int idUsuario;
    private LocalDateTime dataEmprestimo;

    public Emprestimo() {}
    public Emprestimo(int idLivro, int idUsuario) {
        this.idLivro = idLivro;
        this.idUsuario = idUsuario;
        this.dataEmprestimo = LocalDateTime.now();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdLivro() { return idLivro; }
    public void setIdLivro(int idLivro) { this.idLivro = idLivro; }
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    public LocalDateTime getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDateTime dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    @Override
    public String toString() {
        return "Emprestimo{" + "id=" + id + ", idLivro=" + idLivro + ", idUsuario=" + idUsuario + ", data=" + dataEmprestimo + '}';
    }
}
