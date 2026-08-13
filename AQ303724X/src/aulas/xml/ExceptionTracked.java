/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aulas.xml;
import log.ExceptionLogTrack;

/**
 *
 * @author aluno
 */
public class ExceptionTracked {
    
    public static void main(String[] args) {
        ExceptionLogTrack.getInstance().addLog( new Exception( "Teste." )); 
    }
    
}
