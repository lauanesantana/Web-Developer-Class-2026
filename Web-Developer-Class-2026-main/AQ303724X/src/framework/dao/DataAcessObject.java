/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package framework.dao;

import java.sql.SQLException; 
import java.util.ArrayList;

public abstract class DataAcessObject <T> {
    //t esta representando um objeto persistente, 
    //aqui ele deve ser armazenado no banco de dados para que ele seja passivel de ser recuperado posterioemnte 
    
    public abstract void insert (T t) throws SQLException; 
    public abstract void update (T t) throws SQLException; 
    public abstract void delete (T t) throws SQLException; 
    
    public abstract T getUnique(Object... values) throws SQLException; 
    public abstract ArrayList <T> gettAll () throws SQLException; 
}
