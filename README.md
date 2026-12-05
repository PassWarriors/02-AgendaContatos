# 📇 Projeto 02: PassGuardian - Agenda de Contatos


**Projeto 02: Agenda de contatos feita a partir da versão V5.0.0 do projeto de Agenda de Contatos, cuja é feita durante as aulas de POO**


NOTA: O projeto vai tentar seguir as aulas de POO, atualizando formatos e sua estrutura de forma a ficar coerente e mais adequada para funcionar melhor

---

## 🎯 Objetivo

Construir um sistema completo de CRUD (Create, Read, Update, Delete) para contatos, aplicando na prática a evolução dos conceitos de POO, separação de responsabilidades e persistência em arquivos.

---

## 🚀 Funcionalidades

- **Gerenciamento Completo (CRUD):** Cadastrar, listar, pesquisar, atualizar e remover contatos.
- **Persistência Automática:** Salva os dados dos contatos em um banco de dados `MySql`.
- **Tratamento de Falhas:** Tratamento de exceções estruturado para garantir que erros de gravação não quebrem a execução do programa.

### 📝 Estrutura de um Contato
Cada registro armazena estritamente:
* `Nome`
* `Celular`
* `E-mail`

---

## 🛠️ Tecnologias e Conceitos

### Stack Técnica
* **Linguagem:** Java - Apache NetBeans
* **Coleções:** 
``` text
- Collections Framework (`List` e `ArrayList`)
- Java Swing
- JDBC
- MySql
- Modelo DAO/MVC
- classe abstrata
```
* **Versionamento:** Git & GitHub


## 💾 Detalhes da Versão Atual (`V5.0.1`) - JavaSwing e visuais

O projeto até iria, mas não vai ter Mais `FlatLaf` (biblioteca visual) porque é muito trabalhoso de código e chato pra um cão. então vai ser pensado outra forma 

### detalhes para adicionar/corrigir ainda:

- Janela sem ícone / cores oficiais.
- Imagens
- Reajustes de design das telas
- Testar se funciona corretamente em outros computadores (parcialmente)

---

## ⏳ Histórico de Evolução


| Versão | Dado | Principais Implementações |
| :---: | :--- | :--- |
| **V1.0.0** | Anterior | DAO totalmente orientado a objetos (métodos de instância e construtores). |
| **V1.1.0** | Anterior | Adicionado controle de dados e melhorar busca. |
| **V2.0.0** | Anterior | Adicionado o modelo MVC básico, irá ser melhorado. |
| **V2.1.0** | Anterior | Colocado o programa principal dentro da classe `AgendaView` e impedir inputs vazios. |
| **V3.0.0** | Anterior | Adicionado duas classes JFrame para mostrar a `TelaPrincipal` e a telinha `TelaAdicionarContatos` que basicamente fazem a mesma coisa do `AgendaView`, que agora não existe mais. Nessa atualização só tem `ADICIONAR` e `EXCLUIR`. Certifique-se de salvar sua agenda usando o botão `Salvar Contatos`.
| **V3.1.0**| Anterior | Criado uma classe abstrata `JanelaBase`, que é um JFrame do qual `TelaPrincipal` e `TelaAdicionarContato` herdam para poder reaproveitar metódos. Por exemplo, antes existia o método de montar a janela duas vezes. |
| **V3.2.0**| Anterior | Agora `AgendaController` é quem cria as janelas (`TelaPrincipal` e `TelaAdicionarContato`), separando a hierarquia e dividindo melhor as funções deixando as janelas apenas como entrada de dados em vés da confusão anterior. |
| **V3.2.1**| Anterior| Corrigido detalhes pequenos, como o local da pasta `src` para o local certo. Adicionado o `wireframe` do programa atual. |
| **V3.2.2**| Anterior| Conserto de errinhos pequenos de código e adicionado comentários melhores para o código. Corrigido também o bug de poder abrir várias janelas de adicionar contato. hehe ...|
| **V3.3.0**| Anterior| Adicionado um `Campo de Pesquisa` que mostra contatos que tem o texto digitado no nome. Adicionado materiais na pasta support e novo wireframe.|
| **V3.3.1**| Anterior| Separado mais uma vez as funções que estavam bagunçadas e misturadas melhorando o entendimento do programa. Novo desing + Wireframe, botão de salvar foi apagado e agora salvar automaticamente|
| **V3.4.0**| Anterior| Adicionado botão para `atualizar dados` de um contato, reutilizando a `tela de adicionar contato`. Finalizando os conceitos da Agenda de contatos com JFrame/Swing. |
| **V4.0.0**| Anterior| Integrado conexão com `Banco de dados Mysql` usando `JDBC` para salvar os dados da `Agenda de contatos`. Verificação e criação automática do banco de dados e da tabela de contatos. |
| **V4.0.1**| Anterior| Melhorado comentários e adicionado instrunções de como rodar o programa. Correçoes rapidinhas|
| **V5.0.0**| Anterior | Intergrado a biblioteca de aparência `Flatlaf` (Look and Feel) para Java Swing. Essa biblioteca vai ajudar a implementar um visual mais bonito para o projeto|
| **V5.0.1**| Atual | Diclaimer de que `Flatlaf` não vai mais ser usado por dar trabalho então outra forma vai ser feita |

---

## 🔧 Como Executar o Projeto

`Configurar banco de dados MySql`:

Esse projeto usa banco de dados Mysql, então para funcionar corretamente, é necessario baixa-lo;

### 1. Linux (Ubuntu/Debian):
``` text
1. Atualizar repositórios e instalar o MySQL
sudo apt update
sudo apt install mysql-server -y

2. Iniciar o serviço
sudo systemctl start mysql

3. Acessar o MySQL e remover a senha / alterar o método de autenticação
sudo mysql -e "ALTER USER 'root'@'localhost' IDENTIFIED WITH mysql_native_password BY ''; FLUSH PRIVILEGES;"
```

### 2. macOS (via Homebrew)
``` text
1. Instalar o MySQL
brew install mysql

2. Iniciar o serviço em segundo plano
brew services start mysql
```

### 3. Windows (via Winget e Prompt de Comando):
``` text
:: 1. Baixar e instalar o MySQL via gerenciador de pacotes do Windows
winget install Oracle.MySQL

:: 2. Navegar até a pasta bin (ajuste a versão caso seja diferente de 8.0)
cd "C:\Program Files\MySQL\MySQL Server 8.0\bin"

:: 3. Inicializar o banco de dados explicitamente SEM senha (--initialize-insecure)
mysqld --initialize-insecure --console

:: 4. Registrar e iniciar o serviço do Windows
mysqld --install
net start mysql
```


`Baixar/clonar arquivos do repositório`:
- No terminal, execute `git clone -b main https://github.com/PassWarriors/02-AgendaContatos.git` para baixar esse repositório.

`Apache NetBeans`:

Como não tem versão exportada .jar do programa, abra o projeto na IDE Apache NetBeans.

`Inicialização`:

Se tudo der certo, o programa vai rodar e perguntar se quer criar banco de dados/tabela de contatos, caso não existam.



---
<div align="center">

## 💲🪙💲**`let's go gambling`**!💲🪙💲

<img src="resources/images/mrKracks.webp" alt="apostas são monocromáticas" width="120" height="80"/>
<img src="resources/images/image-3.png" alt="lets go gambling" width="170" height="80" />
<img src="resources/images/image-2.png" alt="benda" width="120" height="80" />
<br>
<img src="resources/images/spamtong.png" alt="Caos" width="120" height="80" style="transform: scaleX(-1);" />
<img src="resources/images/image-1.png" alt="Caos" width="170" height="150" />
<img src="resources/images/jevil.png" alt="Caos" width="120" height="80"/>

### `Money Money Money Money Money `
### `OH DANG IT!`
### `I'm gonna kill Fry today!`
### `NOW YOUR CHANCE TO BE A [BIG SHOT]`
### `❄︎☟︎✋︎💧︎ 👌︎☜︎❄︎ ✋︎💧︎ ✞︎☜︎☼︎✡︎📪︎ ✞︎☜︎☼︎✡︎ ✋︎☠︎❄︎☜︎☼︎☜︎💧︎❄︎✋︎☠︎☝︎`
### `I CAN DO ANYTHING`

</div>
