package br.edu.telas;

import br.edu.ModelosDeClasse.JanelaBase;

import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;
import br.edu.recursosvisuais.itemContato;
import br.edu.util.Dialogo;
import java.sql.SQLException;

import java.util.List;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TelaPrincipal extends JanelaBase {
    
    private AgendaController controller;
    private TelaAdicionarContato TelaAdd;

    // Construtor
    public TelaPrincipal(AgendaController controller) {
        // Configura a janela num padrão básico vindo da classe abstrata JanelaBase
        super("PassGuardian - Agenda de Contatos");
        
        // Recebe o controlador da Agenda
        this.controller = controller;
        
        // Inicializa os componentes da tela
        initComponents();
        
        // 2. Força a barra de rolagem vertical do jScrollPane1 a ficar sempre visível
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        // No construtor da TelaPrincipal, após initComponents():
        
          
        // Travar a lista de contatos visual na vertical
        painelConteudo.setLayout(new javax.swing.BoxLayout(painelConteudo, javax.swing.BoxLayout.Y_AXIS));
        
        // Atualizar a lista de contatos visual
        try {
            // Monta a lista de contatos visual
            AtualizarLista(controller.listarContatos());
        } catch (SQLException ex) {
            System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        // Liga os inputs da barra de pesquisa em funções
        ConfigurarBarraPesquisa();
    }
    
    // Passa um contato para o AgendaController adicionar um contato
    public void ADICIONAR(Contato contato){
        // Passar contato para o AgendaController
        try {
            controller.adicionarContato(contato);
        } catch (SQLException ex) {
            System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        // Atualizar lista
        SeAtualizar();
    }
    
    // Pede para o AgendaController atualizar os dados de um contato
    public void ATUALIZAR(Contato contato){
        try {
            controller.atualizarContato(contato);
        } catch (SQLException ex) {
            System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        // Atualizar lista
        SeAtualizar();
    }
    
    // Pede para o AgendaController excluir um contato
    public void EXCLUIR(int id){
        try {
            Contato contato = controller.pesquisarContatoPorId(id);
            // Pergunta se realmente pode apagar o contato
            boolean confirm = Dialogo.confirmar(this, "Tem certeza que quer excluir " + contato.getNome() + "?");
            
            if (confirm){
                // Se sim, pede para o controller excluir o contato
                try {
                    controller.excluirContato(id);
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                
            } else{
                // Se não, ignora
                return;
            }
            
            // Atualizar lista
            SeAtualizar();
        } catch (SQLException ex) {
            System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    // Chamar o metodo de atualizar lista visual contornando erros com try/catch
    public void SeAtualizar(){
        try {
            AtualizarLista(controller.listarContatos());
        } catch (SQLException ex) {
            System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    
    // Abre a janela para adicionar um contato caso não esteja aberta
    public void ChamarJanelaAdicionar(Contato contato){  
        // Verifica se a janela já está aberta
        if (TelaAdd == null || !TelaAdd.isDisplayable()){
            // Caso não, abre uma nova
            TelaAdd = new TelaAdicionarContato(this, contato);
            TelaAdd.setVisible(true);
        } else {
            // Caso sim, bota a janela para frete
            TelaAdd.toFront();
            TelaAdd.requestFocus();
        }
    }

    // Conectar eventos de modificação do campo de pesquisa em atualiza contatos
    private void ConfigurarBarraPesquisa() {
        // O DocumentListener funciona direto nele:
        CampoPesquisa.getDocument().addDocumentListener(new DocumentListener() {
            
            // Algo foi digitado no campo
            @Override
            public void insertUpdate(DocumentEvent e) {
                try {
                    AtualizarLista(controller.listarContatos());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
            
            // Algo foi apagado do campo
            @Override
            public void removeUpdate(DocumentEvent e) {
                try {
                    AtualizarLista(controller.listarContatos());
                } catch (SQLException ex) {
                    System.getLogger(TelaPrincipal.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
            
            // Para mundaças de estilo, não necessário mas é obrigatório ter
            @Override
            public void changedUpdate(DocumentEvent e) {
                System.out.println("Não sei, changedUpdate");
            }

        });
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        LabelTitulo = new javax.swing.JLabel();
        LabelDescricao = new javax.swing.JLabel();
        BotaoAddContato = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        painelConteudo = new javax.swing.JPanel();
        CampoPesquisa = new javax.swing.JTextField();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LabelTitulo.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        LabelTitulo.setText("Agenda de Contatos");

        LabelDescricao.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        LabelDescricao.setText("Salve seus contatos aqui");

        BotaoAddContato.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        BotaoAddContato.setText("+ Novo");
        BotaoAddContato.addActionListener(this::BotaoAddContatoActionPerformed);

        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        painelConteudo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        painelConteudo.setLayout(new javax.swing.BoxLayout(painelConteudo, javax.swing.BoxLayout.LINE_AXIS));
        jScrollPane1.setViewportView(painelConteudo);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(LabelTitulo)
                        .addGap(0, 129, Short.MAX_VALUE))
                    .addComponent(CampoPesquisa)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(LabelDescricao, javax.swing.GroupLayout.DEFAULT_SIZE, 338, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BotaoAddContato)))
                .addGap(32, 32, 32))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LabelTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelDescricao)
                    .addComponent(BotaoAddContato, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(CampoPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(47, 47, 47))
        );

        CampoPesquisa.getAccessibleContext().setAccessibleName("ffsdf");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Quando o Botão for apertado, criar uma janela de Adicionar Contato
    private void BotaoAddContatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoAddContatoActionPerformed
        ChamarJanelaAdicionar(null);
    }
    
    // Atualiza a lista de contatos visual
    public void AtualizarLista(List<Contato> ListaContato) {
        painelConteudo.removeAll();

        // 1. Use BoxLayout na vertical para respeitar a altura fixa dos cards
        painelConteudo.setLayout(new javax.swing.BoxLayout(painelConteudo, javax.swing.BoxLayout.Y_AXIS));

        String NomeFiltro = CampoPesquisa.getText();

        for (Contato contato : ListaContato) {
            if (contato.getNome().toLowerCase().contains(NomeFiltro.toLowerCase())) {
                itemContato novoItem = new itemContato(contato, this);

                // 2. Trava a altura em 94px, mas deixa a largura livre (Integer.MAX_VALUE) para acompanhar o scroll
                novoItem.setPreferredSize(new java.awt.Dimension(0, 74));
                novoItem.setMinimumSize(new java.awt.Dimension(0, 74));
                novoItem.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE,74));

                // Alinha o card à esquerda para evitar deslocamentos estranhos no BoxLayout
                novoItem.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

                painelConteudo.add(novoItem);

                // 3. Adiciona um espaço de 10px abaixo de cada card (substitui o gap do GridLayout)
                painelConteudo.add(javax.swing.Box.createRigidArea(new java.awt.Dimension(0, 10)));
            }
        }

        // 4. Empurra todos os cards para o topo caso sobrem espaços vazios embaixo
        painelConteudo.add(javax.swing.Box.createVerticalGlue());

        painelConteudo.revalidate();
        painelConteudo.repaint();
    }


        
    // Retorna um JPanel com os dados de um contato
    private JPanel CriarCaixaContato(Contato contato) {
        // 1. Não defina colunas fixas (3, 18), deixe o BorderLayout controlar a largura
        JTextArea textoContato = new JTextArea(); 
        textoContato.setText(
                contato.getNome() + "\n" + 
                contato.getCelular() + "\n" + 
                contato.getEmail()
        );
        textoContato.setLineWrap(true);
        textoContato.setWrapStyleWord(true);
        textoContato.setEditable(false);
        textoContato.setOpaque(false); // Deixa o fundo igual ao do painel
        
        // Impede que textos longos (como e-mails) empurrem o painel para o lado
        textoContato.setMinimumSize(new java.awt.Dimension(10, 50));

        // Botões
        JButton BotaoExcluirContato = new JButton("[ X ]");
        BotaoExcluirContato.addActionListener(e -> EXCLUIR(contato.getId()));
        
        JButton BotaoAtualizar = new JButton("Editar"); // Texto mais curto economiza espaço
        BotaoAtualizar.addActionListener(e -> ChamarJanelaAdicionar(contato));

        // 2. Empilha os botões (2 linhas, 1 coluna) para ocupar menos largura
        JPanel painelBotoes = new JPanel(new java.awt.GridLayout(2, 1, 0, 4));
        painelBotoes.setOpaque(false);
        painelBotoes.add(BotaoAtualizar);
        painelBotoes.add(BotaoExcluirContato);

        // Painel principal do item
        JPanel novoItem = new JPanel(new java.awt.BorderLayout(8, 0));
        novoItem.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Margem interna
        novoItem.add(textoContato, java.awt.BorderLayout.CENTER);
        novoItem.add(painelBotoes, java.awt.BorderLayout.EAST);
        
        novoItem.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        
        return novoItem;
    }//GEN-LAST:event_BotaoAddContatoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotaoAddContato;
    private javax.swing.JTextField CampoPesquisa;
    private javax.swing.JLabel LabelDescricao;
    private javax.swing.JLabel LabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JPanel painelConteudo;
    // End of variables declaration//GEN-END:variables
}