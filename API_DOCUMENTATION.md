# EasyTask - Documentação da API

## Microsserviços e APIs

### Service Registry (Eureka)
- **Porta**: 8761
- **URL**: http://localhost:8761
- **Dashboard**: http://localhost:8761

### API Gateway
- **Porta**: 8081  
- **Base URL**: http://localhost:8081
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8081/v3/api-docs

### User Service
- **Porta**: 8082
- **Base URL**: http://localhost:8082
- **API via Gateway**: http://localhost:8081/api/users
- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8082/v3/api-docs
- **H2 Console (dev)**: http://localhost:8082/h2-console

### Task Service
- **Porta**: 8083
- **Base URL**: http://localhost:8083
- **API via Gateway**: http://localhost:8081/api/tasks
- **Swagger UI**: http://localhost:8083/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8083/v3/api-docs
- **H2 Console (dev)**: http://localhost:8083/h2-console

### Notification Service
- **Porta**: 8084
- **Base URL**: http://localhost:8084
- **API via Gateway**: http://localhost:8081/api/notifications
- **Swagger UI**: http://localhost:8084/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8084/v3/api-docs
- **H2 Console (dev)**: http://localhost:8084/h2-console

## Principais Endpoints

### User Service (/api/users)
- `POST /users` - Criar usuário
- `GET /users/{id}` - Buscar usuário por ID
- `GET /users/email/{email}` - Buscar usuário por email
- `GET /users` - Listar usuários
- `GET /users/company/{company}` - Listar usuários por empresa
- `GET /users/role/{role}` - Listar usuários por role
- `GET /users/search?name={name}` - Buscar usuários por nome
- `PUT /users/{id}` - Atualizar usuário
- `DELETE /users/{id}` - Desativar usuário
- `GET /users/company/{company}/count` - Contar usuários por empresa
- `PUT /users/{id}/last-login` - Atualizar último login

### Task Service (/api/tasks)
- `POST /tasks` - Criar tarefa
- `GET /tasks/{id}` - Buscar tarefa por ID
- `GET /tasks` - Listar tarefas
- `GET /tasks/status/{status}` - Listar tarefas por status
- `GET /tasks/priority/{priority}` - Listar tarefas por prioridade
- `GET /tasks/assigned/{userId}` - Listar tarefas por usuário responsável
- `GET /tasks/company/{company}` - Listar tarefas por empresa
- `GET /tasks/overdue` - Listar tarefas vencidas
- `GET /tasks/due-today` - Listar tarefas vencendo hoje
- `GET /tasks/due-next-week` - Listar tarefas vencendo na próxima semana
- `GET /tasks/search/title?title={title}` - Buscar tarefas por título
- `GET /tasks/search/tags?tag={tag}` - Buscar tarefas por tags
- `PUT /tasks/{id}` - Atualizar tarefa
- `PUT /tasks/{id}/status?status={status}` - Atualizar status da tarefa
- `PUT /tasks/{id}/progress?progressPercentage={progress}` - Atualizar progresso
- `DELETE /tasks/{id}` - Deletar tarefa
- `GET /tasks/stats?company={company}` - Obter estatísticas das tarefas

### Notification Service (/api/notifications)
- `POST /notifications` - Criar notificação
- `GET /notifications/{id}` - Buscar notificação por ID
- `GET /notifications` - Listar notificações
- `GET /notifications/user/{userId}` - Listar notificações por usuário
- `GET /notifications/user/{userId}/unread` - Listar notificações não lidas
- `PUT /notifications/{id}/read` - Marcar como lida
- `POST /notifications/email` - Enviar notificação por email

## Estruturas de Dados (DTOs)

### UserCreateRequest
```json
{
  "name": "string",
  "email": "string",
  "password": "string",
  "company": "string",
  "phone": "string",
  "role": "USER|MANAGER|ADMIN"
}
```

### UserResponse
```json
{
  "id": "number",
  "name": "string",
  "email": "string",
  "company": "string",
  "phone": "string",
  "avatarUrl": "string",
  "role": "USER|MANAGER|ADMIN",
  "isActive": "boolean",
  "createdAt": "datetime",
  "updatedAt": "datetime",
  "lastLogin": "datetime"
}
```

### TaskCreateRequest
```json
{
  "title": "string",
  "description": "string",
  "dueDate": "date",
  "priority": "LOW|MEDIUM|HIGH|URGENT",
  "status": "PENDING|IN_PROGRESS|COMPLETED|CANCELLED|ON_HOLD",
  "assignedUserId": "number",
  "assignedUserName": "string",
  "createdByUserId": "number",
  "createdByUserName": "string",
  "company": "string",
  "tags": "string",
  "estimatedHours": "number",
  "progressPercentage": "number"
}
```

### TaskResponse
```json
{
  "id": "number",
  "title": "string",
  "description": "string",
  "status": "PENDING|IN_PROGRESS|COMPLETED|CANCELLED|ON_HOLD",
  "priority": "LOW|MEDIUM|HIGH|URGENT",
  "dueDate": "date",
  "assignedUserId": "number",
  "assignedUserName": "string",
  "createdByUserId": "number",
  "createdByUserName": "string",
  "company": "string",
  "tags": "string",
  "estimatedHours": "number",
  "actualHours": "number",
  "progressPercentage": "number",
  "createdAt": "datetime",
  "updatedAt": "datetime",
  "completedAt": "datetime"
}
```

### TaskStatsResponse
```json
{
  "totalTasks": "number",
  "completedTasks": "number",
  "pendingTasks": "number",
  "inProgressTasks": "number",
  "overdueTasks": "number",
  "completionRate": "number",
  "averageProgress": "number"
}
```

## Como usar

1. **Iniciar os serviços** usando o script `start-backend.bat` (Windows) ou `start-backend.sh` (Linux/Mac)
2. **Verificar o Service Registry** em http://localhost:8761
3. **Acessar a documentação Swagger** de cada serviço pelos links acima
4. **Testar as APIs** através do Swagger UI ou ferramentas como Postman
5. **Usar o API Gateway** para chamadas centralizadas: http://localhost:8081/api/{service}/...

## Configurações do Banco de Dados

### Desenvolvimento (H2 - em memória)
- Usar o perfil `-dev` ao iniciar os serviços
- Acessar o H2 Console em: http://localhost:{porta}/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: `password`

### Produção (PostgreSQL)
- Criar bancos: `easytask_users`, `easytask_tasks`, `easytask_notifications`
- Configurar conexão PostgreSQL no `application.properties`
- Usar perfil padrão (sem `-dev`)

## Validações e Códigos de Status

### Códigos HTTP
- **200**: OK
- **201**: Created
- **204**: No Content
- **400**: Bad Request (dados inválidos)
- **404**: Not Found
- **409**: Conflict (email já cadastrado, etc.)

### Validações
- **Users**: Nome (2-100 chars), Email válido, Senha (min 6 chars)
- **Tasks**: Título (3-200 chars), Data de vencimento obrigatória
- **Notifications**: Título e mensagem obrigatórios
