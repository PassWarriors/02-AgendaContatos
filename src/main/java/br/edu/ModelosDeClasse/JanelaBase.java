package br.edu.ModelosDeClasse;

import javax.swing.JFrame;

public abstract class JanelaBase extends JFrame {
    
    public JanelaBase(String titulo){
        // Colocar o título da janela
        setTitle(titulo);
        
        // Não deixa a janela ser redimensionavel
        setResizable(false);
        
        // Centraliza a janela
        setLocationRelativeTo(null);
        
        // Defini a operação para fechar
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
    
    protected boolean confirmar(String mensagem) {
        int resposta = javax.swing.JOptionPane.showConfirmDialog(
            this, mensagem, "Confirmação", javax.swing.JOptionPane.YES_NO_OPTION
        );
        return resposta == javax.swing.JOptionPane.YES_OPTION;
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
