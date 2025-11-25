
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.*; 

public class action extends JPanel implements ActionListener, KeyListener {

    private static final int TILE_SIZE = 50;
    private BufferedImage skyImage;
    private BufferedImage brickImage;
    private BufferedImage groundImage;
    private BufferedImage emptyImage;
    Image standImage;
    Image cungImg;
    Image[] ban;
    Image[] go;
    Image[] nhay;
    Timer gameLoop;
    private int[][] mapData = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,0, 0, 0, 0, 0, 0, },
        {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2,2, 2, 2, 2, 2, 2, },
        {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4,4, 4, 4, 4, 4, 4, },
        {4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4,4, 4, 4, 4, 4, 4, },
    };

    
    class gunImg{
        int width;
        int high;
        gunImg(int width,int high){
            this.width=width;
            this.high=high;
        }
    }
    class runImg{
        int width;
        int high;
        runImg(int width,int high){
            this.width=width;
            this.high=high;
        }
    }
    class jumpImg{
        int y;
        int width;
        int high;
        jumpImg(int y,int width,int high){
            this.y=y;
            this.width=width;
            this.high=high;
        }
    }
    int xNv=50,yNv=250;
    class dan {
        int x, y;
        int vx; 

        dan(int x, int y, int vx) {
            this.x = x;
            this.y = y;
            this.vx = vx;
        }
    }

    ArrayList<gunImg> guns = new ArrayList<gunImg>() {{
        add(new gunImg(50, 100));
        add(new gunImg(50, 100));
        add(new gunImg(100, 100));
    }};

    ArrayList<runImg> run = new ArrayList<runImg>() {{
        add(new runImg(50, 100));
        add(new runImg(50, 100));
        add(new runImg(50, 100));
    }};

    ArrayList<jumpImg> jump = new ArrayList<jumpImg>() {{
        add(new jumpImg(0,40, 100));
        add(new jumpImg(-50,40, 100));
        add(new jumpImg(0,40, 100));
    }};

    ArrayList<dan> dans;

    int mapRows = mapData.length;
    int mapCols = mapData[0].length; 
    int broadWidth = mapCols * TILE_SIZE;  
    int broadHeight = mapRows * TILE_SIZE; 
    int currentGun=0;
    int currentRun=0;
    int currentJump=0;
    //logic game
    boolean check_gun=false;
    boolean check_run=false;
    boolean isLeft = false;
    boolean check_jump = false;

    Timer placeFigureTimer;
    Timer placeJump;
    action() {
    
        setPreferredSize(new Dimension(broadWidth, broadHeight));
        requestFocusInWindow();
        setBackground(Color.blue); 
        setFocusable(true);
        addKeyListener(this);
        ban=new Image[3];
        go=new Image[3];
        nhay=new Image[3];
        dans=new ArrayList<dan>();
        try {
            skyImage = ImageIO.read(new File("sky.png"));
            brickImage = ImageIO.read(new File("brick.png"));
            groundImage = ImageIO.read(new File("ground.png"));
            emptyImage = ImageIO.read(new File("empty.png"));
            standImage =new ImageIcon(getClass().getResource("./stand.png")).getImage();
            ban[0]=new ImageIcon(getClass().getResource("./gun1.png")).getImage();
            ban[1]=new ImageIcon(getClass().getResource("./gun2.png")).getImage();
            ban[2]=new ImageIcon(getClass().getResource("./gun3.png")).getImage();
            go[0]=new ImageIcon(getClass().getResource("./run1.png")).getImage();
            go[1]=new ImageIcon(getClass().getResource("./run2.png")).getImage();
            go[2]=new ImageIcon(getClass().getResource("./run3.png")).getImage();
            nhay[0]=new ImageIcon(getClass().getResource("./jump1.png")).getImage();
            nhay[1]=new ImageIcon(getClass().getResource("./jump2.png")).getImage();
            nhay[2]=new ImageIcon(getClass().getResource("./jump3.png")).getImage();
            cungImg=new ImageIcon(getClass().getResource("./cung.png")).getImage();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Lỗi: Không thể tải file ảnh map!");
        }

        
        placeFigureTimer=new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                updateFrame();
            }
        });
        placeJump=new Timer(200, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                updateJump();
            }
        });
        placeJump.start();
        placeFigureTimer.start();
        gameLoop= new Timer(1000/60,this);
        gameLoop.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        for (int row = 0; row < mapData.length; row++) {
            for (int col = 0; col < mapData[row].length; col++) {
                int tileType = mapData[row][col];
                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;

                switch (tileType) {
                    
                    case 0: 
                        if (skyImage != null) {
                            g.drawImage(skyImage, x, y, TILE_SIZE, TILE_SIZE, this);
                        }
                        break;
                    case 1: 
                        if (brickImage != null) {
                            g.drawImage(brickImage, x, y, TILE_SIZE, TILE_SIZE, this);
                        }
                        break;
                    case 2: 
                        if (groundImage != null) {
                            g.drawImage(groundImage, x, y, TILE_SIZE, TILE_SIZE, this);
                        }
                        break;
                    case 4:
                        if (emptyImage != null) {
                            g.drawImage(emptyImage, x, y, TILE_SIZE, TILE_SIZE, this);
                        }
                        break;
                    default:
                        
                        g.setColor(Color.BLACK);
                        g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                }
            }
        }
        Image imgToDraw;
        int w, h;
        int y_jump=0;
        if (check_gun) {
            imgToDraw = ban[currentGun];
            w = guns.get(currentGun).width;
            h = guns.get(currentGun).high;
        } else if (check_run) {
            imgToDraw = go[currentRun];
            w = run.get(currentRun).width; 
            h = run.get(currentRun).high;
        }else if(check_jump){
            imgToDraw = nhay[currentJump];
            y_jump=jump.get(currentJump).y;
            w = jump.get(currentJump).width; 
            h = jump.get(currentJump).high;
        } else{
            imgToDraw = standImage;
            w = 40;
            h = 100;
        }

        if (isLeft){
            g.drawImage(imgToDraw, xNv + w, yNv+y_jump, -w, h, null);
        } else {
           
            g.drawImage(imgToDraw, xNv, yNv+y_jump, w, h, null);
        }

        for(int i=0;i<dans.size();i++){
            dan temp=dans.get(i);
            if (temp.vx < 0) {
                g.drawImage(cungImg, temp.x + 25, temp.y, -25, 15, null);
            } else {
                g.drawImage(cungImg, temp.x, temp.y, 25, 15, null);
            }
        }
    }
    private void updateFrame() {
        if(check_gun){
            currentGun++;
            if (currentGun == 2) {
                if (isLeft) {
                    dans.add(new dan(xNv - 10, yNv + 35, -10));
                } else {
                    dans.add(new dan(xNv + 40, yNv + 35, 10));
                }
            }
        }
        if(check_run){
            currentRun++;
            if(isLeft){
                xNv-=5;
            }else{
                xNv+=5;
            }
        }
        
        if (currentRun >= go.length) {
            currentRun = 0;
        }
        if (currentGun >= ban.length) {
            currentGun = 0;
            check_gun=false;
        }
        
    }
    private void updateJump() {
        
        if(check_jump){
            currentJump++;

        }
        if (currentJump >= jump.size()) {
            currentJump = 0;
            check_jump=false;
        }
        
    }
    
    public void updateDan(){
        for(int i=0;i<dans.size();i++){
            dan temp=dans.get(i);
            temp.x += temp.vx;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if( e.getKeyCode()==KeyEvent.VK_J ){
            check_gun=true;
        }
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            
            check_run=true;
            isLeft=false;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            check_run = true;
            isLeft = true;  
        }
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            check_jump = true;  
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_LEFT) {
            check_run = false;
            currentRun = 0;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateDan();
        repaint();
    }
}