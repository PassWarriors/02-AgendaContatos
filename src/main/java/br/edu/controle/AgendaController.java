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
    
    public void ChamarJanelaPrincipal(){
        this.TelaPrin = new TelaPrincipal(this);
    }
    
    public void ChamarJanelaAdicionar(){
        this.TelaAdd = new TelaAdicionarContato(this);
    }
    
    public void ADICIONAR(Contato contato){
        contatos.add(contato);
        TelaPrin.AtualizarLista(this.listarContatos());
    }
    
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
    
    public void EXCLUIR(Contato contato) {
        this.excluirContato(contato.getNome());
        TelaPrin.AtualizarLista(this.listarContatos());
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

}