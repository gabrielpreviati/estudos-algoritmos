# Pesquisa Binária — Estudo de Algoritmos em Java

Exercício prático de implementação de **Pesquisa Binária (Binary Search)** em Java, baseado no livro
"Entendendo Algoritmos" (Aditya Bhargava), aplicado a um cenário de busca de produtos por SKU em um
sistema de estoque de galpão logístico.

## Contexto

Cada produto possui um código SKU (inteiro), armazenado em um array **ordenado de forma crescente**.
A posição (índice) do SKU no array corresponde à prateleira onde o produto está guardado. Dado um SKU
escaneado por um funcionário, o sistema deve localizar rapidamente a prateleira correspondente, sem
precisar percorrer o array item por item.

## Por que Pesquisa Binária?

- Pré-requisito obrigatório: o array precisa estar **ordenado**.
- A cada iteração, descartamos a metade do espaço de busca onde o item procurado não pode estar,
  reduzindo a complexidade de O(n) (busca linear) para **O(log n)**.

## Pontos de aprendizado (erros corrigidos durante o exercício)

- Inicialização correta de `baixo` (0) e `alto` (`length - 1`), evitando `ArrayIndexOutOfBoundsException`.
- Cálculo de `meio` usando `baixo + (alto - baixo) / 2` (evita overflow em arrays muito grandes) e
  entendimento da truncagem de divisão de inteiros em Java.
- Condição do `while` como `baixo <= alto`, evitando o off-by-one error de não verificar o último
  elemento candidato.
- Separação de responsabilidades: método que cria o array, método que faz a busca (recebendo `lista`
  e `alvo` como parâmetros) e `main` apenas orquestrando a chamada e tratando a saída.
- Uso de `-1` como sinalizador de "não encontrado", por nunca ser um índice válido de array.

## Como executar

```bash
cd src
javac Pesquisa.java
java Pesquisa
```

## Saída esperada

```
O produto está na prateleira 5
```
