CREATE DATABASE sistema_funcionarios;
USE sistema_funcionarios;

CREATE TABLE funcionario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    email VARCHAR(100) NOT NULL,
    telefone VARCHAR(20),
    data_nascimento DATE,
    funcao VARCHAR(50),
    salario DECIMAL(10,2),
    endereco VARCHAR(150),
    status VARCHAR(20)
);

#ALTER USER 'root'@'localhost' IDENTIFIED BY 'senha123';
#FLUSH PRIVILEGES;

SELECT * FROM funcionario;