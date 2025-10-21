[EN-US]:

# Challenge
You are tasked with debugging an order processing module in a sales system. The current code contains logic and syntax errors, and your mission is to correct them so that the business rules function correctly.

## Business Rules:
- If the items value (`itemsValue`) is greater than or equal to R$200, shipping must be free (zero cost).
- If it is the customer's first purchase (`firstPurchase`), apply a 5% discount to the item value.
- The final order value must be: discounted value + shipping (or zero, if free shipping).
💡 A helpful option during the debugging process is the use of GitHub Copilot, which can suggest code corrections.

## Input
The input consists of:

- `double itemsValue`: the total value of the purchased products.
- `double shipping`: the shipping cost.
- `boolean firstPurchase`: whether it is the customer's first purchase.

## Output
Display the final order value, with two decimal places, after applying the discount and shipping rules.

## Examples
The table below presents examples with some input data and their respective expected outputs. Be sure to test your program with these examples and other possible scenarios.

| Incoming | Outgoing |
| :--- | :--- |
| 250.00 <br> 20.00 <br> false | 250.00 |
| 210.00 <br> 30.00 <br> true | 199.50 |
| 100.00 <br> 15.00 <br> false | 115.00 |

[PT-BR]:

# Desafio
Você está encarregado de depurar um módulo de processamento de pedidos em um sistema de vendas. O código atual contém erros de lógica e de sintaxe, e sua missão é corrigi-los para que as regras de negócio funcionem corretamente.

## Regras de negócio:
- Se o valor dos itens (itemsValue) for maior ou igual a R$200, o frete deve ser gratuito.
- Se for a primeira compra do cliente (firstPurchase), aplicar 5% de desconto sobre o valor dos itens.
- O valor final do pedido deve ser: valor com desconto + frete (ou zero, se frete grátis).
💡 Uma opção para te ajudar durante o processo de depuração é o uso do GitHub Copilot, que pode sugerir correções de código.

## Entrada
A entrada é composta por:

- double itemsValue: valor total dos produtos comprados.
- double shipping: valor do frete.
- boolean firstPurchase: se é a primeira compra do cliente.
## Saída
Exibir o valor final do pedido, com duas casas decimais, após aplicar as regras de desconto e frete.

## Exemplos
A tabela abaixo apresenta exemplos com alguns dados de entrada e suas respectivas saídas esperadas. Certifique-se de testar seu programa com esses exemplos e com outros casos possíveis.

| Entrada | Saída |
|---|---|
| 250.00 <br> 20.00 <br> false | 250.00 |
| 210.00 <br> 30.00 <br> true | 199.50 |
| 100.00 <br> 15.00 <br> false | 115.00 |