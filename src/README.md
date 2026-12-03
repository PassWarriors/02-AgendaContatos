# Source Code ☕

Pasta que contém o código-fonte Java do projeto 02:  **Agenda De Contatos PassGuardian**.

---

## 📂 Arquitetura do Projeto

O código está organizado em camadas dentro do diretório `src/br/edu/`:

```text
02-AgendaContatos/             -> Pasta atual
└── src/
   └── br/edu/
       ├── conexao/           # classes que conectam com o banco mysql
       ├── ModelosDeClasse/   # Onde ficam as classes modelo. 
       ├── principal/         # Inicialização do sistema.
       ├── controle/          # Trabalha com lógica
       ├── modelo/            # Classe de domínio
       ├── dao/               # Persistência de dados 
       ├── util/              # ferramentas de interação com usuário
       └── Telas/             # Interface com JFrames 

```

### 🧩 Divisão de Responsabilidades
| Pasta | Classe | Responsabilidade Principal | 
| :--- | :--- | :--- |
| `principal` | `Principal` | Instancia os módulos do programa chamando um `AgendaControlle`. |
| `modelo` | `Contato` | Modela a entidade de `contato` e seus atributos de alterar/retornar dados. |
| `dao` | `ContatoDAO`| Gerencia a `leitura` e `escrita` no arquivo físico. |
| `controle` | `AgendaController`| Gerencia a `lógica interna` do programa, recebendo e trabalhando com os dados informados pelo usuário através das telas. |
| `Telas` | `TelaPrincipal`| Tela onde fica todos os dados visualmente, como os contatos e botão de adicionar, que chama a tela `TelaAdicionarContato`.|
| `Telas` | `TelaAdicionarContato` | `Tela` onde o usuário digita `nome`, `celular` e `email` de um contato que não seja vazio em nenhum campo!|
| `ModelosDeClasse` | `JanelaBase`| `Classe abstrada` da qual as janelas herdam métodos genéricos, como de configuração inicial
| `conexao` | `Conexao` | Responsável por estabelecer `conexao` com o `banco de dados mysql` e a `tabela de contatos` |
| `conexao` | `InicializarBanco` | Responsável por dar partida no `banco de dados mysql` criando o banco e a tabela quando possível. |
---
