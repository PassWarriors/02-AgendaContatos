package br.edu.telas;

import br.edu.ModelosDeClasse.JanelaBase;

import br.edu.controle.AgendaController;
import br.edu.modelo.Contato;

import java.util.List;
import javax.swing.*;

public class TelaPrincipal extends JanelaBase {
    
    AgendaController controller;

    public TelaPrincipal(AgendaController controller) {
        // Configura a janela num padrão básico vindo da classe abstrata JanelaBase
        super("PassGuardian - Agenda de Contatos");
        
        // Recebe o controlador da Agenda
        this.controller = controller;
        
        // Inicializa os componentes da tela
        initComponents();
        
        // Travar a lista de contatos visual na vertical
        painelConteudo.setLayout(new javax.swing.BoxLayout(painelConteudo, javax.swing.BoxLayout.Y_AXIS));
        
        // Monta a lista de contatos visual
        AtualizarLista(controller.listarContatos());
   
        // Torna a janela visível
        this.setVisible(true);
    }
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        BotaoAddContato = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        painelConteudo = new javax.swing.JPanel();
        BotaoSalvarContatos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Agenda de Contatos");

        jLabel2.setText("Contatos importantes salvos no SaveFault");

        BotaoAddContato.setText("+ Novo");
        BotaoAddContato.addActionListener(this::BotaoAddContatoActionPerformed);

        painelConteudo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        painelConteudo.setLayout(new javax.swing.BoxLayout(painelConteudo, javax.swing.BoxLayout.LINE_AXIS));
        jScrollPane1.setViewportView(painelConteudo);

        BotaoSalvarContatos.setText("Salvar Contatos");
        BotaoSalvarContatos.addActionListener(this::BotaoSalvarContatosActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(30, 30, 30)
                        .addComponent(BotaoAddContato)))
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BotaoSalvarContatos)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(BotaoAddContato))
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(BotaoSalvarContatos)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Quando o Botão for apertado, criar uma janela de Adicionar Contato
    private void BotaoAddContatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoAddContatoActionPerformed
        controller.ChamarJanelaAdicionar();
    }
    
    // Atualiza a lista de contatos visual
    public void AtualizarLista(List<Contato> ListaContato){
        // 1. Primeiro limpa tudo da lista visual
        painelConteudo.removeAll();
        
        // 2. Percorre cada contato da lista de contatos
        for (Contato contato : ListaContato) {
            // 3. Configurar o painel
            
            // Criar uma área de texto
            JTextArea textoContato = new JTextArea(3, 18); 
            
            // Bota os dados do contato na área de texto
            textoContato.setText(
                    contato.getNome() 
                    + "\n" 
                    + contato.getCelular() 
                    + "\n" 
                    + contato.getEmail()
            );
            
            // Definir quebra de linha
            textoContato.setLineWrap(true);
            
            // Definir quebra de linha para manter palavras inteiras
            textoContato.setWrapStyleWord(true);
            
            // Define para que não seja possível editar a área de texto
            textoContato.setEditable(false);
            
            // 4. Criar o botão para excluir contato
            JButton BotaoExcluirContato = new JButton("[ X ]");
            
            // Conecta o evento do botão excluir para de fato excluir o contato
            BotaoExcluirContato.addActionListener(e -> {
                controller.EXCLUIR(contato.getNome());
            });

            // 5. Criar um novo Painel onde ficaram os elementos
            JPanel novoItem = new JPanel(new java.awt.BorderLayout(10, 0));
            
            // Adicionar a área de texto dos dados dos contatos
            novoItem.add(textoContato, java.awt.BorderLayout.CENTER);
            
            // Adicionar o botão de excluir contato
            novoItem.add(BotaoExcluirContato, java.awt.BorderLayout.EAST);
            
            // Alinhar o painel horizontalmente pela esquerda
            novoItem.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

            // Deixa o painel crescer na altura conforme as linhas quebram
            novoItem.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, novoItem.getPreferredSize().height));

            // coloca o painel na janela
            painelConteudo.add(novoItem);
            painelConteudo.add(javax.swing.Box.createRigidArea(new java.awt.Dimension(0, 8)));
        }

        // Atualiza a janela
        painelConteudo.revalidate();
        painelConteudo.repaint();

    }//GEN-LAST:event_BotaoAddContatoActionPerformed

    // Quando o Botão for apertado, Pedir para AgendaController salvar os contatos
    private void BotaoSalvarContatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoSalvarContatosActionPerformed
        controller.SALVAR();
    }//GEN-LAST:event_BotaoSalvarContatosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotaoAddContato;
    private javax.swing.JButton BotaoSalvarContatos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelConteudo;
    // End of variables declaration//GEN-END:variables
}