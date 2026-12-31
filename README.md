# Sistema Bancário

## Descrição:
Um sistema bancário que foi desenvolvido em Java com Spring Boot utilizando a arquitetura DDD (Domain-Driven Design). O sistema permite a gestão de contas bancárias, incluindo funcionalidades como abrir contas, realizar saques, depositos, transferir valores entre contas e consultar o saldo disponível. O projeto é estruturado em camadas, seguindo boas práticas de desenvolvimento e princípios SOLID.

## Funcionalidades:
- Abrir conta bancária
- Realizar saques
- Realizar depósitos
- Transferir valores entre contas
- Consultar saldo disponível
- Gerenciar clientes e suas informações

## Arquitetura:
O projeto segue a arquitetura DDD, separando as responsabilidades em diferentes camadas, como domain, application, infrastructure e presentation. Cada camada é responsável por uma parte específica do sistema, garantindo uma melhor organização e manutenção do código.

## Tecnologias Utilizadas:
- Java 21
- Gradle
- Spring Boot 4.1.2 migrado para Spring Boot 4.2.0
- Spring Web
- Spring Data JPA
- Validation
- PostgreSQL
- Lombok
- JUnit 5

## Testes:
O projeto possui um teste unitário e um teste de integração que cobrem as principais funcionalidades do sistema, garantindo a qualidade e confiabilidade do código. Os testes são implementados utilizando o framework JUnit 5.

## Pre-requisitos:
- Java 21
- Gradle (opcional, pois o projeto já possui o wrapper do Gradle)
- PostgreSQL
- IDE de desenvolvimento (como IntelliJ IDEA ou Eclipse)

## Configuração do Banco de Dados:
1. Instale o PostgreSQL em sua máquina.
2. Crie um banco de dados chamado `sistema_bancario`.
3. Configure as credenciais de acesso ao banco de dados no arquivo `application.properties` ou `application.yml` do projeto.
4. Certifique-se de que o PostgreSQL esteja em execução antes de iniciar a aplicação.
5. Execute o comando `gradle bootRun` para iniciar a aplicação.
6. Acesse a aplicação através do navegador ou de ferramentas como Postman para testar as funcionalidades disponíveis.

## Como executar o projeto:
1. Clone o repositório do projeto.
2. Abra o projeto em sua IDE de desenvolvimento.
3. Certifique-se de que o PostgreSQL esteja em execução e que o banco de dados esteja configurado corretamente.
4. Execute o comando `gradle bootRun` para iniciar a aplicação.
5. Acesse a aplicação através do navegador ou de ferramentas como Postman para testar as funcionalidades disponíveis.
6. Para executar os testes, utilize o comando `gradle test` no terminal da sua IDE ou no terminal do sistema operacional.
7. Certifique-se de que todos os testes passem com sucesso antes de realizar qualquer alteração no código.

### Contribuição:
Contribuições são bem-vindas! Se você deseja contribuir para o projeto, siga os passos abaixo:
1. Fork o repositório.
2. Crie uma branch para sua feature ou correção de bug (`git checkout -b minha-feature`).
3. Faça suas alterações e commit (`git commit -am 'Adicionei uma nova feature'`).
4. Envie para o repositório remoto (`git push origin minha-feature`).
5. Abra um Pull Request descrevendo suas alterações.

## Autor:
Gabriel de Souza Conceição