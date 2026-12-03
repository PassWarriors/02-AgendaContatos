# 📇 Projeto 02: PassGuardian - Agenda de Contatos


**Projeto 02: Agenda de contatos feita a partir da versão V5.0.0 do projeto de Agenda de Contatos, cuja é feita durante as aulas de POO**

**Essa projeto não necessariamente é o final, apenas um teste de tentar estruturar o projeto. Interfaces e elementos representam apenas experimentos**


NOTA: O projeto vai tentar seguir as aulas de POO, atualizando formatos e sua estrutura de forma a ficar coerente e mais adequada para funcionar melhor

---

## 🎯 Objetivo

Construir um sistema completo de CRUD (Create, Read, Update, Delete) para contatos, aplicando na prática a evolução dos conceitos de POO, separação de responsabilidades e persistência em arquivos.

---

## 🚀 Funcionalidades

- **Gerenciamento Completo (CRUD):** Cadastrar, listar, pesquisar, atualizar e remover contatos.
- **Persistência Automática:** Salva os dados dos contatos em um banco de dados mysql.
- **Tratamento de Falhas:** Tratamento de exceções estruturado para garantir que erros de gravação não quebrem a execução do programa.

### 📝 Estrutura de um Contato
Cada registro armazena estritamente:
* `Nome`
* `Celular`
* `E-mail`

---

## 🛠️ Tecnologias e Conceitos

### Stack Técnica
* **Linguagem:** Java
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


## 💾 Detalhes da Versão Atual (`V4.0.0`) - Atualização JDBC

Integrado conexão com Banco de Dados Mysql usando JDBC.

A Agenda de contatos falta apenas toques finais para ficar pronta

### detalhes para adicionar/corrigir ainda:

- Correção de detalhes do código / aprimoramento dos comentários.
- Janela sem ícone / cores oficiais.
- Reajustes de design das telas
- Testar se funciona corretamente em outros computadores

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
| **V4.0.0**| Atual| Integrado conexão com `Banco de dados Mysql` usando `JDBC` para salvar os dados da `Agenda de contatos`. Verificação e criação automática do banco de dados e da tabela de contatos. |
---

## 🔧 Como Executar o Projeto

1. Certifique-se de ter o **Java JDK** (versão 8 ou superior) instalado em sua máquina.
2. Clone este repositório ou baixe os arquivos de código.
3. Abra a pasta raiz do projeto na sua IDE de preferência (Eclipse, IntelliJ, VS Code, NetBeans).
4. Navegue até o arquivo `02-AgendaContatos/src/br/edu/principal/Principal.java`.
5. Execute o método `main`.
6. Interaja com o sistema através do menu interativo no console/terminal.

---
<div align="center">

## 💲🪙💲**`let's go gambling`**!💲🪙💲

<img src="resources/images/image-1.png" alt="apostas são monocromáticas" width="120" height="80"/>
<img src="resources/images/image-3.png" alt="lets go gambling" width="170" height="150" />
<img src="resources/images/image-2.png" alt="benda" width="120" height="80" />

### ⬆️`OH DANG IT!`⬆️

</div>
