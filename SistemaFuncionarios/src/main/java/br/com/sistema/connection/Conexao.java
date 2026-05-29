/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sistema.connection;

import java.sql.Connection; // Importa a classe Connection, responsável por representar uma conexão ativa com o banco de dados.
import java.sql.DriverManager; // Importa a classe DriverManager, que cria a conexão com o banco.
import java.sql.SQLException; // Importação mantida caso queira tratar exceções específicas de SQL.

/**
 *
 * @author psico
 */

// (public class Conexao) Classe responsável por realizar a conexão com o banco de dados.
//Sempre que o sistema precisar acessar o MySQL, ele chamará o método conectar().
public class Conexao {
    private static final String URL =
            "jdbc:mysql://localhost:3306/sistema_funcionarios"; // URL de conexão com o banco.

    private static final String USUARIO = "root"; // Usuário do banco de dados.

    private static final String SENHA = "senha123"; // Senha do banco de dados.

    public static Connection conectar() { // Método estático responsável por abrir uma conexão.

        try { 

            Class.forName("com.mysql.cj.jdbc.Driver"); // Carrega o Driver JDBC do MySQL, paraa conversação JAVA -> Banco de dados

            return DriverManager.getConnection( // Cria e retorna a conexão.
                    URL,
                    USUARIO,
                    SENHA
            );

        } catch (Exception e) {

            throw new RuntimeException( // Caso aconteça qualquer erro, interrompe a execução e mostra a mensagem.
                    "Erro ao conectar com o banco: "
                    + e.getMessage()
            );

        }

    }

}


