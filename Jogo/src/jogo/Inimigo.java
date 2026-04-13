/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogo;
import java.awt.*;
import javax.swing.*;
import javax.swing.ImageIcon;
/**
 *
 * @author michel
 */
public class Inimigo {
    
    int x, y;
    int largura, altura;
    private Image inimigo;
    private int VidaAtual;
    private int vidaTotal = 50;
    boolean estaVivo;
    
    

            public Inimigo(int x, int y, int largura, int altura) {
            this.x = x;
            this.y = y;
            this.largura = largura;
            this.altura = altura;
            
            inimigo = new ImageIcon("Images/inimigo.png").getImage();
                    
            }
            
            //Método para desenhar o inimigo
            public void desenhar(Graphics g){
            g.drawImage(inimigo, x, y, altura,largura,null);
            
            //vida do inimigo
            int barraX = x;
            int barraY = y + 85;
            //barra de vida
            g.setColor(new Color(250, 70, 70));
            g.fillRect(barraX + 20, barraY, vidaTotal, 10);
            //borda da barra
            g.setColor(Color.black);
            g.drawRect(barraX + 20,barraY,vidaTotal,10);
            }
            //Inimigo do Nivel 2
            public void desenhar2(Graphics g){
            inimigo = new ImageIcon("Images/inimigo2.png").getImage();
            g.drawImage(inimigo, x, y, altura,largura,null);
            //vida do inimigo
            int barraX = x;
            int barraY = y + 85;
            //barra de vida
            g.setColor(new Color(250, 70, 70));
            g.fillRect(barraX + 20, barraY, vidaTotal, 10);
            //borda da barra
            g.setColor(Color.black);
            g.drawRect(barraX + 20,barraY,vidaTotal,10);
            }
            
             // Área de colisão
            public Rectangle getBounds() {
            return new Rectangle(x, y, largura, altura);
            }
            public int getVida(){
            return this.vidaTotal;
            }
            public int setVida(int dano){
            return this.vidaTotal = vidaTotal - dano;
            }
            
}            