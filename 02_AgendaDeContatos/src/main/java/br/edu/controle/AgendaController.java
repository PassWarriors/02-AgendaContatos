package br.edu.controle;

import java.util.ArrayList;
import java.util.List;

import br.edu.dao.ContatoDao;
import br.edu.modelo.Contato;

public class AgendaController {
    private List<Contato> contatos;
    private ContatoDao dao = new ContatoDao("contatos.txt");

    public AgendaController(List<Contato> contatos) {
        this.contatos = contatos;
        this.dao = dao;
        dao.carregarContatos(contatos);
    }

    public List<Contato> listarContatos() {
        return contatos;
    }
    
    public Contato pesquisarContato(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }

        return null;
    }
    
    public boolean salvarContatos() {
        return dao.salvarContatos(contatos);
    }
    
    public boolean atualizarContato(String nome, String novoNome, String novoCelular, String novoEmail) {
        Contato contato = pesquisarContato(nome);

        if (contato == null) {
            return false;
        }

        contato.setNome(novoNome);
        contato.setCelular(novoCelular);
        contato.setEmail(novoEmail);

        return true;
    }
    
    public boolean excluirContato(String nome) {
        Contato contato = pesquisarContato(nome);

        if (contato == null) {
            return false;
        }

        return contatos.remove(contato);
    }

    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }
    

}