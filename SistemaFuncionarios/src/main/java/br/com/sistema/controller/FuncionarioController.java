/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sistema.controller;

/*

CONTROLLER

Responsável por receber requisições das páginas JSP
e decidir qual ação executar.

Ele faz a ponte entre: JSP (View), Controller, DAO, e Banco de Dados

*/

import br.com.sistema.dao.FuncionarioDAO;
import br.com.sistema.model.Funcionario;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author psico
 */

@WebServlet("/FuncionarioController") // Define a URL do Controller.
public class FuncionarioController extends HttpServlet {
    
    // DOPOST - Executado quando o formulário utiliza: method="POST"
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Recupera o valor do campo oculto "acao"
        String acao = request.getParameter("acao");

        if ("cadastrar".equals(acao)) {

            cadastrarFuncionario(request, response);

        } else if ("atualizar".equals(acao)) {

            atualizarFuncionario(request, response);

        }
    }

    // CREATE - Cadastrar Funcionário
    private void cadastrarFuncionario(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Cria objeto Funcionario
        Funcionario funcionario = new Funcionario();

        // Preenche os atributos com os dados do formulário
        funcionario.setNome(request.getParameter("nome"));
        funcionario.setCpf(request.getParameter("cpf"));
        funcionario.setEmail(request.getParameter("email"));
        funcionario.setTelefone(request.getParameter("telefone"));
        funcionario.setDataNascimento(request.getParameter("dataNascimento"));
        funcionario.setFuncao(request.getParameter("funcao"));
        funcionario.setEndereco(request.getParameter("endereco"));
        funcionario.setStatus(request.getParameter("status"));

        String salarioTexto = request.getParameter("salario");

        // Converte texto para double
        if (salarioTexto != null && !salarioTexto.isEmpty()) {
            funcionario.setSalario(Double.parseDouble(salarioTexto));
        }

        // Chama o DAO
        FuncionarioDAO dao = new FuncionarioDAO();
        dao.cadastrar(funcionario);

        // Redireciona para a listagem.
        response.sendRedirect("FuncionarioController?acao=listar");
    }
    
    // READ - Lista todos os funcionários.
    private void listarFuncionarios(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        FuncionarioDAO dao = new FuncionarioDAO();

        List<Funcionario> funcionarios = dao.listarTodos();

        // Envia a lista para o JSP.
        request.setAttribute(
                "listaFuncionarios",
                funcionarios
        );

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(
                        "funcionarios.jsp"
                );

        // Encaminha para a página.
        dispatcher.forward(
                request,
                response
        );
    }
    
    // DELETE - Exclui funcionário pelo ID.
    private void deletarFuncionario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        FuncionarioDAO dao = new FuncionarioDAO();

        dao.deletar(id);

        response.sendRedirect("FuncionarioController?acao=listar");
    }
    
    // DOGET - Executado quando a URL é acessada.
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        if ("listar".equals(acao)) {

            listarFuncionarios(request, response);

        } else if ("deletar".equals(acao)) {

            deletarFuncionario(request, response);

        } else if ("editar".equals(acao)) {

            carregarFuncionario(request, response);
        } else if ("buscar".equals(acao)) {

            buscarFuncionarios(request, response);

        }
    }
    
    // Carrega funcionário para edição.
    private void carregarFuncionario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        FuncionarioDAO dao = new FuncionarioDAO();
        Funcionario funcionario = dao.buscarPorId(id);

        request.setAttribute("funcionario", funcionario);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("editar.jsp");

        dispatcher.forward(request, response);
    }
    
    // UPDATE - Atualiza funcionário.
    private void atualizarFuncionario(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Funcionario funcionario = new Funcionario();

        funcionario.setId(
                Integer.parseInt(
                        request.getParameter("id")
                )
        );

        funcionario.setNome(request.getParameter("nome"));
        funcionario.setCpf(request.getParameter("cpf"));
        funcionario.setEmail(request.getParameter("email"));
        funcionario.setTelefone(request.getParameter("telefone"));
        funcionario.setDataNascimento(request.getParameter("dataNascimento"));
        funcionario.setFuncao(request.getParameter("funcao"));
        funcionario.setEndereco(request.getParameter("endereco"));
        funcionario.setStatus(request.getParameter("status"));

        String salarioTexto =
                request.getParameter("salario");

        if (salarioTexto != null &&
                !salarioTexto.isEmpty()) {

            funcionario.setSalario(
                    Double.parseDouble(salarioTexto)
            );
        }

        FuncionarioDAO dao =
                new FuncionarioDAO();

        dao.atualizar(funcionario);

        response.sendRedirect(
                "FuncionarioController?acao=listar"
        );
    }
    
    // BUSCA - Busca funcionário por ID ou nome.
    private void buscarFuncionarios(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String termo = request.getParameter("termo");

        FuncionarioDAO dao = new FuncionarioDAO();

        List<Funcionario> funcionarios = dao.buscar(termo);

        request.setAttribute("listaFuncionarios", funcionarios);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("funcionarios.jsp");

        dispatcher.forward(request, response);
    }
}
