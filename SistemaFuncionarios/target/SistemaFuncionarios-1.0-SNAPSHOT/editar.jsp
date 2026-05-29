<%-- 
    Document   : editar
    Created on : 29 de mai. de 2026, 00:19:15
    Author     : psico
--%>

<%--

Página JSP responsável por editar um funcionário existente.

Essa tela recebe um objeto Funcionario vindo do Controller.
O Controller busca o funcionário no banco pelo ID e envia para esta página.

--%>



<%@page import="br.com.sistema.model.Funcionario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
// Recupera o objeto Funcionario enviado pelo Controller.
// O nome "funcionario" precisa ser o mesmo usado em:
// request.setAttribute("funcionario", funcionario);
    Funcionario funcionario =
        (Funcionario) request.getAttribute("funcionario");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
    
        <link rel="stylesheet" href="static/style.css"> <!-- Importa o CSS do projeto -->
        
        <title>Editar Funcionário</title>
    </head>
    <body>
        
        <!-- Cabeçalho da página -->
        <header> 
            <h1>Editar Funcionário</h1>
        </header>
        
        <!-- Área central do formulário -->
        <div class="area-cad">
            
            <!-- Volta para a listagem passando pelo Controller.
            Isso garante que a tabela seja carregada do banco. -->
            <a href="FuncionarioController?acao=listar" class="but-voltar">
                ← Voltar para Funcionários
            </a>
            
            <!-- Caixa visual do formulário -->
            <div class="box-cad">

                <!-- Formulário enviado para o Controller via POST -->
                <form action="FuncionarioController" method="POST" class="cad-form">

                    <input type="hidden" name="acao" value="atualizar"> <!-- Informa ao Controller qual ação será executada -->
                    <input type="hidden" name="id" value="<%= funcionario.getId() %>"> <!-- Envia o ID do funcionário que será atualizado. Esse campo fica oculto porque o usuário não precisa editar o ID. -->

                    <div class="campo">
                        <label>Nome Completo</label>
                        <!-- value preenche o campo com o valor atual do banco -->
                        <input type="text" name="nome" value="<%= funcionario.getNome() %>">
                    </div>

                    <div class="campo">
                        <label>CPF</label>
                        <input type="text" name="cpf" value="<%= funcionario.getCpf() %>">
                    </div>

                    <div class="campo">
                        <label>Email</label>
                        <input type="email" name="email" value="<%= funcionario.getEmail() %>">
                    </div>

                    <div class="campo">
                        <label>Telefone</label>
                        <input type="text" name="telefone" value="<%= funcionario.getTelefone() %>">
                    </div>

                    <div class="campo">
                        <label>Data de nascimento</label>
                        <input type="date" name="dataNascimento" value="<%= funcionario.getDataNascimento() %>">
                    </div>

                    <div class="campo">
                        <label>Função</label>
                        <select name="funcao"> <!-- Select usado para manter um padrão de opções -->
                            <option value="">Selecione a opção</option>

                            <option value="Cozinheiro"  
                                <%= "cozinheiro".equals(funcionario.getFuncao()) ? "selected" : "" %>> <!-- selected deixa marcada a opção que já está salva no banco -->
                                Cozinheiro
                            </option>

                            <option value="Garcom" 
                                <%= "garcom".equals(funcionario.getFuncao()) ? "selected" : "" %>>
                                Garçom
                            </option>

                            <option value="Atendente" 
                                <%= "atendente".equals(funcionario.getFuncao()) ? "selected" : "" %>>
                                Atendente
                            </option>
                        </select>
                    </div>

                    <div class="campo">
                        <label>Salário</label>
                        <input type="number" step="0.01" name="salario" value="<%= funcionario.getSalario() %>">
                    </div>

                    <div class="campo">
                        <label>Endereço</label>
                        <input type="text" name="endereco" value="<%= funcionario.getEndereco() %>">
                    </div>

                    <div class="campo">
                        <label>Status</label>
                        <select name="status"> <!-- Select para evitar digitação diferente como ativo, ATIVO, Ativo etc. -->
                            <option value="Ativo"
                                <%= "Ativo".equals(funcionario.getStatus()) ? "selected" : "" %>>
                                Ativo
                            </option>

                            <option value="Inativo"
                                <%= "Inativo".equals(funcionario.getStatus()) ? "selected" : "" %>>
                                Inativo
                            </option>
                        </select>
                    </div>

                    <button class="but-salvar"> <!-- Envia o formulário para o Controller atualizar o funcionário -->
                        Salvar Alterações
                    </button>
                </form>
            </div>
        </div>
    </body>
</html>
