package br.edu.recursosvisuais;

import java.awt.*;
import javax.swing.JPanel;

public class AvatarCircular extends JPanel {

    private String iniciais = "?";
    private Color corFundo = new Color(211, 84, 0);    // Laranja

    public AvatarCircular() {
        setOpaque(false); // Deixa os cantos fora do círculo transparentes
        setPreferredSize(new Dimension(45, 45)); // Tamanho padrão do círculo
    }

    // Método para definir o nome e extrair as iniciais automaticamente
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            this.iniciais = "?";
        } else {
            String[] partes = nome.trim().split("\\s+");
            if (partes.length == 1) {
                this.iniciais = partes[0].substring(0, 1).toUpperCase();
            } else {
                // Pega a primeira letra do primeiro e do último nome
                String primeira = partes[0].substring(0, 1);
                String ultima = partes[partes.length - 1].substring(0, 1);
                this.iniciais = (primeira + ultima).toUpperCase();
            }
        }
        repaint(); // Redesenha o círculo com as novas letras
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();

        // Suaviza as bordas do círculo e das letras (Anti-aliasing)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int diametro = Math.min(getWidth(), getHeight());
        int x = (getWidth() - diametro) / 2;
        int y = (getHeight() - diametro) / 2;

        // 1. Desenha o círculo colorido
        g2.setColor(corFundo);
        g2.fillOval(x, y, diametro, diametro);

        // 2. Desenha as letras centralizadas em branco
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, diametro / 2 - 2));
        
        FontMetrics fm = g2.getFontMetrics();
        int textoX = x + (diametro - fm.stringWidth(iniciais)) / 2;
        int textoY = y + ((diametro - fm.getHeight()) / 2) + fm.getAscent();

        g2.drawString(iniciais, textoX, textoY);
        g2.dispose();
    }
}
