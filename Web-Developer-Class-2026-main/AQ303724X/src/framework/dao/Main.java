/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package framework.dao;

import java.util.ArrayList;

/**
 *
 * @author aluno
 */
public class Main {
    public static void main(String[] args) throws Exception {
        
        //Usuario usuario = new Usuario(51); 
        //usuario.setNome("Usuario 13"); 
        //usuario.setSenha("1313");
        
        //UsuarioDAO usuarioDAO = new UsuarioDAO(); 
        
        //usuarioDAO.insert(usuario); 
        
        //usuario.setNome("Usuário 13 13"); 
        //usuario.setSenha("3131"); 
        
        //usuarioDAO.update(usuario);
        //usuarioDAO.delete(usuario); 
        
        //Usuario usuario = new Usuario(123); 
        //usuario.setNome("Usuario 123"); 
        //usuario.setSenha("123");
        //UsuarioDAO usuarioDAO = new UsuarioDAO(); 
        //usuarioDAO.insert(usuario); 
        
        //Usuario usuario = new Usuario(321); 
        //usuario.setNome("Usuario 321"); 
        //usuario.setSenha("321");
        //UsuarioDAO usuarioDAO = new UsuarioDAO(); 
        //usuarioDAO.insert(usuario); 
        
        //Usuario usuario = new Usuario(325); 
        //usuario.setNome("Usuario 325"); 
        //usuario.setSenha("456");
        UsuarioDAO usuarioDAO = new UsuarioDAO(); 
        //usuarioDAO.insert(usuario); 
        
        ArrayList<Usuario> listaUsuarios = usuarioDAO.gettAll(); 
        System.out.println(listaUsuarios);
        
        Usuario usuario = usuarioDAO.getUnique(1951); 
        System.out.println( usuario );
        
        Usuario busca = usuarioDAO.getUnique(13); 
        System.out.println( busca );
     
    }
}

