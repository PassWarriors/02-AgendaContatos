package br.edu.principal;

import java.sql.SQLException;

import com.formdev.flatlaf.FlatLightLaf;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDao;
import br.edu.util.Dialogo;

public class Principal {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        
        // Cria uma conexao com banco
        Conexao conexao = new Conexao();

        // Inicia o banco de dados mysql
        InicializadorBanco inicializador = new InicializadorBanco(conexao);

        // Conectar com o banco de dados / Configurar ele
        try {
            // Verificar o banco de dados
            
            // Caso o banco não existe, vai perguntar se gostaria de criar um
            if (!inicializador.bancoExiste()) {
                
                // Abre um pop-up perguntando se pode criar o banco de dados
                boolean autorizacao = Dialogo.confirmar(null, "Banco de dados da Agenda não existe.\n Gostaria de criar um?");
                
                // Caso não tenha permitido, cancela
                if (!inicializador.prepararBanco(autorizacao)) {
                    return;
                }
            }
            // Verificar a tabela
            
            // Caso a tabela não existe, vai perguntar se gostaria de criar uma
            if (!inicializador.tabelaExiste()) {
                
                // Abre um pop-up perguntando se pode criar a tabela de contatos
                boolean autorizacao = Dialogo.confirmar(null, "Tabela de contatos não existe.\n Gostaria de criar uma?");
                
                // Caso não tenha permitido, cancela
                if (!inicializador.prepararTabela(autorizacao)) {
                    return;
                }
            }
                
            // Inicializar o DAO
            ContatoDao dao = new ContatoDao(conexao);

            // Inicializar o Controller e chamar tela principal
            AgendaController controller = new AgendaController(dao);
            controller.chamarJanelaPrincipal();

        } catch (SQLException e) {
            System.out.println("Erro na inicialização: " + e.getMessage());
        }
    }
}