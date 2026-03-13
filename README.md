# 🐾 ClinVet - Sistema de Gestão para Clínica Veterinária

## Status do Projeto
✅ **Concluído** - Versão 1.0.0

## Tecnologias Aplicadas
- Java 8+
- Java Swing (Interface gráfica)
- MySQL 8.0 (Banco de dados)
- JDBC (Conexão com banco)
- Git/GitHub (Versionamento)

## Time de Desenvolvedores
- [Seu Nome] - Desenvolvimento Full Stack

## Objetivo do Software
O ClinVet é um sistema desktop desenvolvido para auxiliar na gestão diária de clínicas veterinárias de pequeno e médio porte. O sistema permite o cadastro e gerenciamento de tutores, animais e atendimentos, proporcionando mais eficiência e organização no armazenamento e recuperação de informações.

## Funcionalidades do Sistema

### 👤 Tutores
- Cadastro completo de tutores (nome, CPF, telefone, email, endereço)
- Edição e exclusão de tutores
- Listagem com busca por nome
- Visualização de animais vinculados

### 🐕 Animais
- Cadastro de animais vinculados a um tutor
- Registro de espécie, raça, idade e cor
- Histórico de atendimentos por animal

### 📋 Atendimentos
- Registro de atendimentos veterinários
- Data e hora automáticas
- Campos para sintomas, diagnóstico e procedimentos
- Vinculação ao animal atendido

### 📊 Dashboard
- Visão geral com métricas (total de tutores, animais, atendimentos)
- Próximos atendimentos agendados
- Acesso rápido às principais funcionalidades

## 🚀 Como Executar o Projeto

### Pré-requisitos
- Java JDK 8 ou superior
- MySQL Server 8.0
- NetBeans IDE (recomendado) ou outra IDE Java

### Configuração do Banco de Dados
1. Instale o MySQL Server
2. Execute o script `script_banco.sql` incluso no projeto para criar o banco e as tabelas
3. Configure a senha no arquivo `Conexao.java` (padrão: "root")

### Execução
1. Abra o projeto no NetBeans
2. Execute **Clean and Build** (Shift + F11)
3. Execute **Run** (F6)
4. Faça login (qualquer usuário/senha - simulação)

## 📁 Estrutura do Projeto