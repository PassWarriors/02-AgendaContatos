# 📇 Projeto 02: PassGuardian - Agenda de Contatos


**Projeto 02: Agenda de contatos feita a partir da versão V5.0.0 do projeto de Agenda de Contatos, cuja é feita durante as aulas de POO**

---

## 🎯 Objetivo

Construir um sistema completo de CRUD (Create, Read, Update, Delete) para contatos, aplicando na prática a evolução dos conceitos de POO, separação de responsabilidades e persistência em arquivos.

---

## 🚀 Funcionalidades

- **Gerenciamento Completo (CRUD):** Cadastrar, listar, pesquisar, atualizar e remover contatos.
- **Persistência Automática:** Salva os dados dos contatos em um banco de dados `MySql`.
- **Tratamento de Falhas:** Tratamento de exceções estruturado para garantir que erros de gravação não quebrem a execução do programa.

### 📝 Estrutura de um Contato
Atualmente cada contato tem apenas três informações:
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
- conceito de classe abstrata
```
* **Versionamento:** Git & GitHub


## 💾 Detalhes da Versão Atual (`V5.1.0`) - JavaSwing e visuais

Um passo a mais: Refeito layout, novos diagramas de funcionamento, classes suporte visual e melhoramento das descriçoes das classes.

### `Para as Próximas versões:`

#### **possíveis melhorias**:
- Ícones para as janelas, botões e decorações
- Cores oficiais do PassWarriors para caracterização
- . . .

#### **bugs/erros conhecidos**:
- É possível chamar a tela de adicionar/alterar contato e fechar a janela principal deixando a tela de adicionar/alterar contato sozinha.
- Erro de colocar caracteres demais e o progama recusa adicionar contato por isso
- Erro possível informar dados errados, como celular fora do padrão `+xx (xx) xxxx-xxxx` e emails sem `nome@email.com`.
- Erro de poder excluir contato enquanto edita gerando três janelas simultâneas sem necessidade.
- . . .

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
| **V3.2.2**| Anterior| Conserto de errinhos pequenos de código e adicionado comentários melhores para o código. Corrigido também o bug de poder abrir várias janelas de adicionar contato.|
| **V3.3.0**| Anterior| Adicionado um `Campo de Pesquisa` que mostra contatos que tem o texto digitado no nome. Adicionado materiais na pasta support e novo wireframe.|
| **V3.3.1**| Anterior| Separado mais uma vez as funções que estavam bagunçadas e misturadas melhorando o entendimento do programa. Novo desing + Wireframe, botão de salvar foi apagado e agora salvar automaticamente|
| **V3.4.0**| Anterior| Adicionado botão para `atualizar dados` de um contato, reutilizando a `tela de adicionar contato`. Finalizando os conceitos da Agenda de contatos com JFrame/Swing. |
| **V4.0.0**| Anterior| Integrado conexão com `Banco de dados Mysql` usando `JDBC` para salvar os dados da `Agenda de contatos`. Verificação e criação automática do banco de dados e da tabela de contatos. |
| **V4.0.1**| Anterior| Melhorado comentários e adicionado instrunções de como rodar o programa. Correçoes rapidinhas|
| **V5.0.0**| Anterior | Intergrado a biblioteca de aparência `Flatlaf` (Look and Feel) para Java Swing. Essa biblioteca vai ajudar a implementar um visual mais bonito para o projeto|
| **V5.0.1**| Anterior | Diclaimer de que `Flatlaf` não vai mais ser usado por dar trabalho então outra forma vai ser feita |
| **V5.0.2**| Anterior | Adicionado `.bat` para baixar e configurar o `MySql` no `Windows`.|
| **V5.1.0**| Atual | `GRANDE ATUALIZAÇÃO`, classes novas de suporte `JPanel`, Refeito o layout das janelas, Melhor descrição das classes no `README` de `/src`, `novos diagramas` mostrando as ligações de classe e inicialização do programa e correção de pequenos detalhes|

---

## 🔧 ``Como Executar o Projeto``

## `Configurar banco de dados MySql`:

- Esse projeto usa banco de dados Mysql, então para funcionar corretamente, é necessario baixa-lo por um `Arquivo .bat` criado para baixar e configurar o MySql

- Execute o arquivo `CONFIGURAR_MYSQL_WINDOWS.bat` e dê permissão. Esse arquivo vai baixar o MySql pelo prompt de comando do windows.

- Ele vai criar uma conta nova sem senha, depois disso, abra o projeto

- **ATENÇÃO**: Caso exista contatos salvos na agenda, vão ser apagados. Execute apenas uma vez!

## `Baixar/clonar arquivos do repositório`:
- No terminal, execute `git clone -b main https://github.com/PassWarriors/02-AgendaContatos.git` para baixar esse repositório.

## `Apache NetBeans`:

- Como não tem versão exportada .jar do programa, abra o projeto na IDE Apache NetBeans.

## `Inicialização`:

- Se tudo der certo, o programa vai rodar e perguntar se quer criar banco de dados/tabela de contatos, caso não existam.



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


</div>
