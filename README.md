# Projeto QA Android - Login com Espresso e Page Object Model

Este projeto consiste em uma aplicação Android simples com fluxo de login, desenvolvida para demonstrar automação de testes de interface utilizando Espresso e o padrão Page Object Model (POM).

---

## 📱 Tecnologias Utilizadas

- Java
- AndroidX
- Espresso
- JUnit4
- Page Object Model (POM)

---

## 🧪 Cobertura de Testes Automatizados

O projeto contém testes instrumentados que validam:

- ✔ Teste de sanidade (Smoke Test)
- ✔ Validação de campos obrigatórios
- ✔ Validação de e-mail inválido
- ✔ Login com credenciais válidas
- ✔ Persistência do campo "Remember Me"
- ✔ Fluxo de Logout

---

## 🏗 Estrutura do Projeto

- `LoginActivity` – Tela principal de login
- `HomeActivity` – Tela exibida após login bem-sucedido
- `LoginPage` – Page Object da tela de login
- `HomePage` – Page Object da tela inicial
- `LoginFlowPOMTest` – Testes automatizados do fluxo de login

A estrutura segue o padrão Page Object Model para melhorar legibilidade, manutenção e organização dos testes.

---

## 🚀 Como Executar

1. Abrir o projeto no Android Studio
2. Sincronizar o Gradle
3. Executar o app em um emulador Android
4. Executar os testes instrumentados localizados em `androidTest`

⚠️ Para execução estável dos testes Espresso, é necessário desativar as animações do dispositivo (Developer Options).

---

## 🎯 Objetivo do Projeto

Este projeto foi desenvolvido como parte da formação em QA Automation, com o objetivo de demonstrar:

- Estruturação de testes de UI em Android
- Aplicação do padrão Page Object Model
- Validação de regras de negócio
- Testes de persistência com SharedPreferences
- Organização de projeto para portfólio

---

## 👨‍💻 Autor

Desenvolvido por Cloe Alberto de Souza como projeto de prática em QA Automation.