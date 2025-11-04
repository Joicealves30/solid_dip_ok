# SOLID - Dependency Inversion Principle (DIP)

## Problema Original (Violação do DIP)

### Esse projeto originalmente violava o DIP.

#### Problemas Identificados

- A classe `NotificationService` estava **fortemente acoplada** a `EmailSender` e `SMSSender`. Qualquer alteração nessas classes ou se precisarmos mudar os métodos de envio, como enviar via WhatsApp ou outro canal, precisaríamos modificar `NotificationService`, violando o DIP;
- Outra violação (que também levaria a mudanças na classe `NotificationService`), seria a necessidade de variar as formas de envio de notificações entre uma notificação e outra.

## Solução Aplicada - Correção do DIP

### 1. Criação da Interface (Abstração)
```java
public interface NotificationSender {
    void sendNotification(String message);
}
```

### 2. Implementação da Interface
- `EmailSender` implementa `NotificationSender`
- `SMSSender` implementa `NotificationSender`

### 3. Refatoração do NotificationService
- Agora depende da abstração `NotificationSender`
- Recebe dependências via construtor (Dependency Injection)
- É facilmente extensível

## Benefícios da Aplicação do DIP

1. **Baixo Acoplamento**: `NotificationService` não conhece implementações específicas
2. **Alta Coesão**: Cada classe tem uma responsabilidade bem definida
3. **Extensibilidade**: Fácil adicionar novos tipos de notificação
4. **Testabilidade**: Pode usar mocks/stubs para testes
5. **Flexibilidade**: Pode trocar implementações em tempo de execução

## Como Executar

```bash
cd src
javac -d . view/Main.java model/*.java
java view.Main
```

## Estrutura do Projeto

```
src/
├── model/
│   ├── NotificationSender.java    # Interface (abstração)
│   ├── EmailSender.java           # Implementação concreta
│   ├── SMSSender.java             # Implementação concreta
│   └── NotificationService.java   # Classe de alto nível
└── view/
    └── Main.java                   # Demonstração do uso
```

## Princípios SOLID Aplicados

- **DIP (Dependency Inversion Principle)**: Módulos de alto nível não dependem de módulos de baixo nível
- **OCP (Open/Closed Principle)**: Aberto para extensão, fechado para modificação
- **SRP (Single Responsibility Principle)**: Cada classe tem uma única responsabilidade
