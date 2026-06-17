# Atividade GRASP - Sistema de Biblioteca em Java

Este projeto foi desenvolvido para a atividade de GRASP, utilizando uma aplicação simples em Java.

## Tema do sistema

Sistema de biblioteca, onde é possível cadastrar livros, registrar usuários e realizar empréstimos.

## Princípios GRASP aplicados

### 1. Creator

A classe `Biblioteca` cria objetos `Emprestimo`, pois ela armazena e controla a lista de empréstimos realizados.

Aplicação no código:

```java
Emprestimo emprestimo = new Emprestimo(livro, usuario, data);
emprestimos.add(emprestimo);
```

### 2. Controller

A classe `BibliotecaController` recebe as ações principais da aplicação e coordena o fluxo entre as classes do sistema.

Aplicação no código:

```java
public void emprestarLivro(Livro livro, Usuario usuario, String data) {
    Emprestimo emprestimo = biblioteca.realizarEmprestimo(livro, usuario, data);
}
```

### 3. High Cohesion

Cada classe possui uma responsabilidade bem definida:

- `Livro`: guarda os dados e o status do livro;
- `Usuario`: guarda os dados do usuário;
- `Emprestimo`: representa o empréstimo de um livro;
- `Biblioteca`: gerencia livros e empréstimos;
- `BibliotecaController`: controla as ações do sistema;
- `Main`: executa a aplicação.

### 4. Low Coupling

A classe `Main` não acessa diretamente as listas internas da biblioteca. Ela utiliza apenas o `BibliotecaController`, reduzindo o acoplamento entre as classes.

## Como executar

Entre na pasta `src` e execute:

```bash
javac *.java
java Main
```

## Autor

Jayme Bernardino da Silva Neto
