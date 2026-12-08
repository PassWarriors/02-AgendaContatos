package br.edu.recursosvisuais;

import br.edu.modelo.Contato;
import br.edu.telas.TelaPrincipal;

public class itemContato extends javax.swing.JPanel {

    private Contato contato;
    private TelaPrincipal telaPrincipal;

    // Construtor que recebe os dados do contato
    public itemContato(Contato contato, TelaPrincipal telaPrincipal) {
        initComponents();
        this.contato = contato;
        this.telaPrincipal = telaPrincipal;

        // Permite que textos longos (ex: email grande) mostrem "..." em vez de alargar o card
        java.awt.Dimension minLabel = new java.awt.Dimension(20, 20);
        labelNome.setMinimumSize(minLabel);
        labelTelefone1.setMinimumSize(minLabel);
        labelEmail.setMinimumSize(minLabel);

        labelNome.setText(contato.getNome());
        labelTelefone1.setText(contato.getCelular());
        labelEmail.setText(contato.getEmail());

        avatarCircular.setNome(contato.getNome());
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labelNome = new javax.swing.JLabel();
        labelEmail = new javax.swing.JLabel();
        labelTelefone1 = new javax.swing.JLabel();
        avatarCircular = new br.edu.recursosvisuais.AvatarCircular();
        BotaoAtualizar = new javax.swing.JButton();
        BotaoExcluir = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        setMaximumSize(null);
        setPreferredSize(new java.awt.Dimension(262, 90));

        labelNome.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        labelNome.setText("Nome ");

        labelEmail.setFont(new java.awt.Font("Times New Roman", 0, 10)); // NOI18N
        labelEmail.setText("Email");

        labelTelefone1.setFont(new java.awt.Font("Times New Roman", 0, 10)); // NOI18N
        labelTelefone1.setText("Telefone");

        javax.swing.GroupLayout avatarCircularLayout = new javax.swing.GroupLayout(avatarCircular);
        avatarCircular.setLayout(avatarCircularLayout);
        avatarCircularLayout.setHorizontalGroup(
            avatarCircularLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );
        avatarCircularLayout.setVerticalGroup(
            avatarCircularLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );

        BotaoAtualizar.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        BotaoAtualizar.setText("O");
        BotaoAtualizar.addActionListener(this::BotaoAtualizarActionPerformed);

        BotaoExcluir.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        BotaoExcluir.setText("X");
        BotaoExcluir.addActionListener(this::BotaoExcluirActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(avatarCircular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelNome)
                    .addComponent(labelEmail)
                    .addComponent(labelTelefone1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                .addComponent(BotaoExcluir, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BotaoAtualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelNome)
                        .addGap(12, 12, 12)
                        .addComponent(labelEmail))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(labelTelefone1)
                            .addComponent(BotaoExcluir)
                            .addComponent(BotaoAtualizar)))
                    .addComponent(avatarCircular, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BotaoExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoExcluirActionPerformed
        telaPrincipal.EXCLUIR(contato.getId());
    }//GEN-LAST:event_BotaoExcluirActionPerformed

    private void BotaoAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoAtualizarActionPerformed
        telaPrincipal.ChamarJanelaAdicionar(contato);
    }//GEN-LAST:event_BotaoAtualizarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotaoAtualizar;
    private javax.swing.JButton BotaoExcluir;
    private br.edu.recursosvisuais.AvatarCircular avatarCircular;
    private javax.swing.JLabel labelEmail;
    private javax.swing.JLabel labelNome;
    private javax.swing.JLabel labelTelefone1;
    // End of variables declaration//GEN-END:variables
}
