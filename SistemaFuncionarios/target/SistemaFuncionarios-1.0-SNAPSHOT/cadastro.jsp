<%-- 
    Document   : cadastro
    Created on : 29 de mai. de 2026, 00:19:04
    Author     : psico
--%>

<%--

Página responsável pelo cadastro de novos funcionários.

--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"> <!-- Configuração de caracteres -->
        <meta name="viewport" content="width=device-width, initial-scale=1.0"> <!-- Responsividade -->
        
        <link rel="stylesheet" href="static/style.css"> <!-- Arquivo CSS -->
        
        <title>Cadastro</title>
    </head>
    <body>
        
        <!-- Cabeçalho da página -->
        <header>
            <h1>
                Cadastrar
            </h1>
        </header>
        
        <div class="area-cad">
        
            <!-- Botão voltar para a listagem -->
            <!-- IMPORTANTE: Passa pelo Controller para carregar os funcionários do banco -->
            <a href="FuncionarioController?acao=listar" class="but-voltar">
                ← Voltar para Funcionários
            </a>
        
            <div class="box-cad">
                
                <!-- Formulário de cadastro -->
                <form action="FuncionarioController" method="POST" class="cad-form">

                    <!-- Campo oculto. Informa ao Controller qual ação deve ser executada. Neste caso: cadastrar -->
                    <input type="hidden" name="acao" value="cadastrar">

                    <!-- Nome -->
                    <div class="campo">
                        <label>Nome Completo</label>
                        <input type="text" name="nome" required>
                    </div>

                    <!-- CPF -->
                    <div class="campo">
                        <label>CPF</label>
                        <input type="text" name="cpf" required>
                    </div>

                    <!-- E-mail -->
                    <div class="campo">
                        <label>Email</label>
                        <input type="email" name="email" required>
                    </div>

                    <!-- Telefone -->
                    <div class="campo">
                        <label>Telefone</label>
                        <input type="text" name="telefone">
                    </div>

                    <!-- Data de nascimento -->
                    <div class="campo">
                        <label>Data de nascimento</label>
                        <input type="date" name="dataNascimento">
                    </div>

                    <!-- Função -->
                    <div class="campo">
                        <label>Função</label>
                        <select name="funcao"> <!-- Select evita erros de digitação e mantém os dados padronizados. -->
                            <option value="">Selecione a opção</option>
                            <option value="Cozinheiro">Cozinheiro</option>
                            <option value="Garcom">Garçom</option>
                            <option value="Atendente">Atendente</option>
                        </select>
                    </div>

                    <!-- Salário -->
                    <div class="campo">
                        <label>Salário</label>
                        <input type="number" step="0.01" name="salario">
                    </div>

                    <!-- Endereço -->
                    <div class="campo">
                        <label>Endereço</label>
                        <input type="text" name="endereco">
                    </div>

                    <!-- Status -->
                    <div class="campo">
                        <label>Status</label>
                        <select name="status">
                            <option value="Ativo">Ativo</option>
                            <option value="Inativo">Inativo</option>
                        </select>
                    </div>

                    <!-- Botão de envio -->
                    <button class="but-cad">
                        Cadastrar
                    </button>
                </form>
            </div>
        </div>
    </body>
</html>