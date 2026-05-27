# Estrutura de Dados - Fila (Queue) em Java

## Sobre o Projeto

Este projeto foi desenvolvido com o objetivo de demonstrar a implementação e o funcionamento da estrutura de dados **Fila (Queue)** utilizando a linguagem **Java**.

A aplicação simula um sistema simples de atendimento de clientes, semelhante ao funcionamento de filas em bancos, mercados e outros serviços, seguindo o princípio **FIFO (First In, First Out)**, onde o primeiro elemento inserido é o primeiro a ser removido.

---

## Objetivos

- Compreender o conceito da estrutura de dados Fila (Queue);
- Aplicar operações básicas de manipulação de filas em Java;
- Demonstrar o uso da interface `Queue`;
- Utilizar a classe `LinkedList` como implementação da fila;
- Desenvolver operações de CRUD adaptadas à estrutura.

---

## Tecnologias Utilizadas

- Java
- Estrutura de Dados Queue
- LinkedList
- Programação Orientada a Objetos (POO)

---

## Funcionalidades

O sistema permite realizar as seguintes operações:

### Inserção (Create)
Adiciona um novo cliente ao final da fila.

```java
filaBanco.add(cliente);
```

---

### Exibição da Fila (Read)
Percorre todos os elementos da fila exibindo a ordem de atendimento.

```java
for (String cliente : filaBanco)
```

---

### Atendimento / Remoção (Delete)
Remove o primeiro cliente da fila, respeitando a política FIFO.

```java
filaBanco.poll();
```

---

### Visualizar Próximo Cliente
Mostra quem será o próximo cliente a ser atendido sem removê-lo da fila.

```java
filaBanco.peek();
```

---

### Limpar Fila
Remove todos os elementos da fila.

```java
filaBanco.clear();
```

---

### Editar Cliente (Update)
Como a interface `Queue` não possui método de edição direta, a fila é convertida temporariamente para `LinkedList` para localizar e alterar o elemento desejado.

```java
LinkedList<String> listaTemporaria = (LinkedList<String>) filaBanco;
```

---

## Conceito FIFO

FIFO significa:

**First In, First Out**  
(**Primeiro a Entrar, Primeiro a Sair**)

Exemplo:

| Ordem | Cliente |
|---------|----------|
| Entrada 1 | João |
| Entrada 2 | Maria |
| Entrada 3 | Pedro |

Ordem de atendimento:

1. João
2. Maria
3. Pedro

---

## Estrutura do Projeto

```
src/
│
├── ExemploFila.java
└── Leitura.java
```

---

##  Como Executar

1. Instale o Java JDK em seu computador;
2. Compile os arquivos:

```bash
javac (nome do arquivo).java
```

3. Execute o programa:

```bash
java ExemploFila
```

---

## Conceitos Aplicados

- Estruturas de Dados
- Filas (Queue)
- Interface Queue
- Classe LinkedList
- Casting de Objetos
- Tratamento de Exceções
- Métodos de CRUD
- Percorrimento de Estruturas

---

## Integrantes do Grupo

- João Santiago
- Giovane Soldera
- Abner Eduardo
- Gabriel Mohamad
- Gustavo Taborda

---

## Licença

Projeto desenvolvido para fins acadêmicos e educacionais.
