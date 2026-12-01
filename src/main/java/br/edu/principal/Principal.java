package br.edu.principal;

import br.edu.controle.AgendaController;
import br.edu.dao.ContatoDao;
import br.edu.modelo.Contato;
import java.util.ArrayList;
import java.util.List;


public class Principal {
    
    public static void main(String[] args) {
	// Criar a coleção de contatos
        List<Contato> contatos = new ArrayList<>();

        // Criar o DAO e carregar os contatos
        ContatoDao dao = new ContatoDao("contatos.txt");
        dao.carregarContatos(contatos);

        // Criar o Controller e chama a janela principal
        AgendaController controller = new AgendaController(contatos, dao);
        controller.ChamarJanelaPrincipal();

    }
}