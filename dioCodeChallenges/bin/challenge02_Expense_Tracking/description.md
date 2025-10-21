[EN-US]:
# Challenge
You are developing a simple system for an e-commerce site that wants to record the amounts of purchases made by a customer over the course of a single day. The system must first receive the total amount of purchases made and then request the amount of each purchase. Finally, the system must display the total amount spent for the day and the average amount per purchase.

## Input
The input should receive:

- An integer N indicating the number of purchases made that day.

- Then, N double numbers, each representing the amount of a purchase.

## Output
The program should return:

- The total purchases with two decimal places
- The average amount per purchase with two decimal places
- If N is 0 (i.e., no purchases recorded), the program should display: "No purchases recorded."
## Examples
The table below presents examples with some input data and their respective expected outputs. Be sure to test your program with these examples and other possible scenarios.


| Incoming | Outgoing |
|---|---|
| 3 <br> 100.00 <br> 200.50 <br> 50.00 | 350.50 |
| 1 <br> 79.90 | 79.90 <br> 79.90|
| 0 |No purchases recorded. |

[PT-BR]: 
# Desafio
Você está desenvolvendo um sistema simples para um site de e-commerce que deseja registrar os valores das compras feitas por um cliente ao longo de um único dia. O sistema deve primeiro receber o total de compras realizadas e, em seguida, solicitar o valor de cada compra. Finalmente, o sistema deve exibir o valor total gasto no dia e o valor médio por compra.

---

## Entrada
A entrada deve receber:

* Um número inteiro **N** indicando o número de compras feitas naquele dia.
* Em seguida, **N** números do tipo `double` (ponto flutuante), cada um representando o valor de uma compra.

---

## Saída
O programa deve retornar:

* O **total** das compras com duas casas decimais.
* O **valor médio** por compra com duas casas decimais.
* Se **N** for `0` (ou seja, nenhuma compra registrada), o programa deve exibir: *"No purchases recorded."*

---

## Exemplos
A tabela abaixo apresenta exemplos com alguns dados de entrada e suas respectivas saídas esperadas. Certifique-se de testar seu programa com estes exemplos e outros cenários possíveis.

| Entrada (Input) | Saída (Output) |
| :--- | :--- |
| 3 <br> 100.00 <br> 200.50 <br> 50.00 | 350.50 <br> 116.83 |
| 1 <br> 79.90 | 79.90 <br> 79.90|
| 0 | No purchases recorded. |