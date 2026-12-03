package br.edu.util; // ou no pacote que preferir

import java.awt.Component;
import javax.swing.JOptionPane;

public class Dialogo {

    // Construtor que chama um pop-up de SIM ou NÃO
    public static boolean confirmar(Component telaPai, String mensagem) {
        int resposta = JOptionPane.showConfirmDialog(
            telaPai,
            mensagem,
            "Confirmação",
            JOptionPane.YES_NO_OPTION
        );
        return resposta == JOptionPane.YES_OPTION;
    }
}
