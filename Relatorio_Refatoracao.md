# Relatório de Refatoração - Sistema de Biblioteca

**Aluno(a):** _________________________________________________________________
**Disciplina:** Análise de Sistemas II
**Professora:** Edhelmira L. M.

---

Este relatório detalha as cinco técnicas de refatoração aplicadas no projeto inicial de simulação de uma biblioteca em Java. O objetivo foi melhorar a qualidade estrutural e legibilidade do código, eliminando *code smells*, sem alterar o comportamento ou a funcionalidade do sistema.

Abaixo estão as 5 técnicas de refatoração aplicadas:

## 1. Encapsular Campo (Encapsulate Field)

**Problema Original:**
Nas classes originais (`Livro`, `Usuario`, `Emprestimo`, `Biblioteca`), todos os atributos estavam declarados como `public` (ex: `public String titulo;`). Isso expõe a estrutura interna dos dados e permite alterações não controladas de qualquer ponto do sistema, o que quebra o princípio de ocultação de informação.

**Refatoração Aplicada:**
Os modificadores de acesso de todos os atributos foram alterados de `public` para `private`. Foram criados métodos de acesso públicos conhecidos como *getters* (e.g., `getTitulo()`, `getNome()`). 
Com essa alteração, a manipulação do estado dos objetos ocorre de maneira protegida e estruturada.

```java
// ANTES (Classe Livro)
public String titulo;
public boolean disponivel;

// DEPOIS (Classe Livro)
private String titulo;
private boolean disponivel;

public String getTitulo() {
    return titulo;
}
```

## 2. Substituir Instanciação Vazia por Construtor Parametrizado (Add Parameterized Constructor)

**Problema Original:**
Em várias partes do código, especialmente em `Biblioteca.adicionarLivro` e no `Main` ao criar `Usuario`, objetos eram instanciados usando construtores vazios e, em seguida, as propriedades eram configuradas linha a linha (`u.nome = ...`, `u.idade = ...`). Isso causa um *code smell* chamado de Objeto Incompleto.

**Refatoração Aplicada:**
Foram criados construtores explícitos recebendo parâmetros nas classes `Livro`, `Usuario` e `Emprestimo`. Isso reduziu o tamanho do código na hora da criação, melhorando a legibilidade e garantindo que os objetos já nasçam em um estado válido e completo.

```java
// ANTES (Classe Main)
Usuario u = new Usuario();
u.nome = "Maria";
u.idade = 21;
u.email = "maria@gmail.com";

// DEPOIS (Classe Main)
Usuario usuario = new Usuario("Maria", 21, "maria@gmail.com");
```

## 3. Extrair Método (Extract Method)

**Problema Original:**
O método `realizarEmprestimo` da classe `Biblioteca` estava sobrecarregado, possuindo responsabilidades duplas: procurar o livro na lista e logo em seguida efetuar as lógicas e registros do empréstimo. 

**Refatoração Aplicada:**
A lógica de busca de livro foi extraída para um novo método privado chamado `buscarLivroDisponivel`. O código principal de empréstimo tornou-se bem mais limpo, expressivo e fácil de ler.

```java
// TRECHO DEPOIS - Método criado (Classe Biblioteca)
private Livro buscarLivroDisponivel(String titulo) {
    for (Livro livro : livros) {
        if (livro.getTitulo().equals(titulo) && livro.isDisponivel()) {
            return livro;
        }
    }
    return null;
}
```

## 4. Diga, Não Pergunte / Mover Método (Tell, Don't Ask / Move Method)

**Problema Original:**
No ato de emprestar, a classe `Biblioteca` alterava de forma invasiva e direta a disponibilidade do livro: `l.disponivel = false`. Este é o *smell* conhecido como Inveja de Dados (Feature Envy).

**Refatoração Aplicada:**
A responsabilidade de gerenciar o status foi movida para a classe detentora do dado (`Livro`). Foi criado o método `emprestar()` no Livro, aplicando o princípio "Diga, não pergunte". O objeto Livro passou a tomar conta de sua própria lógica de alteração de estado.

```java
// ANTES (Na Biblioteca)
l.disponivel = false;

// DEPOIS (Na classe Livro)
public void emprestar() {
    if (disponivel) {
        disponivel = false;
    }
}

// Na Biblioteca
livro.emprestar();
```

## 5. Introduzir Parâmetro / Substituir Literal Mágica (Introduce Parameter / Replace Magic Literal)

**Problema Original:**
A string de data `"10/09/2025"` estava escrita diretamente (hardcoded) dentro do método `realizarEmprestimo`. Esse tipo de número/texto "mágico" dificulta manutenção, pois se a data for atualizada para diferentes empréstimos, o método quebra.

**Refatoração Aplicada:**
A data foi transformada em um parâmetro do método `realizarEmprestimo`. Assim, quem chama o método (no caso, a classe `Main`) é responsável por informar a data (que poderia ser uma data dinâmica como hoje). 

```java
// ANTES
e.data = "10/09/2025";

// DEPOIS (Parâmetro na assinatura do método)
public void realizarEmprestimo(Usuario usuario, String tituloLivro, String dataEmprestimo) {
    // ...
    Emprestimo emprestimo = new Emprestimo(usuario, livro, dataEmprestimo);
    // ...
}
```

---
**Conclusão:** 
Através das modificações, obteve-se um código mais limpo (*clean code*), manutenível e mais aderente aos pilares da Programação Orientada a Objetos, preservando com sucesso o resultado final e sua saída no terminal.
