package br.edu.util; // ou no pacote que preferir

import java.awt.Component;
import javax.swing.JOptionPane;

public class Dialogo {

    // Como é 'static', você chama direto pelo nome da classe sem dar 'new'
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
