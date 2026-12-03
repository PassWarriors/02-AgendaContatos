package br.edu.principal;

import java.sql.SQLException;
import java.util.Scanner;

import br.edu.conexao.Conexao;
import br.edu.conexao.InicializadorBanco;
import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDAO;
import br.edu.util.Dialogo;

public class Principal {

    public static void main(String[] args) {

        // Cria uma conexao com banco
        Conexao conexao = new Conexao();

        // Inicia o banco de dados mysql
        InicializadorBanco inicializador = new InicializadorBanco(conexao);

        try {
            // Verificar o banco de dados
            
            // Caso o banco não existe, vai perguntar se gostaria de criar um
            if (!inicializador.bancoExiste()) {
                
                // Abre um pop-up perguntando se pode criar o banco de dados
                boolean autorizacao = Dialogo.confirmar(null, "Banco de dados não existe.\n Gostaria de criar um?");
                if (!inicializador.prepararBanco(autorizacao)) {
                    System.out.println("Inicialização interrompida.");
                    return;
                }
            }
            // Verificar a tabela
            
            // Caso a tabela não existe, vai perguntar se gostaria de criar uma
            if (!inicializador.tabelaExiste()) {
                
                // Abre um pop-up perguntando se pode criar a tabela de contatos
                boolean autorizacao = Dialogo.confirmar(null, "Tabela de contatos não existe.\n Gostaria de criar uma?");
                if (!inicializador.prepararTabela(autorizacao)) {
                    System.out.println("Inicialização interrompida.");
                    return;
                }
            }
        
            // Inicializar o DAO
            ContatoDAO dao = new ContatoDAO(conexao);

            // Inicializar o Controller e chamar tela principal
            AgendaController controller = new AgendaController(dao);
            controller.chamarJanelaPrincipal();

        } catch (SQLException e) {
            System.out.println("Erro na inicialização: " + e.getMessage());
        }
    }
}