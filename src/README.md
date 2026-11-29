# Source Code ☕

Pasta que contém o código-fonte Java do projeto 02:  **Agenda De Contatos PassGuardian**.

---

## 📂 Arquitetura do Projeto

O código está organizado em camadas dentro do diretório `src/br/edu/`:

```text
02-AgendaContatos/             -> Pasta atual
├── src/
│   └── br/edu/
│       ├── ModelosDeClasse/   # Onde ficam as classes abstradas de modelo. 
│       ├── principal/         # Inicialização do sistema (Principal.java)
│       ├── controle/          # Trabalha com lógica (AgendaController.java)
│       ├── modelo/            # Classe de domínio (Contato.java)
│       ├── dao/               # Persistência de dados (ContatoDAO.java)
│       └── Telas/             # Interface com JFrames (TelaPrincipal e TelaAdicionarContato)
└── contatos.txt               # Base de dados (gerada automaticamente)
```

### 🧩 Divisão de Responsabilidades
| Classe | Responsabilidade Principal |
| :--- | :--- |
| `Principal` | Instancia os módulos do programa chamando um `AgendaControlle`. |
| `Contato` | Modela a entidade de `contato` e seus atributos de alterar/retornar dados. |
| `ContatoDAO`| Gerencia a `leitura` e `escrita` no arquivo físico. |
| `AgendaController`| Gerencia a `lógica interna` do programa, recebendo e trabalhando com os dados informados pelo usuário através das telas. |
| `TelaPrincipal`| Tela onde fica todos os dados visualmente, como os contatos e botão de adicionar, que chama a tela `TelaAdicionarContato`.|
| `TelaAdicionarContato` | `Tela` onde o usuário digita `nome`, `celular` e `email` de um contato que não seja vazio em nenhum campo!|
| `JanelaBase`| `Classe abstrada` da qual as janelas herdam métodos genéricos, como de configuração inicial
---
