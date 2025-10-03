CRUD de Tarefas com MongoDB

Este projeto implementa uma API RESTful para gerenciar tarefas utilizando Spring Boot e MongoDB.

🛠 Tecnologias

Backend: Spring Boot

Banco de Dados: MongoDB

Ferramenta de Testes: Postman

📦 Pré-requisitos

Java 17 ou superior

MongoDB em execução localmente ou em nuvem

Maven para gerenciamento de dependências

🚀 Como rodar o projeto

Clone o repositório:

git clone https://github.com/Phhenrique3/crud_Persist-ncia_de_dados-_NOSQL_MongoDB.git
cd crud_Persist-ncia_de_dados-_NOSQL_MongoDB


Compile e execute o projeto:

./mvnw spring-boot:run


A API estará disponível em: http://localhost:8080

📬 Endpoints da API
1. Criar Tarefa

Método: POST

URL: /tarefas

Body (JSON):

{
"titulo": "Estudar Spring Boot",
"descricao": "Finalizar API de tarefas",
"dataConclusao": "2025-10-05T00:00:00Z",
"status": "PENDENTE"
}


Resposta (HTTP 201):

{
"id": "1234567890abcdef",
"titulo": "Estudar Spring Boot",
"descricao": "Finalizar API de tarefas",
"dataCriacao": "2025-10-02T22:46:29.820-03:00",
"dataConclusao": "2025-10-05T00:00:00Z",
"status": "PENDENTE"
}

2. Listar Tarefas

Método: GET

URL: /tarefas

Resposta (HTTP 200):

[
{
"id": "1234567890abcdef",
"titulo": "Estudar Spring Boot",
"descricao": "Finalizar API de tarefas",
"dataCriacao": "2025-10-02T22:46:29.820-03:00",
"dataConclusao": "2025-10-05T00:00:00Z",
"status": "PENDENTE"
}
]

3. Buscar Tarefa por ID

Método: GET

URL: /tarefas/{id}

Resposta (HTTP 200):

{
"id": "1234567890abcdef",
"titulo": "Estudar Spring Boot",
"descricao": "Finalizar API de tarefas",
"dataCriacao": "2025-10-02T22:46:29.820-03:00",
"dataConclusao": "2025-10-05T00:00:00Z",
"status": "PENDENTE"
}

4. Atualizar Tarefa

Método: PUT

URL: /tarefas/{id}

Body (JSON):

{
"titulo": "Estudar Spring Boot Avançado",
"descricao": "Aprofundar conhecimentos em Spring Boot",
"dataConclusao": "2025-10-10T00:00:00Z",
"status": "EM_PROGRESSO"
}


Resposta (HTTP 200):

{
"id": "1234567890abcdef",
"titulo": "Estudar Spring Boot Avançado",
"descricao": "Aprofundar conhecimentos em Spring Boot",
"dataCriacao": "2025-10-02T22:46:29.820-03:00",
"dataConclusao": "2025-10-10T00:00:00Z",
"status": "EM_PROGRESSO"
}

5. Deletar Tarefa

Método: DELETE

URL: /tarefas/{id}

Resposta (HTTP 204):
Nenhum conteúdo será retornado.

🛠 Testando com Postman

Importar Coleção:

Clique aqui para importar a coleção do Postman

Isso importará todas as rotas configuradas acima para o seu Postman.

Configurar Variáveis de Ambiente:

Base URL: http://localhost:8080

Content-Type: application/json

Testar as Rotas:

Utilize as rotas importadas para testar as funcionalidades da API.

⚠️ Possíveis Erros

Erro 405 (Method Not Allowed): Verifique se o método HTTP está correto para a operação desejada.

Erro 404 (Not Found): Verifique se a URL está correta e se o recurso existe.

Erro 500 (Internal Server Error): Verifique os logs do servidor para identificar possíveis falhas internas.