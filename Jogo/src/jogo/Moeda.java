/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogo;
import java.awt.*;
import javax.swing.ImageIcon;
/**
 *
 * @author michel
 */
public class Moeda {
    
    private int x , y ;
    private int largura = 35;
    private int altura = 35;
    private Image imagem;
    private boolean coletada = false;
    
            public Moeda (int x, int y){
            this.x = x;
            this.y = y;
            imagem =  new ImageIcon("Images/Moeda.png").getImage();
            }
            
            public void desenhar(Graphics g){
            if (!coletada){
            g.drawImage(imagem,x,y,largura,altura,null);
            }
            }
            public Rectangle getBounds() {
            return new Rectangle(x, y, largura, altura);
            }

            public boolean isColetada() {
            return coletada;
            }

            public void coletar() {
            coletada = true;
            }
}

