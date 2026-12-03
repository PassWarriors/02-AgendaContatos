package br.edu.conexao;

import java.sql.Connection;     //Representa uma conexão com o banco.
import java.sql.DriverManager;	//Permite estabelecer conexões JDBC.
import java.sql.SQLException;	//Representa erros relacionados ao acesso ao banco.

public class Conexao {
	
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USUARIO = "root";
    private static final String SENHA = "";
    
    // Retorna uma conexão com o MySql
    public Connection getConexao() throws SQLException {
    	return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
    
    // Retorna uma conexão com a tabela (dbagenda)
    public Connection getConexaoAgenda() throws SQLException {
    	String urlAgenda = URL + "dbAgenda";
    	
    	return DriverManager.getConnection(urlAgenda, USUARIO, SENHA);
    }
    
    // Testar se consegue fazer conexão com o MySql
    public boolean testarConexao() {
    	//Substitui o comando SQL - "SELECT 1;"
        try (Connection conexao = getConexao()) {
            System.out.println("Conexão com MySQL estabelecida!");
            return true;

        } catch (SQLException e) {
            System.out.println("Falha na conexão com MySQL!");
            System.out.println("Motivo: " + e.getMessage());
            return false;
        }
    }
    
    // Retorna a versão do mysql para saber se está disponivel para usar
    public void verificarVersao() {
        try (Connection conexao = getConexao()) {
            String versao = conexao.getMetaData().getDatabaseProductVersion();
            //Substitui o comando SQL - "SELECT VERSION();"
            System.out.println("Versão do MySQL: " + versao);

        } catch (SQLException e) {
            System.out.println("Não foi possível verificar a versão do MySQL.");
        }
    }
}
