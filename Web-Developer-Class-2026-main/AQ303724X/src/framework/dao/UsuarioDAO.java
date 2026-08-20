/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package framework.dao;

//vou pegar tudo de usuario 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import framework.config.AppConfig; 
import java.sql.Statement;
import java.sql.ResultSet; 
import java.sql.ResultSetMetaData;

public class UsuarioDAO extends DataAcessObject <Usuario> {

    @Override
    public void insert(Usuario t) throws SQLException {
        
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        String dml = "INSERT INTO usuario (id, nome, senha) values (?, ?, ?)"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
         
        preparedStatement.setInt (1, t.getId()); 
        preparedStatement.setString (2, t.getNome()); 
        preparedStatement.setString (3, t.getSenha()); 
        
        preparedStatement.execute(); 
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
        
    }

    @Override
    public void update(Usuario t) throws SQLException {
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        String dml = "UPDATE usuario SET nome = ?, senha = ? WHERE id = ?"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
         

        preparedStatement.setString (1, t.getNome()); 
        preparedStatement.setString (2, t.getSenha()); 
        preparedStatement.setInt (3, t.getId()); 
        
        preparedStatement. execute(); 
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
    }

    @Override
    public void delete(Usuario t) throws SQLException {
       
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        
        //inventa uma tabela, e crie um dao, veja se esta funcionando o crud
        //previne sql injection 
        //prova: uma tabela para alterar - pegar o bin e alterar o dao 
        //criar tabela - bin novo e dao novo e criar tabela 
        //app config - false true  
        String dml = "DELETE FROM usuario WHERE id = ?"; 
        
        PreparedStatement preparedStatement = connection.prepareStatement(dml);
         
        preparedStatement.setInt (1, t.getId()); 
        
        preparedStatement. execute(); 
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
                
    }

    @Override
    public Usuario getUnique(Object... values) throws SQLException {
        
        Usuario resultado = null; 
        
        String dql = "SELECT * FROM usuario WHERE id = ?"; 
        
        Connection connection = DataBaseConnections.getInstance().getConnection( );
        PreparedStatement preparedStatement = connection.prepareStatement(dql);
        
        preparedStatement.setInt( 1, (int) values[0] );  
        
        if (AppConfig.getInstance().getConfig("settings", "verbose").equals("true") ) { 
            System.out.println(preparedStatement); 
        }
         
        ResultSet resultSet = preparedStatement.executeQuery(); 
        
        boolean status = resultSet.next(); 
        
        if ( status == true ) { 
            resultado = new Usuario( (int) resultSet.getObject(1));
            
            resultado.setNome ( (String) resultSet.getObject(2)); 
            resultado.setSenha ( (String) resultSet.getObject(3)); 
        }
        
        resultSet.close();
        preparedStatement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
        
        //vou passar minhas chaves primarias e ele tem que meretornar uma instancia, um ususario 
        
    }

    @Override
    public ArrayList<Usuario> gettAll() throws SQLException {
        
        ArrayList<Usuario> resultado = new ArrayList<>(); 
        
        String dql = "SELECT * FROM usuario"; 
        
        Connection connection = DataBaseConnections.getInstance().getConnection(); 
       
        Statement statement = connection.createStatement(); 
        
        ResultSet resultSet = statement.executeQuery(dql); 
        //ResultSetMetaData resultSetMetaData = resultSet.getMetaData(); 
        
        while ( resultSet.next() ) { 
            
            Usuario usuario = new Usuario ( (int) resultSet.getObject(1) ); 
            usuario.setNome( (String) resultSet.getObject(2)); 
            usuario.setSenha( (String) resultSet.getObject (3 ));
        
            resultado.add(usuario); 
            //for (int i = 1; i <= resultSetMetaData.getColumnCount(); i++) { 
              //  Usuario usuario = new Usuario ( resultSet.getObject(1) ); 
            //}
        }
        resultSet.close();
        statement.close(); 
        DataBaseConnections.getInstance().closeConnection(connection);
        
        return resultado;
    }
    
    
}
