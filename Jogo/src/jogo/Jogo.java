/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jogo;
import javax.swing.*;
/**
 *
 * @author michel
 */
public class Jogo extends JPanel{

    /**
     * @param args the command line arguments
     */
    public Jogo() {
        JFrame tela = new JFrame("MiniJogo");
        
        
        Background fundo = new Background();
        tela.add(fundo);
        tela.setSize(700, 700);
        tela.setLocationRelativeTo(null);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setVisible(true);
        
    }
    public static void main(String[] args) {
        Jogo miniGame = new Jogo();
        
        
        
    }
    
}
