/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sistema.model;

/**
 *
 * @author psico
 */

/**

Classe Model (Modelo)

Representa um funcionário dentro do sistema.

Cada objeto criado a partir desta classe equivale
a um registro da tabela funcionario no banco de dados.

Exemplo:
Funcionario funcionario = new Funcionario();
funcionario.setNome("João");

*/

public class Funcionario { 
    private int id; // ID único do funcionário.
    private String nome; // Nome completo do funcionário.
    private String cpf; // CPF do funcionário.
    private String email; // E-mail de contato.
    private String telefone; // Telefone de contato.
    private String dataNascimento; // Data de nascimento.
    private String funcao; // Cargo/Função exercida.
    private double salario; // Salário do funcionário.
    private String endereco; // Endereço residencial.
    private String status; // Status atual.

    
    /*
    
    Getters e Setters 
    
    Getter: retorna um valor
    
    Setter: altera um valor
    
    Eles seguem o princípio do encapsulamento.
    Como os atributos são private,
    o acesso deve ser feito através desses métodos.
    
    */
    public int getId() { // Retorna o ID do funcionário.
        return id;
    }

    public void setId(int id) { // Define o ID do funcionário.
        this.id = id;
    }

    public String getNome() { // Retorna o nome.
        return nome;
    }

    public void setNome(String nome) { // Define o nome.
        this.nome = nome;
    }

    public String getCpf() { // Retorna o CPF.
        return cpf;
    }

    public void setCpf(String cpf) { // Define o CPF.
        this.cpf = cpf;
    }

    public String getEmail() { // Retorna o e-mail.
        return email;
    }

    public void setEmail(String email) { // Define o e-mail.
        this.email = email;
    }

    public String getTelefone() { // Retorna o telefone.
        return telefone;
    }

    public void setTelefone(String telefone) { // Define o telefone.
        this.telefone = telefone;
    }

    public String getDataNascimento() { // Retorna a data de nascimento.
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) { // Define a data de nascimento.
        this.dataNascimento = dataNascimento;
    }

    public String getFuncao() { // Retorna a função/cargo.
        return funcao;
    }

    public void setFuncao(String funcao) { // Define a função/cargo.
        this.funcao = funcao;
    }

    public double getSalario() { // Retorna o salário.
        return salario;
    }

    public void setSalario(double salario) { // Define o salário.
        this.salario = salario;
    }

    public String getEndereco() { // Retorna o endereço.
        return endereco;
    }

    public void setEndereco(String endereco) { // Define o endereço.
        this.endereco = endereco;
    }

    public String getStatus() { // Retorna o status.
        return status;
    }

    public void setStatus(String status) { // Define o status.
        this.status = status;
    }
}
