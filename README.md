# 🎓 School Management System

> Sistema de Gestão Escolar desenvolvido em Java como projeto de portfólio para demonstrar conhecimentos em Programação Orientada a Objetos, arquitetura de software e boas práticas de desenvolvimento.

---

## 📖 Sobre o projeto

O **School Management System** é uma aplicação desenvolvida para simular o gerenciamento de uma instituição de ensino.

O sistema foi inspirado em situações reais do ambiente escolar e tem como objetivo facilitar o controle administrativo, acadêmico e financeiro.

Este projeto faz parte do meu portfólio de desenvolvimento Java e será evoluído continuamente com novas funcionalidades e tecnologias utilizadas pelo mercado.

---

## 🚀 Funcionalidades

### 👨‍🎓 Gestão de Alunos

* Cadastro de alunos
* Listagem de alunos
* Consulta por ID
* Atualização de dados
* Remoção de alunos

### 👩‍🏫 Gestão de Professores

* Cadastro de professores
* Listagem de professores
* Associação às disciplinas

### 📚 Gestão de Disciplinas

* Cadastro de disciplinas
* Carga horária
* Professor responsável

### 📝 Notas

* Cadastro de notas
* Cálculo automático da média
* Situação do aluno

  * Aprovado
  * Recuperação
  * Reprovado

### 📅 Frequência

* Registro de presença
* Registro de faltas
* Percentual de frequência

### 💰 Financeiro

* Controle de mensalidades
* Pagamentos em dia
* Pagamentos pendentes
* Receita mensal

### 🔐 Login

Perfis disponíveis:

* Administrador
* Professor
* Aluno

Cada perfil possui permissões específicas dentro do sistema.

### 📊 Dashboard

Indicadores do sistema:

* Total de alunos
* Total de professores
* Total de disciplinas
* Receita mensal
* Quantidade de inadimplentes

---

# 🖥️ Tecnologias utilizadas

* Java
* Programação Orientada a Objetos (POO)
* Collections Framework
* Enum
* Scanner
* Git
* GitHub

---

# 📁 Estrutura do projeto

```
school-management-system
│
├── src
│   ├── Main.java
│   │
│   ├── enums
│   │     └── UserRole.java
│   │
│   ├── models
│   │     ├── User.java
│   │     ├── Student.java
│   │     ├── Teacher.java
│   │     ├── Subject.java
│   │     └── Grade.java
│   │
│   └── services
│         ├── AuthService.java
│         ├── StudentService.java
│         └── DashboardService.java
│
└── README.md
```

---

# ▶️ Como executar

## 1. Clone o repositório

```bash
git clone https://github.com/SEU-USUARIO/school-management-system.git
```

## 2. Entre na pasta

```bash
cd school-management-system
```

## 3. Compile

```bash
javac -d bin src/*.java src/models/*.java src/services/*.java src/enums/*.java
```

## 4. Execute

```bash
java -cp bin Main
```

---

# 🔑 Usuários de teste

### Administrador

```
Email:
admin@school.com

Senha:
1234
```

### Professor

```
Email:
professor@school.com

Senha:
1234
```

### Aluno

```
Email:
aluno@school.com

Senha:
1234
```

---

# 📸 Demonstração

Em breve serão adicionadas imagens e GIFs mostrando o funcionamento do sistema.

---

# 📌 Próximas melhorias

* Persistência em banco de dados
* MySQL
* JPA/Hibernate
* Spring Boot
* API REST
* Swagger
* Login com JWT
* Docker
* Testes unitários
* Interface Web
* Deploy em nuvem

---

# 🎯 Objetivos de aprendizado

Este projeto foi desenvolvido para praticar:

* Programação Orientada a Objetos
* Encapsulamento
* Herança
* Polimorfismo
* Organização em camadas
* Manipulação de listas
* Estruturação de projetos Java
* Boas práticas de programação
* Versionamento com Git e GitHub

---

# 👩‍💻 Desenvolvedora

**Beatriz Menezes**

Graduanda em Gestão de Tecnologia da Informação.

Em transição de carreira para a área de Desenvolvimento de Software, construindo projetos práticos para consolidar conhecimentos em Java, desenvolvimento backend e arquitetura de sistemas.

---

# ⭐ Contribuições

Contribuições, sugestões e melhorias são sempre bem-vindas.

Caso tenha alguma ideia, fique à vontade para abrir uma Issue ou enviar um Pull Request.

---

## 📄 Licença

Este projeto está licenciado sob a licença MIT.
