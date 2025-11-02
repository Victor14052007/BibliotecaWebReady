CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS livros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS emprestimos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_livro INT,
    id_usuario INT,
    data_emprestimo DATETIME DEFAULT NOW(),
    FOREIGN KEY (id_livro) REFERENCES livros(id) ON DELETE SET NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE SET NULL
);

-- dados iniciais de exemplo
INSERT INTO livros (nome) VALUES ('Harry Potter'), ('O Hobbit'), ('Dom Casmurro');
INSERT INTO usuarios (nome) VALUES ('Maria'), ('João'), ('Ana');

SELECT * FROM livros;
SELECT * FROM usuarios;
SELECT * FROM emprestimos;