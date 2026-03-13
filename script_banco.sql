-- Cria o banco de dados
CREATE DATABASE IF NOT EXISTS clinvet;
USE clinvet;

-- Tabela tutor
CREATE TABLE IF NOT EXISTS tutor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    email VARCHAR(100),
    endereco VARCHAR(200)
);

-- Tabela animal
CREATE TABLE IF NOT EXISTS animal (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    especie VARCHAR(30),
    raca VARCHAR(30),
    idade INT,
    cor VARCHAR(30),
    tutor_id INT NOT NULL,
    FOREIGN KEY (tutor_id) REFERENCES tutor(id) ON DELETE CASCADE
);

-- Tabela atendimento
CREATE TABLE IF NOT EXISTS atendimento (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data_hora DATETIME NOT NULL,
    sintomas TEXT,
    diagnostico TEXT,
    procedimentos TEXT,
    animal_id INT NOT NULL,
    FOREIGN KEY (animal_id) REFERENCES animal(id) ON DELETE CASCADE
);

-- Dados de exemplo (opcional, mas ajuda)
INSERT INTO tutor (nome, cpf, telefone, email, endereco) VALUES
('João da Silva', '123.456.789-00', '(11)99999-1234', 'joao@email.com', 'Rua das Flores, 123 - Centro, São Paulo/SP'),
('Maria Oliveira', '987.654.321-00', '(11)98888-5678', 'maria@email.com', 'Av. Paulista, 1500 - Bela Vista, São Paulo/SP'),
('Pedro Santos', '456.789.123-00', '(11)97777-4321', 'pedro@email.com', 'Rua Tamoios, 45 - Savassi, Belo Horizonte/MG');

INSERT INTO animal (nome, especie, raca, idade, cor, tutor_id) VALUES
('Rex', 'Cachorro', 'Labrador', 5, 'Caramelo', 1),
('Mimi', 'Gato', 'Siamês', 3, 'Branco', 1),
('Thor', 'Cachorro', 'Pastor Alemão', 4, 'Preto', 2),
('Luna', 'Gato', 'Siamês', 2, 'Cinza', 2),
('Nina', 'Cachorro', 'Poodle', 6, 'Branco', 3);