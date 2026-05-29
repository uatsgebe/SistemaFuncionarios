## Projeto acadêmico desenvolvido para estudo de Java Web, MVC, JDBC e MySQL. ##


# Sistema de Funcionários


Projeto desenvolvido em Java Web utilizando JSP, Servlet, JDBC e MySQL.


## Funcionalidades
- Cadastro de funcionários (CREATE)
- Listagem de funcionários (READ)
- Busca por ID ou Nome (READ)
- Edição de funcionários (UPDATE)
- Exclusão de funcionários (DELETE)


## Tecnologias

- Java 21:
Linguagem principal do projeto. Responsável pela lógica de negócio, 
processamento de dados e funcionamento geral do sistema.

- JSP:
Tecnologia utilizada para criar as páginas dinâmicas do sistema. 
É a camada de visualização (View) do padrão MVC.

- Servlet:
Responsável por receber as requisições do usuário, processar as ações
e comunicar as páginas JSP com o banco de dados. Atua como Controller
no padrão MVC.

- Maven: 
Ferramenta de gerenciamento de dependências e automação de build do projeto.
Facilita a instalação de bibliotecas e a compilação da aplicação.

- Tomcat: 
Servidor de aplicações utilizado para executar o sistema web localmente.

- MySQL: 
Sistema Gerenciador de Banco de Dados (SGBD) utilizado para armazenar
os dados dos funcionários.

- JDBC: 
API responsável pela comunicação entre a aplicação Java e o banco de dados MySQL.

- HTML: 
Utilizado para estruturar o conteúdo das páginas do sistema.

- CSS: 
Utilizado para estilizar a interface, definindo cores, layouts,
espaçamentos e aparência visual do sistema.


## Arquitetura

- Model: Funcionario.java
Representa a entidade Funcionário e seus atributos.

- DAO: FuncionarioDAO.java
Responsável por executar operações no banco de dados (CRUD).

- Controller: FuncionarioController.java
Responsável por receber requisições, processar ações e encaminhar respostas para as páginas.

- View: cadastro.jsp - editar.jsp - funcionarios.jsp
Responsáveis pela interface visual do sistema.


## Banco de Dados

Banco: sistema_funcionarios

Tabela principal: funcionario


## Autores

Guilherme Borges (RGM: 11251100564)
Glaucio dos Santos (RGM: 11251100887)