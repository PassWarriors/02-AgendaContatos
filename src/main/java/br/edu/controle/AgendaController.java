package br.edu.controle;

import java.util.ArrayList;
import java.util.List;

import br.edu.dao.ContatoDao;
import br.edu.modelo.Contato;
import br.edu.telas.*;

public class AgendaController {
    
    private final List<Contato> contatos;
    private final ContatoDao dao;
    
    public AgendaController(List<Contato> contatos, ContatoDao dao) {
        this.contatos = contatos;
        this.dao = dao;
        
    }
    
    // Abre a janela principal do programa
    public void ChamarJanelaPrincipal(){
        TelaPrincipal TelaPrin = new TelaPrincipal(this, contatos);
    }
    
    // passa um contato para a lista de contatos
    public void ADICIONAR(Contato contato){
        contatos.add(contato);
        SALVAR();
    }
     
    // Retira o contato da lista de contatos por seu nome
    public boolean EXCLUIR(String nome) {
        Contato contato = pesquisarContato(nome);

        if (contato == null) {
            return false;
        }
        
        contatos.remove(contato);
        SALVAR();
        
        return true;
    }
    
    // Pede para o Dao Salvar os contatos no arquivo
    public void SALVAR() {
        dao.salvarContatos(contatos);
    }

    // Retorna os contatos da lista de contatos 
    public List<Contato> getContatos() {
        return contatos;
    }
    
    // Retorna um contato por meio da pesquisa de seu nome
    public Contato pesquisarContato(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }

        return null;
    }
    
    // Coloca novos dados num contato que já exista
    public boolean atualizarContato(String nome, String novoNome, String novoCelular, String novoEmail) {
        Contato contato = pesquisarContato(nome);

        if (contato == null) {
            return false;
        }

        contato.setNome(novoNome);
        contato.setCelular(novoCelular);
        contato.setEmail(novoEmail);
        SALVAR();

        return true;
    }
    
}