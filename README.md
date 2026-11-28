# Processador de Lote de Transações

Aplicação de console em Java que processa um lote de até 10 transações financeiras, utilizando `break` e `continue` para controle de fluxo e validação de regras de negócio.

## Regras de Funcionamento

- **Encerramento manual (`-999`):** interrompe o processamento imediatamente com `break`.
- **Valor zerado (`0.0`):** ignora a transação atual com `continue`.
- **Valor negativo (`< 0.0`):** registra falha inválida (`continue`); ao atingir **3 falhas**, bloqueia o lote por emergência (`break`).
- **Teto de aprovação (`R$ 5.000,00`):** encerra o lote automaticamente com `break` ao atingir ou ultrapassar o limite.

## Tecnologias

- Java (JDK 17+)
- `Scanner` e `Locale.US`

## Como Executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/joaovitor-joe/processador-lote-transacoes.git)