package br.edu.telas;

import br.edu.ModelosDeClasse.JanelaBase;

import br.edu.modelo.*;

public class TelaAdicionarContato extends JanelaBase {
         
    TelaPrincipal TelaPrin;
    private final Contato contatoParaEditar; // Guarda o contato caso seja edição

    // Construtor para adicionar/editar contato informado
    public TelaAdicionarContato(TelaPrincipal TelaPrin, Contato contato) {
        super(contato == null ? "Agenda de Contatos - Adicionar Contato" : "Agenda de Contatos - Editar Contato");
        this.TelaPrin = TelaPrin;
        this.contatoParaEditar = contato;
        
        initComponents();
        
        // Se recebeu um contato, muda o título interno e preenche os campos
        if (this.contatoParaEditar != null) {
            jLabel1.setText("Editar Contato");
            CampoNome.setText(contato.getNome());
            CampoTelefone.setText(contato.getCelular());
            CampoEmail.setText(contato.getEmail());
        }
        else {
            jLabel1.setText("Adicionar Contato");
        }
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        CampoTelefone = new javax.swing.JTextField();
        CampoEmail = new javax.swing.JTextField();
        CampoNome = new javax.swing.JTextField();
        BotaoCancelar = new javax.swing.JButton();
        BotaoSalvar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        jLabel1.setText("Titulo");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel2.setText("Nome:");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel3.setText("Telefone:");

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel4.setText("E-mail:");

        CampoTelefone.addActionListener(this::CampoTelefoneActionPerformed);

        CampoEmail.addActionListener(this::CampoEmailActionPerformed);

        CampoNome.addActionListener(this::CampoNomeActionPerformed);

        BotaoCancelar.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        BotaoCancelar.setText("Cancelar");
        BotaoCancelar.addActionListener(this::BotaoCancelarActionPerformed);

        BotaoSalvar.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        BotaoSalvar.setText("Salvar");
        BotaoSalvar.addActionListener(this::BotaoSalvarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addContainerGap(246, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel2)
                                            .addComponent(BotaoCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                                        .addComponent(BotaoSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(CampoNome)
                                    .addComponent(CampoTelefone)
                                    .addComponent(CampoEmail))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(55, 55, 55)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CampoNome, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CampoTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CampoEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 95, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BotaoCancelar)
                    .addComponent(BotaoSalvar))
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Campos inuteis que não sei tirar
    private void CampoTelefoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoTelefoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoTelefoneActionPerformed

    private void CampoEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoEmailActionPerformed

    private void CampoNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CampoNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CampoNomeActionPerformed

    // Quando o botão salvar for apertado, chamar a função de Criar novo contato
    private void BotaoSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoSalvarActionPerformed
        CriarNovoContato();
    }
    
    // Criar um novo contato com os dados digitados
    private void CriarNovoContato(){
        String nome = CampoNome.getText().trim();
        String celular = CampoTelefone.getText().trim();
        String email = CampoEmail.getText().trim();

        if (!nome.isEmpty() && !celular.isEmpty() && !email.isEmpty()) {
            
            if (this.contatoParaEditar == null) {
                // MODO ADICIONAR: Cria um novo objeto
                Contato novoContato = new Contato();
                novoContato.setNome(nome);
                novoContato.setCelular(celular);
                novoContato.setEmail(email);
                
                TelaPrin.ADICIONAR(novoContato);
            } else {
                // MODO ATUALIZAR: Altera os dados do objeto que já existia
                this.contatoParaEditar.setNome(nome);
                this.contatoParaEditar.setCelular(celular);
                this.contatoParaEditar.setEmail(email);
                
                // Avise a TelaPrincipal para atualizar a tabela/lista na interface
                TelaPrin.ATUALIZAR(contatoParaEditar); 
            }
            
            fecharJanela();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
        }
    
    }//GEN-LAST:event_BotaoSalvarActionPerformed

    // Qauando o botão de cancelar for apertado, fechar a janela automaticamente
    private void BotaoCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotaoCancelarActionPerformed
        fecharJanela();
    }//GEN-LAST:event_BotaoCancelarActionPerformed

    // Fechar a janela pelo método dispose para não fechar tudo
    private void fecharJanela() {
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotaoCancelar;
    private javax.swing.JButton BotaoSalvar;
    private javax.swing.JTextField CampoEmail;
    private javax.swing.JTextField CampoNome;
    private javax.swing.JTextField CampoTelefone;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
