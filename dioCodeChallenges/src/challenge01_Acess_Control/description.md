[EN-US]:
Texto em português abaixo.
# Challenge
A library is implementing an automated system to grant access to the rare books area. The system must allow entry only for authorized visitors who are at least 18 years old. To do this, it is necessary to use logical operators, conditional structures (if, else, else if), and basic concepts like primitive types and keywords. Develop a program that checks if a visitor can access the special room.

## Input
The program must receive the following values:

- A boolean value indicating if the visitor has authorization (true or false)
- An integer representing the visitor's age
## Output
It should return a String with the messages:

- "Access permitted" if the user has permission and is 18 years old or older.
- "Access denied" if the user does not have permission.
- "Insufficient age" if the user has permission but is underage.
## Examples
- The table below shows examples with some input data and their respective expected outputs. Be sure to test your program with these examples and with other possible cases.

| Input | Output|
|:---|:---|
| true <br> 20| Access permitted|
|false <br> 25 |Access denied|
|true <br> 16 |Insufficient age|

[PT-BR]:

# Desafio
Uma biblioteca está implementando um sistema automatizado para liberar o acesso à área de livros raros. O sistema deve permitir a entrada apenas para visitantes autorizados e com idade mínima de 18 anos. Para isso, é necessário utilizar operadores lógicos, estruturas condicionais (if, else, else if) e conceitos básicos como tipos primitivos e palavras-chave. Desenvolva um programa que verifique se o visitante pode acessar a sala especial.

## Entrada
O programa deve receber os seguintes valores:

- Um valor booleano indicando se o visitante possui autorização (true ou false) 
- Um número inteiro representando a idade do visitante
## Saída
Deverá retornar uma String com as mensagens:

- "Acesso permitido" se o usuário tiver permissão e for maior ou igual a 18 anos.
- "Acesso negado" se o usuário não tiver permissão.
- "Idade insuficiente" se o usuário tiver permissão, mas for menor de idade.
## Exemplos
- A tabela abaixo apresenta exemplos com alguns dados de entrada e suas respectivas saídas esperadas. Certifique-se de testar seu programa com esses exemplos e com outros casos possíveis.

| Entrada	| Saída|
|:---|:---|
| true <br> 20| Acesso permitido|
|false <br> 25	|Acesso negado|
|true <br> 16	|Idade insuficiente|