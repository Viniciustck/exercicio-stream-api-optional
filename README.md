# Atividade – Sistema de Catálogo de Produtos

Esta é uma **atividade prática da EBAC (Escola Britânica de Artes Criativas & Tecnologia)** desenvolvida em Java, com foco no aprendizado e prática de **Streams** e **Optional**.

## Objetivo da Atividade

O objetivo desta atividade é praticar conceitos fundamentais do Java moderno, incluindo:
- Programação funcional com Streams
- Uso correto de Optional para evitar NullPointerException
- Organização básica de código em camadas (model, service e app)

## Estrutura da Atividade

A atividade está organizada da seguinte forma:

- `model`
    - Classe `Produto`, responsável por representar um produto com nome e preço
- `service`
    - Classe `CatalogoService`, responsável pelas regras de negócio do catálogo
- `app`
    - Classe `Main`, responsável por executar a aplicação

## Funcionalidades Implementadas

- Criação de uma lista de produtos
- Filtro de produtos com preço maior que 100 utilizando Streams
- Busca de produto pelo nome utilizando Optional
- Tratamento seguro do resultado da busca com `ifPresentOrElse`

## Tecnologias Utilizadas

- Java
- Java Streams API
- Optional

## Como Executar a Atividade

1. Clone o repositório:
