# Source Code ☕

Pasta que contém o código-fonte Java do projeto 02:  **Agenda De Contatos PassGuardian**.

---

## 📂 Arquitetura do Projeto - `V5.0.1`

Aqui ficam todas as classes do projeto e nesse README está a explicação geral de oque cada uma faz no projeto. Todas são importantes para o funcionamento

```text
02-AgendaContatos/             
└── src/
   └── br/edu/
       ├── conexao/ 
       │   ├── Conexao.java
       │   └── InicializadorBanco.java
       │
       ├── ModelosDeClasse/
       │   └── JanelaBase.java
       │
       ├── principal/    
       │   └── Principal.java
       │
       ├── controle/ 
       │   └── AngendaController.java
       │
       ├── modelo/      
       │   └── Contato.java
       │
       ├── dao/  
       │   └── ContatoDao.java
       │
       ├── util/ 
       │   └── Dialogo.java
       │
       ├── recursosvisuais 
       │   ├── AvatarCircular.java
       │   └── itemContato.java
       │
       └── Telas/             
           ├── TelaAdicionarContato.java
           └── TelaPrincipal.java
```

## 🧩 ``Divisão de Responsabilidades``

### `JanelaBase.java`
- Classe abstrata de molde para configurações básicas de um JFrame
- Passa um construtor genérico para configuração do JFrame.

### `Conexao.java`
- Responsável por estabelecer a comunicação com o MySql por onde a agenda acessa o banco de dados
- Essa conexao (não a classe) se torna o meio entre a agenda e o banco de dados.

### `inicializadorBanco.java`
- Recebe uma conexão.
- Verifica se o banco/tabela existe
- Cria banco/tabela.
- Prepara banco/tabela com autorização do usuário.

### `AgendaController.java`
- Ponto chave da agenda, aqui ele comunica as telas com o MySql
- Responsável por reger o loop principal entre `telas` e `ContatoDao`

### `ContatoDao.java`
- Recebe a conexão com o banco.
- Responsável por se comunicar com o MySql para alterar ou retornar dados da agenda

### `Contato.java`
- classe modelo para guardar dados de um contato, como `nome`, `celular`,`email` e `id`.


### `Principal.java`
- Inicializa/configura o programa criando todas as partes e junta.
- Cria uma `conexao` com o banco de dados, `inicializa o banco` e faz a criação do banco de dados da agenda e a tabela dos contatos, cria um `contatoDao`, cria um `AgendaController` recebendo o dao e por fim chama a `Tela Principal`.

### `AvatarCircular.java`
- `JPanel` criado para representar o avatar do contato. Recebe um nome do contato e indica visualmente as iniciais.

### `itemContato.java`
- `JPanel` modelo para a caixa onde os dados do contato são exibidos na tela principal. 
- Esse modelo usa o `AvatarCircular` para representar um avatar.

### `TelaAdicionarContato.java`
- Uma telinha responsável por receber informações do usuário para adicionar um novo contato ou alterar dados de um contato existente.
- Passa o "novo contato" para `TelaPrincipipal`.

### `TelaPrincipal.java`
- Janela principal do programa, onde fica a lista visual de contatos, botão de adicionar contato, barra de pesquisa.
- Se comunica com o `AgendaController` quando quer dados ou salvar dados

### `Dialogo.java`
- `Pop-up` simples com uma pergunta e resposta SIM ou Não
- Confirmar criação de banco caso não exista
- Confirmar criação de tabela caso não exista
- Confirmar exclusão de contato.