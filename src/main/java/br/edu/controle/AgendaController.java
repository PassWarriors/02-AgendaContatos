package br.edu.controle;

import java.util.ArrayList;
import java.util.List;

import br.edu.dao.ContatoDao;
import br.edu.modelo.Contato;
import br.edu.telas.*;

public class AgendaController {
    
    private List<Contato> contatos = new ArrayList<>();
    
    private TelaPrincipal TelaPrin;
    private TelaAdicionarContato TelaAdd;
    
    private ContatoDao dao = new ContatoDao("contatos.txt");

    public AgendaController() {
        // Manda o Dao carregar os contatos
        dao.carregarContatos(contatos);
        
        // Chamar a janela Principal
        ChamarJanelaPrincipal();
    }
    
    // Abre a janela principal do programa
    public void ChamarJanelaPrincipal(){
        this.TelaPrin = new TelaPrincipal(this);
    }
    
    // Abre a janela para adicionar um contato
    public void ChamarJanelaAdicionar(){
        
        // Verifica se a janela já está aberta
        if (TelaAdd == null || !TelaAdd.isDisplayable()){
            // Caso não, abre uma nova
            TelaAdd = new TelaAdicionarContato(this);
        } else {
            // Caso sim, bota a janela para frete
            TelaAdd.toFront();
            TelaAdd.requestFocus();
        }
    }
    
    // passa um contato para a lista de contatos
    public void ADICIONAR(Contato contato){
        contatos.add(contato);
        dao.salvarContatos(contatos);
        TelaPrin.AtualizarLista(this.listarContatos());
    }
    
    // Pede para o ContatoDao salvar a lista de contatos
    public void SALVAR(){
        boolean salvou = dao.salvarContatos(contatos);
            if (salvou) {
                javax.swing.JOptionPane.showMessageDialog(TelaPrin, "Agenda de Contatos Salva Com sucesso!");
                return;    
            }
            else {
                System.out.println("Não foi possível salvar os contatos.");
                System.out.println("A aplicação continuará em execução.");
            }
        }
    

    // 
    public boolean EXCLUIR(String nome) {
        Contato contato = pesquisarContato(nome);

        if (contato == null) {
            return false;
        }
        
        contatos.remove(contato);
        
        dao.salvarContatos(contatos);
        TelaPrin.AtualizarLista(listarContatos());
        
        return true;
    }

    // Retorna os contatos da lista de contatos 
    public List<Contato> listarContatos() {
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

        return true;
    }
    
}