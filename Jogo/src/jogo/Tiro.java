/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogo;
import java.awt.*;
import javax.swing.*;
/**
 *
 * @author michel
 */
public class Tiro {
    int x, y;
    int dano = 25;
    int velocidade = 20;
    int largura = 10;
    int altura = 10;
    Image especial;
 public Tiro(int x, int y) {
        this.x = x;
        this.y = y;
    }
 
    public void atualizar() {
        x += velocidade; // sobe na tela
    }
    // 💥 Colisão SEM usar Rectangle
                public boolean colideCom(Inimigo inimigo) {
                return x < inimigo.x + inimigo.largura &&
                x + largura > inimigo.x &&
                y < inimigo.y + inimigo.altura &&
                y + altura > inimigo.y;
    }
    public void desenhar(Graphics g) {
       
        g.setColor(Color.white);
        g.fillOval(x+15, y+15, 15, 10);
        
        //borda 
        g.setColor(new Color(0, 208, 255));
        g.drawOval(x+15, y+15, 15, 10);
    }
                public int getDano(){
                return dano;
                }
        public void desenharTiroEspecial(Graphics g , int velocidade){
        this.velocidade += velocidade;
        especial = new ImageIcon("Images/Special.png").getImage();
        g.drawImage(especial,x,y,85,85,null);
        }
}