/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogo;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;
import java.util.ArrayList;
import javax.swing.Timer;
/**
 *
 * @author michel
 */
public class Background extends JPanel implements KeyListener, ActionListener {
            
            private boolean state = false;
            private int x=100;
            private int y=100;
            private Image jogador;
            private int pontos = 0;
            private int velocidade = 55;
            private int inimigosMortos=0;
            boolean tiroEspecialAtivo = false;
            Timer timer;
            private ArrayList<Tiro> tiros = new ArrayList<>();
            private ArrayList<Inimigo> inimigos = new ArrayList<>();
            private Moeda moeda = new Moeda(300,350);
            private boolean podeDropar = true;
            
            private int moedasColetadas = 0 ;
            private int nivelDoJogo = 1;
            
            
            public Background (){
            setFocusable(true);
            addKeyListener(this);
            
            //Jogador
            jogador = new ImageIcon("Images/Sprite.png").getImage();
            
            
            //Inimigo
            inimigos.add(new Inimigo(400,300,85,85));
            
            //Timer do tiro 
            timer = new Timer (45, this);
            timer.start();
            
            
            }
            public boolean getGame(){
            return state;
            }
            public void respawnMoeda(){
            Random random = new Random();
            
            int x = random.nextInt(630 - 35);
            int y = random.nextInt(630 - 35);
            
            moeda = new Moeda(x,y);
            
            }
            
            //paintComponent área de Desenho no JPanel
            @Override
            protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            
            //Cor de Fundo
            //Image Fundo = new ImageIcon("Images/fundo.png").getImage();
            //g.drawImage(Fundo, 0,0,700,700,this);
            if(nivelDoJogo == 1){
            g.setColor(new Color(83, 145, 87));
            g.fillRect(0, 0, 700, 700); 
            g.drawImage(jogador, x, y, 125, 145,this);
            }else{
            g.setColor(new Color(47, 53, 66));
            g.fillRect(0, 0, 700, 700); 
            g.drawImage(jogador, x, y, 125, 145,this);
            }
            //Moeda do Jogo
            moeda.desenhar(g);
            
            
            //Contador de Pontos
            Image coin = new ImageIcon("Images/Moeda.png").getImage();
            g.drawImage(coin, 8, 45, 40,40, null);
            g.setFont(new Font("Corbel", Font.BOLD, 35));
            
             g.setColor(Color.black);
             g.drawString("x " +moedasColetadas, 48, 72);
            
            g.setColor(new Color(255, 225, 0));
            g.drawString("x " +moedasColetadas, 46, 70);
            
            
            
            //desenhar tiros
            for (Tiro t : tiros) {
            
            //Tiro Especial
            if(tiroEspecialAtivo == true ){
            t.desenharTiroEspecial(g , 5);
            Image imageDrop = new ImageIcon("Images/Drop.png").getImage();
            g.drawImage(imageDrop, 130, 35, 65,65, this);
            String powerTexto = "Power Up!";
            g.drawString(powerTexto, 280, 80);
            
            }else{
            t.desenhar(g);
            }
            }
            
            //Desenhar inimigos
            
            for (Inimigo i  : inimigos){
                if(nivelDoJogo == 1){
            i.desenhar(g);
            }else{
                i.desenhar2(g);
                  }
            }
            }
            
            @Override
            public void actionPerformed(ActionEvent e) {
                
            //Colisão da Moeda com Jogador
            
            if (!moeda.isColetada()) {
            Rectangle jogadorBounds = new Rectangle(x, y, 100, 100);
            
            if (jogadorBounds.intersects(moeda.getBounds())) {
            moeda.coletar();
            System.out.println("Pegou a moeda!");
            moedasColetadas += 1;
            
                if(moedasColetadas < 15){
                respawnMoeda();
                }
            }
            }
                
            // atualizar tiros
            for (int i = 0; i < tiros.size(); i++){
            tiros.get(i).atualizar();
            Tiro atira = tiros.get(i);
            
            
            
            for(int j = 0; j <inimigos.size(); j++){
            Inimigo inimigo = inimigos.get(j);
            
            if(atira.colideCom(inimigo)){
            tiros.remove(i);
            
            //Dano do Tiro no Inimigo;
            int dano = 25;
            inimigo.setVida(dano);
            //Mata o Inimigo 
            
            if(inimigo.getVida() == 0){
            inimigos.remove(j);
            inimigosMortos +=1;
            }
            
            
            int countIni = inimigosMortos;
            
            
            //Mata o inimigo
            
            if(inimigo.getVida() == 0 && inimigosMortos <= 17){
                
            //Lógica do Tiro Especial 
            
            long tempoAtivacao;
            long duracao = 8000;
            
            if(podeDropar == true){
            Random random = new Random();
            int sorteio = random.nextInt(7);
            
            //Power Up ativa
            if(sorteio == 5 || sorteio == 1){
            System.out.print("Power Up Ativado");
            tiroEspecialAtivo = true;
            podeDropar = false;
            tempoAtivacao = System.currentTimeMillis();
             
            if (tiroEspecialAtivo) {
            long tempoAtual = System.currentTimeMillis();

            if (tempoAtual - tempoAtivacao > duracao) {
                tiroEspecialAtivo = false;
                
                System.out.println("Tiro especial acabou!");
            }
            }
            }
            }
            inimigos.add(new Inimigo((int)(Math.random() * 550 ),(int)(Math.random() * 530),85,85));
            System.out.print("\n -Personagem F9x : 10 de DANO  ");
            System.out.print("Inimigos Derrotados[ "+countIni+" ]");
            }
            //Lógica que Mostra A Mensagem "Nível Concluído"
           
            if(inimigosMortos == 17){
                
                System.out.print("\n--Nivel 1 Concluido!--");
                nivelDoJogo = 2;
            }
            
            
            
            i--;
            break;
            }
            
             
            }
            }
            
             repaint();
             
            }
            
            
           
    @Override
    public void keyTyped(KeyEvent e) {
    }
    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int larguraTela = 680;
        int alturaTela = 630;
        int tamanhoJogador = 100;
        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_W && y > 0) y -= velocidade;
        if (tecla == KeyEvent.VK_S && y < alturaTela - tamanhoJogador) y += velocidade;
        if (tecla == KeyEvent.VK_A && x > 0 ) x -= velocidade;
        if (tecla == KeyEvent.VK_D && x < larguraTela - tamanhoJogador) x += velocidade;
        
        if (tecla == KeyEvent.VK_SPACE) {
        tiros.add(new Tiro(x + 20, y)); // sai do jogador
        }

        repaint(); // atualiza a tela
        
        /* Como funciona:
        x > 0 → impede sair pela esquerda
        y > 0 → impede sair por cima
        x < largura - tamanho → impede sair pela direita
        y < altura - tamanho → impede sair por baixo*/
    }



  

}

