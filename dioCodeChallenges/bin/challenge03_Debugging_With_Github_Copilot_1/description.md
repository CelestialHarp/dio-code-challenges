[EN-US]:

# Challenge
You are debugging the code of an e-commerce system that calculates the final order value, considering a coupon discount and a cashback amount. The current code has logic and syntax errors, and your mission is to identify and correct these errors to ensure the values are calculated correctly.

## Business Rules:
- If the entered coupon is "DESC10", apply a 10% discount to the product value.
- If the discounted product value is greater than or equal to R$150, the customer receives R$15 in cashback.
- The final order value is: discounted value - cashback.
💡 A helpful option during the debugging process is the use of GitHub Copilot, which can suggest code corrections.

## Input
The input consists of two values:

- `double productsValue`: the total value of the purchased products.
- `String couponCode`: the coupon code entered by the customer.

## Output
- Display the final order value, with two decimal places, and the cashback amount, if any.

## Examples
The table below presents examples with some input data and their respective expected outputs. Be sure to test your program with these examples and other possible scenarios.

| Incoming | Outgoing |
| :--- | :--- |
| 200.00 <br> DESC10 | Final Value: R$ 165.00 <br> Cashback: R$ 15.00|
| 120.00 <br> DESC10 | Final Value: R$ 108.00 <br> Cashback: R$ 0.00 |
| 160.00 <br> NENHUM| Final Value: R$ 145.00 <br> Cashback: R$ 15.00 |

[PT-BR]:

# Desafio
Você está corrigindo o código de um sistema de e-commerce que calcula o valor final de um pedido, considerando desconto por cupom e cashback. O código atual está com erros de lógica e sintaxe, e sua missão é identificar e corrigir esses erros para garantir que os valores sejam calculados corretamente.

## Regras de negócio:
- Se o cupom inserido for "DESC10", aplicar 10% de desconto sobre o valor dos produtos.
- Se o valor dos produtos com desconto for maior ou igual a R$150, o cliente recebe R$15 de cashback.
- O valor final do pedido é: valor com desconto - cashback.
💡 Uma opção para te ajudar durante o processo de depuração é o uso do GitHub Copilot, que pode sugerir correções de código.

## Entrada
A entrada é composta por dois valores:

- double productsValue: valor total dos produtos comprados.
- String couponCode: código do cupom inserido pelo cliente.
## Saída
- Exibir o valor final do pedido, com duas casas decimais, e o valor de cashback, se houver.

## Exemplos
A tabela abaixo apresenta exemplos com alguns dados de entrada e suas respectivas saídas esperadas. Certifique-se de testar seu programa com esses exemplos e com outros casos possíveis.
| Entrada | Saída |
|---|---|
| 200.00 <br> DESC10 | Valor final: R$ 165.00 <br> Cashback: R$ 15.00|
| 120.00 <br> DESC10 | Valor final: R$ 108.00 <br> Cashback: R$ 0.00 |
| 160.00 <br> NENHUM| Valor final: R$ 145.00 <br> Cashback: R$ 15.00 |