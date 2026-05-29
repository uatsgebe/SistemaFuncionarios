<%-- 
    Document   : funcionarios
    Created on : 29 de mai. de 2026, 00:18:54
    Author     : psico
--%>

<%--

Página principal do sistema de funcionários.

Funções desta página:
- Mostrar todos os funcionários cadastrados;
- Buscar funcionário por ID ou nome;
- Enviar para a tela de edição;
- Enviar comando de exclusão.

Importante:
Esta página não acessa o banco diretamente.
Ela recebe a lista do Controller.

--%>

<%@page import="br.com.sistema.model.Funcionario"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        
        <link rel="stylesheet" href="static/style.css"> <!-- Importa o arquivo CSS -->
        
        <title>Funcionáios</title>
    </head>
    <body>
        
        <!-- Cabeçalho da página -->
        <header>
            <h1>Funcionários</h1>
            <p>Gerencie os funcionários cadastrados no sistema</p>
        </header>
        
        <!-- Área principal da página -->
        <main class="area-func">
            
            <!-- Botão que leva para a tela de cadastro -->
            <div class="topo-func">
                <a href="cadastro.jsp" class="but-cadastrar">
                    Cadastrar Funcionário
                </a>                
            </div>
            
            <!-- Caixa que envolve busca e tabela -->
            <section class="box-func">
                
                <!-- Formulário de busca. method="GET": envia os dados pela URL. action="FuncionarioController": envia a requisição para o Controller. -->
                <form action="FuncionarioController" method="GET" class="barra-busca">

                    <!-- Campo oculto que informa ao Controller que a ação desejada é "buscar". -->
                    <input type="hidden" name="acao" value="buscar">

                    <div class="campo-busca">
                        <label>Buscar por ID ou Nome</label>
                        
                        <!-- Campo onde o usuário digita o ID ou nome do funcionário. -->
                        <input 
                            type="text"
                            name="termo"
                            placeholder="Ex. 12345 ou Fulano da Silva"
                        >
                    </div>

                    <!-- Botão que envia o formulário de busca -->
                    <button class="but-buscar">
                        Buscar
                    </button>

                </form>
                
                <!-- Tabela de funcionários -->
                <table class="tabela-func">
                    
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>E-mail</th>
                            <th>Função</th>
                            <th>Ações</th>
                        </tr>
                    </thead>
                    
                    <%
                        /* Recupera a lista de funcionários enviada pelo Controller.
                        No Controller existe algo como: request.setAttribute("listaFuncionarios", funcionarios);
                        Aqui pegamos esse atributo para montar a tabela. */
                        List<Funcionario> lista =
                            (List<Funcionario>) request.getAttribute("listaFuncionarios");
                    %>

                    
                    
                    <tbody>
                        
                        <%
                            /* Verifica se a lista não está nula.
                            Se a página for acessada direto como funcionarios.jsp,
                            sem passar pelo Controller, a lista será null. */
                            if (lista != null) {
                                /* Percorre cada funcionário da lista.
                                Para cada funcionário, cria uma linha na tabela. */
                                for (Funcionario f : lista) {
                        %>
                    
                        <tr>
                            <td><%= f.getId() %></td> <!-- Exibe o ID do funcionário -->
                            <td><%= f.getNome() %></td> <!-- Exibe o nome -->
                            <td><%= f.getEmail() %></td> <!-- Exibe o e-mail -->
                            <td><%= f.getFuncao() %></td> <!-- Exibe a função -->
                            <td class="acoes-tabela"> <!-- Coluna de ações: editar e apagar -->
                                
                                <!-- Link para edição. Envia para o Controller:
                                acao=editar
                                id=ID_DO_FUNCIONARIO
                                O Controller busca esse funcionário e encaminha para editar.jsp. -->
                                <a href="FuncionarioController?acao=editar&id=<%= f.getId() %>" class="icone-acao">
                                    <img src="static/img/editar.png" alt="editar">
                                </a>

                                <!-- Link para exclusão. Antes de excluir, o JavaScript confirm()
                                pergunta se o usuário realmente deseja apagar. -->
                                <a href="FuncionarioController?acao=deletar&id=<%= f.getId() %>" 
                                   class="icone-acao" 
                                   onclick="return confirm('Deseja realmente apagar este funcionário?')">
                                    <img src="static/img/apagar.png" alt="apagar">
                                </a>
                            </td>
                        </tr>

                        <%
                                }
                            }
                        %>
                    </tbody>
                </table>
            </section>
        </main> 
    </body>
</html>