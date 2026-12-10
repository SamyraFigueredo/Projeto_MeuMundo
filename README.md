# Meu Mundo

Aplicação de apoio visual e criativo para crianças atípicas, com foco em comunicação, rotina, criação de histórias e atividades artísticas.

## Funcionalidades

- Rotina visual com etapas, progresso e pictogramas.
- Comunicação por cartões visuais, com leitura opcional pelo navegador.
- Montagem de histórias por escolhas de personagem, lugar, sentimento e ação.
- Histórias salvas com pictogramas e trailer visual com narração.
- Galeria de desenhos para colorir.
- Desenho livre com mouse, toque ou caneta.
- Preferências de acessibilidade: contraste alto, texto grande, modo calmo e redução de movimento.

## Tecnologias utilizadas

### Backend

| Tecnologia | Uso |
|---|---|
| Java 25 | Linguagem principal do backend |
| Spring Boot 4.2.0 | Estrutura da aplicação web |
| Spring WebMVC | Controllers e API HTTP |
| Spring Data JPA | Persistência e mapeamento objeto-relacional |
| Spring JDBC | Acesso JDBC e suporte de sessão |
| Hibernate Community Dialects | Dialeto SQLite para o Hibernate |
| Bean Validation | Validação dos dados recebidos pela API |
| Thymeleaf | Suporte de templates do Spring |
| Maven | Dependências, build e execução |

### Banco de dados

O projeto utiliza **SQLite**, um banco relacional em arquivo local:

```text
jdbc:sqlite:meu_mundo.db
```

O Hibernate está configurado com `ddl-auto=update`, portanto as tabelas são atualizadas conforme as entidades JPA. O arquivo `meu_mundo.db` é local e não deve ser enviado ao Git.

### Frontend

| Tecnologia | Uso |
|---|---|
| TypeScript | Lógica tipada da interface |
| Vite | Servidor de desenvolvimento e build |
| HTML5 e CSS3 | Estrutura e estilos responsivos |
| SVG | Desenhos interativos para colorir |
| Canvas API | Desenho livre |
| Web Speech API | Narração e leitura dos cartões |
| LocalStorage | Preferências e histórias locais |
| ARASAAC | Pictogramas para rotina, comunicação e histórias |

Os pictogramas ARASAAC são carregados pela API pública e exibidos pelo CDN oficial. A aplicação informa a atribuição correspondente na interface.

## Estrutura do projeto

```text
PROO/
├── DOCUMENTACAO/              # Documentação do projeto
├── UML/                       # Modelos e diagramas de dados
├── MEU_MUNDO/
│   ├── pom.xml                # Configuração Maven/Spring Boot
│   ├── mvnw, mvnw.cmd         # Maven Wrapper
│   ├── src/main/java/         # Backend Java
│   │   └── br/com/meumundo/
│   │       ├── Bo/            # Regras de negócio
│   │       ├── Config/        # Configurações, incluindo CORS
│   │       ├── Controller/    # Endpoints REST
│   │       ├── Model/         # Entidades e enums
│   │       ├── Repository/   # Repositórios JPA
│   │       └── Vo/            # Objetos de transporte
│   ├── src/main/resources/    # Configurações da aplicação
│   └── frontend/              # Aplicação TypeScript/Vite
│       └── src/               # Código da interface
└── README.md
```

## Diagrama UML

O diagrama abaixo representa o modelo lógico atual do projeto, incluindo entidades, atributos, relacionamentos e visões do banco de dados:

![Diagrama UML do Meu Mundo](./UML/Logical.svg)

Também é possível abrir o arquivo diretamente em [UML/Logical.svg](./UML/Logical.svg).

## Pré-requisitos

- Java 25 ou superior.
- Git.
- Node.js e npm para o frontend.
- Navegador moderno, como Chrome, Edge ou Firefox.

O projeto possui Maven Wrapper, portanto não é obrigatório instalar o Maven globalmente.

## Como executar localmente

### 1. Clonar o projeto

```bash
git clone https://github.com/SamyraFigueredo/Projeto_MeuMundo.git
cd Projeto_MeuMundo/MEU_MUNDO
```

### 2. Iniciar o backend

No Windows PowerShell:

```powershell
cd MEU_MUNDO
.\mvnw.cmd spring-boot:run
```

No Linux, macOS ou Git Bash:

```bash
cd MEU_MUNDO
./mvnw spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

### 3. Iniciar o frontend

Abra outro terminal:

```bash
cd Projeto_MeuMundo/MEU_MUNDO/frontend
npm install
npm run dev
```

Abra no navegador:

```text
http://localhost:5173
```

O frontend funciona visualmente mesmo sem o backend. Para conectar a API, crie um arquivo `.env` dentro de `MEU_MUNDO/frontend`:

```env
VITE_API_URL=http://localhost:8080/api
```

### 4. Gerar builds de produção

Backend:

```powershell
cd MEU_MUNDO
.\mvnw.cmd clean package
```

Frontend:

```bash
cd MEU_MUNDO/frontend
npm run build
```

O resultado do frontend será criado em `MEU_MUNDO/frontend/dist`.

## Testes e diagnóstico

Para verificar o frontend:

```bash
npm run build
```

Para verificar o backend:

```powershell
.\mvnw.cmd test
```

No VS Code, a aba **Problems** mostra erros de TypeScript, CSS e Java. Se `vite/client` não for encontrado, execute `npm install` dentro de `MEU_MUNDO/frontend`.

## Branches principais

O repositório possui branches organizadas por área:

- `feature/model`
- `feature/bo`
- `feature/controller`
- `feature/repository`
- `feature/config`
- `feature/resources`
- `feature/build`
- `feature/frontend`
- `main`

## Relação com os critérios de avaliação

- **POO:** entidades concretas protegidas com atributos privados, construtores explícitos, enums de domínio, composição entre entidades e a hierarquia `Validador<T>` → `BoBase<T>` → BOs concretas. O fluxo comum de validação usa polimorfismo por sobrescrita de `validarCampos`.
- **Camadas:** frontend como View, controllers como entrada HTTP, BO como regras de negócio, VO como transporte seguro de dados e Repository como DAO/persistência.
- **Padrões:** Repository Pattern, Data Transfer Object/VO e Template Method na classe abstrata `BoBase`.
- **Exceções:** `RegraNegocioException`, `RecursoNaoEncontradoException` e `ApiExceptionHandler` centralizam respostas de erro sem expor exceções genéricas.
- **Testes:** testes unitários das regras de usuário e história e teste de integração do CRUD do `UsuarioRepository`.
- **CRUD e Collections:** repositories JPA oferecem operações de persistência; controllers expõem `GET`, `POST`, `PUT` e `DELETE`; listas ordenadas usam `List` e os relacionamentos de entidades usam coleções JPA.

## Arquivos locais ignorados

Não são versionados:

- `node_modules/`
- `dist/`
- arquivos `.db` do SQLite
- configurações pessoais de `.idea/` e `.vscode/`
