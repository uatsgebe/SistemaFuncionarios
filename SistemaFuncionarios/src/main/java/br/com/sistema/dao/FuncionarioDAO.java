/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sistema.dao;

import br.com.sistema.connection.Conexao; // Importa a classe responsável por abrir a conexão com o banco.
import br.com.sistema.model.Funcionario; // Importa o Model Funcionario.
import java.sql.Connection;         // Classes do JDBC utilizadas para comunicação com o banco
import java.sql.PreparedStatement;  //
import java.sql.ResultSet;          //
import java.util.ArrayList;  // Classes para trabalhar com listas.
import java.util.List;       //

/**
 *
 * @author psico
 */

/**

DAO = Data Access Object

Responsável por acessar e manipular os dados
da tabela funcionario no banco MySQL.

Toda operação SQL deve ficar aqui.

*/

public class FuncionarioDAO { 
    
    // CREATE
    public void cadastrar(Funcionario funcionario) { // Cadastra um funcionário no banco. 
        String sql = "INSERT INTO funcionario " // Comando SQL de inserção.
                + "(nome, cpf, email, telefone, data_nascimento, funcao, salario, endereco, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            
            Connection conexao = Conexao.conectar(); // Abre conexão com o banco.

            PreparedStatement stmt = conexao.prepareStatement(sql); // Prepara o comando SQL.

            // Substitui os ? pelos dados recebidos.
            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getEmail());
            stmt.setString(4, funcionario.getTelefone());
            stmt.setString(5, funcionario.getDataNascimento());
            stmt.setString(6, funcionario.getFuncao());
            stmt.setDouble(7, funcionario.getSalario());
            stmt.setString(8, funcionario.getEndereco());
            stmt.setString(9, funcionario.getStatus());

            stmt.executeUpdate(); // Executa o INSERT.

            stmt.close(); // Fecha recursos.
            conexao.close();
            
        } catch (Exception e) {
            throw new RuntimeException("Erro ao cadastrar funcionário: " + e.getMessage());
        }
    }
    
    // READ
    public List<Funcionario> listarTodos() { // Lista todos os funcionários.

        List<Funcionario> funcionarios = new ArrayList<>(); // Lista que será retornada.

        String sql = "SELECT * FROM funcionario";

        try {

            Connection conexao = Conexao.conectar();

            PreparedStatement stmt = conexao.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery(); // Executa SELECT.

            while (rs.next()) { // Percorre todas as linhas retornadas.

                Funcionario funcionario = new Funcionario(); // Cria objeto Funcionario.

                // Preenche os atributos.
                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCpf(rs.getString("cpf"));
                funcionario.setEmail(rs.getString("email"));
                funcionario.setTelefone(rs.getString("telefone"));
                funcionario.setDataNascimento(rs.getString("data_nascimento"));
                funcionario.setFuncao(rs.getString("funcao"));
                funcionario.setSalario(rs.getDouble("salario"));
                funcionario.setEndereco(rs.getString("endereco"));
                funcionario.setStatus(rs.getString("status"));

                funcionarios.add(funcionario); // Adiciona na lista.
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erro ao listar funcionários: "
                    + e.getMessage()
            );

        }

        return funcionarios;
    }
    
    // DELETE
    public void deletar(int id) { // Remove um funcionário pelo ID.

        String sql = "DELETE FROM funcionario WHERE id = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setInt(1, id); // Define qual ID será apagado.

            stmt.executeUpdate(); // Executa DELETE.

            stmt.close();
            conexao.close();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erro ao deletar funcionário: "
                    + e.getMessage()
            );
        }
    }
    
    // READ 
    public Funcionario buscarPorId(int id) { // Busca um funcionário pelo ID.

        String sql = "SELECT * FROM funcionario WHERE id = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            Funcionario funcionario = null;

            // Se encontrou um registro.
            if (rs.next()) {
                funcionario = new Funcionario();

                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCpf(rs.getString("cpf"));
                funcionario.setEmail(rs.getString("email"));
                funcionario.setTelefone(rs.getString("telefone"));
                funcionario.setDataNascimento(rs.getString("data_nascimento"));
                funcionario.setFuncao(rs.getString("funcao"));
                funcionario.setSalario(rs.getDouble("salario"));
                funcionario.setEndereco(rs.getString("endereco"));
                funcionario.setStatus(rs.getString("status"));
            }

            rs.close();
            stmt.close();
            conexao.close();

            return funcionario;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar funcionário por ID: " + e.getMessage());
        }
    }
    
    // UPDATE
    public void atualizar(Funcionario funcionario) { // Atualiza um funcionário existente.

        String sql = "UPDATE funcionario SET "
                + "nome=?, cpf=?, email=?, telefone=?, "
                + "data_nascimento=?, funcao=?, salario=?, "
                + "endereco=?, status=? "
                + "WHERE id=?";

        try {

            Connection conexao = Conexao.conectar();

            PreparedStatement stmt =
                    conexao.prepareStatement(sql);

            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCpf());
            stmt.setString(3, funcionario.getEmail());
            stmt.setString(4, funcionario.getTelefone());
            stmt.setString(5, funcionario.getDataNascimento());
            stmt.setString(6, funcionario.getFuncao());
            stmt.setDouble(7, funcionario.getSalario());
            stmt.setString(8, funcionario.getEndereco());
            stmt.setString(9, funcionario.getStatus());
            stmt.setInt(10, funcionario.getId()); // ID que será atualizado.

            stmt.executeUpdate(); // Executa UPDATE.

            stmt.close();
            conexao.close();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erro ao atualizar funcionário: "
                    + e.getMessage()
            );
        }
    }
    
    // BUSCA
    public List<Funcionario> buscar(String termo) { // Procura funcionário pelo nome ou ID.

        List<Funcionario> funcionarios = new ArrayList<>();

        String sql = "SELECT * FROM funcionario WHERE nome LIKE ? OR id = ?";

        try {
            Connection conexao = Conexao.conectar();

            PreparedStatement stmt = conexao.prepareStatement(sql);

            stmt.setString(1, "%" + termo + "%"); // Busca parcial por nome.

            try {
                stmt.setInt(2, Integer.parseInt(termo));
            } catch (NumberFormatException e) {
                stmt.setInt(2, 0);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Funcionario funcionario = new Funcionario();

                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCpf(rs.getString("cpf"));
                funcionario.setEmail(rs.getString("email"));
                funcionario.setTelefone(rs.getString("telefone"));
                funcionario.setDataNascimento(rs.getString("data_nascimento"));
                funcionario.setFuncao(rs.getString("funcao"));
                funcionario.setSalario(rs.getDouble("salario"));
                funcionario.setEndereco(rs.getString("endereco"));
                funcionario.setStatus(rs.getString("status"));

                funcionarios.add(funcionario);
            }

            rs.close();
            stmt.close();
            conexao.close();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar funcionários: " + e.getMessage());
        }

        return funcionarios;
    }
}