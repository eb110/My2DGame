package src.main;

import src.entity.Player;
import src.tile.TileManager;

import javax.swing.*;
import java.awt.*;

//JPanel => game screen => 768 x 576
public class GamePanel extends JPanel implements Runnable {

    //Screen settings => 1tile = 1pixel
    final int originalTileSize = 16; //16x16 tiles
    final int scale = 3; // 16 x 3 / 16 x 3

    public final int tileSize = originalTileSize * scale; //48x48 tiles

    //game screen => 48 x 16 horizontal and 12 x 16 vertical => 4 : 3 ratio
    public final int maxScreenCol = 16; //48 x 16
    public final int maxScreenRow = 12; //48 x 12
    public final int screenWidth = tileSize * maxScreenCol; //768px
    public final int screenHeight = tileSize * maxScreenRow; //576px

    //WORLD SETTINGS

    //both sizes are related to current loaded map
    public final int maxWorldCol = 32;
    public final int maxWorldRow = 24;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;

    //FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();

    //start the time => start the flow of the game
    Thread gameThread;
    TileManager tileManager = new TileManager(this);
    public Player player = new Player(this, keyH);

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        //drawing of the component = offscreen painting buffer => improve rendering performance
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    //it automatically triggers the RUN of the thread
    public void startGameThread() {
        //GamePanels ends up within the Thread (this)
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        while(gameThread != null){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
                drawCount++;
            }

            if(timer >= 1000000000){
                System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }

    }

    public void update(){
        player.updatePlayerPosition();
    }

    public void paintComponent(Graphics g){

        //method that comes from JPanel (OO)
        super.paintComponent(g);

        //Graphics2D => sophisticated control over graphic element
        Graphics2D g2 = (Graphics2D)g;

        //layers approach - order is important
        tileManager.draw(g2);
        player.drawPlayer(g2);

        g2.dispose();
    }









    void sleepApproach() {
        //core of the game => LOOP
        //@Override
        //public void run2() {

        //time control => one second have 1 billion nanoseconds
        //double drawInterval = 1000000000 / FPS; // => 16666666.667
        //same as 1 second divided by 60 fps => 0.01667
        //so every element is drow on the screen by 0.01667 second part

        //double nextDrawTime = System.nanoTime() + drawInterval;

        //while(gameThread != null){
        //the processor unit is superfast so we have to control the time flow
        //long currentTime = System.nanoTime();

        // 1 UPDATE: update information such as character positions
        //update();

        // 2 DRAW: draw the screen with updated information
        //this calls paintComponent method.
        //repaint();


        //try {
        //double remainingDrawTime = nextDrawTime - System.nanoTime();
        //convert from nano to mili
        //remainingDrawTime /= 1000000;

        //if(remainingDrawTime < 0 ){
        //   remainingDrawTime = 0;
        //}

        //Thread.sleep((long)remainingDrawTime);

        //nextDrawTime += drawInterval;
        //} catch (InterruptedException e) {
        //e.printStackTrace();
        //}
        //}
        //}
    }
}
