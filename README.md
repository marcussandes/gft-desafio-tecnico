 Desafios Técnicos - GFT (Estágio)

Este repositório contém três desafios técnicos desenvolvidos em **Java**, com foco em **Programação Orientada a Objetos (POO)** e boas práticas de código.  

---

##  Desafio 1 – Controle de Contatos

**Descrição:**  
Implementação de um sistema simples para gerenciar uma lista de contatos.

**O que foi feito:**
- Criada a classe `Contato` com atributos privados `nome` e `telefone`.
- Adicionado construtor para inicializar os dados.
- Criado método `exibirContato()` para exibir as informações no formato:

##  Desafio 2 – Simulação de Caixa Eletrônico

**Descrição:**  
Simulador de conta bancária com operações de depósito e saque.

**O que foi feito:**
- Criada a classe `ContaBancaria` com atributos privados `titular`, `conta` e `saldo`.
- Criado construtor para inicializar os dados da conta.
- Métodos:
- `depositar(double valor)` – adiciona saldo se o valor for válido.
- `sacar(double valor)` – permite saque apenas se houver saldo suficiente.
- `exibirSaldo()` – exibe o saldo formatado.
- Incluídos métodos **getters** para `titular` e `conta`.
- No `main`, simulados depósitos e saques, validando a regra de não permitir saque maior que o saldo disponível.

##  Desafio 3 – Como pedir ajuda para uma IA (LLM)

**Descrição:**  
Exercício sobre como estruturar um **prompt seguro** ao solicitar ajuda a uma IA (como o ChatGPT) em projetos que usam dados sensíveis.

**O que foi feito:**
- Criado arquivo `Prompt` com um exemplo de **prompt one-shot**.
- O prompt orienta como pedir ajuda sobre boas práticas para armazenar e usar o **API Token** sem expor valores sensíveis no código-fonte.
- Demonstra a preocupação com segurança e boas práticas de desenvolvimento.
