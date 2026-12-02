🩺 ConsultPlus

Sistema de Gerenciamento de Prontuário Eletrônico

📌 Sobre o projeto

O ConsultPlus é um projeto pessoal desenvolvido com o objetivo de aplicar e aprimorar conhecimentos em Java e Spring Boot, por meio da construção de uma API REST voltada à administração de prontuários eletrônicos.

A aplicação tem como proposta auxiliar profissionais de saúde em geral no gerenciamento de informações relacionadas a pacientes, profissionais e consultas, proporcionando uma organização mais eficiente dos dados e dos processos assistenciais.

O projeto também tem como finalidade consolidar conhecimentos em desenvolvimento Backend, arquitetura de software, persistência de dados e boas práticas de programação.

🎯 Objetivos

Aplicar conhecimentos de Java e Programação Orientada a Objetos.

Desenvolver APIs REST utilizando Spring Boot.

Implementar operações CRUD.

Trabalhar com persistência de dados utilizando Spring Data JPA.

Aplicar arquitetura em camadas.

Implementar relacionamentos entre entidades.

Desenvolver validações e tratamento de exceções.

Praticar testes automatizados e boas práticas de desenvolvimento.

🛠️ Tecnologias

Java

Spring Boot

Spring Data JPA

Maven

Git e GitHub

🏗️ Arquitetura do projeto

O projeto utiliza arquitetura em camadas, separando as responsabilidades da aplicação:

src/main/java/br/com/consultplus/consultplus
│
├── config
├── controller
├── dto
├── exception
├── model
├── repository
└── service

Responsabilidades das camadas:

Controller: recebe e processa as requisições HTTP.

Service: concentra as regras de negócio.

Repository: realiza a comunicação com a camada de persistência.

Model: representa as entidades do sistema.

DTO: organiza os dados de entrada e saída da API.

Exception: concentra o tratamento de exceções.

Config: reúne as configurações da aplicação.

🏥 Domínio da aplicação

O ConsultPlus contempla três entidades principais:

Paciente: informações cadastrais dos pacientes.

Profissional: cadastro dos profissionais de saúde.

Consulta: gerenciamento das consultas realizadas.

🚧 Status do projeto

Em desenvolvimento.

Novas funcionalidades, melhorias na arquitetura e implementações técnicas serão adicionadas gradualmente durante a evolução do projeto.

👨‍💻 Desenvolvedor

Pedro Gabriel

Projeto pessoal desenvolvido para fins de estudo, prática e evolução profissional na área de Desenvolvimento Backend com Java.
