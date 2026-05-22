import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class MapFrame extends JFrame implements ActionListener, KeyListener, Runnable {

    JLayeredPane jLayeredPane;
    Pacman pacman;
    ImageIcon pacmanRight;
    ImageIcon pacmanLeft;
    ImageIcon pacmanUp;
    ImageIcon pacmanDown;
    ImageIcon pacmanClose;
    int countOfWalls;
    int countIOfPoints;
    Map map;

    Ghost ghost1;
    Ghost ghost2;
    Ghost ghost3;
    ScoreBar scoreBar;
    JMenuBar menuBar;
    JMenu jMenu;
    JMenuItem jMenuItem;
    int currPoints;

    MapFrame(int[][] mapFrame, int points) {
        this.currPoints = points;
        menuBar = new JMenuBar();
        jMenu = new JMenu("EXIT");
        jMenuItem = new JMenuItem("EXIT");
        jMenuItem.addActionListener(this);
        jMenu.add(jMenuItem);
        menuBar.add(jMenu);
        jMenu.addActionListener(this);
        this.setJMenuBar(menuBar);
        map = new Map(mapFrame);
        pacmanRight = new ImageIcon("Images/pacmanRight.png");
        pacmanLeft = new ImageIcon("Images/pacmanLeft.png");
        pacmanUp = new ImageIcon("Images/pacmanUp.png");
        pacmanDown = new ImageIcon("Images/pacmanDown.png");
        pacmanClose = new ImageIcon("Images/pacmanClose");
        scoreBar = new ScoreBar();
        pacman = new Pacman(pacmanRight);
        pacman.setIcon(pacmanRight);
        ghost1 = new Ghost(new ImageIcon("images/ghostBlue.png"), map.mapView, pacman, scoreBar, map);
        ghost1.setBounds(540, 480, 30, 30);
        ghost2 = new Ghost(new ImageIcon("images/ghostRed.png"), map.mapView, pacman, scoreBar, map);
        ghost2.setBounds(540, 510, 30, 30);
        ghost3 = new Ghost(new ImageIcon("images/ghostPink.png"), map.mapView, pacman, scoreBar, map);
        ghost3.setBounds(540, 540, 30, 30);

        this.addKeyListener(this);


        map.setBounds(0, 0, 600, 600);
        countOfWalls = map.wallX.size();
        countIOfPoints = map.pointsX.size();

        pacman.setBounds(30, 30, 30, 30);
        scoreBar.setBounds(0, 600, 600, 100);
        ghost1.startMoving();
        ghost2.startMoving();
        ghost3.startMoving();
        jLayeredPane = new JLayeredPane();
        jLayeredPane.setPreferredSize(new Dimension(600, 600));
        jLayeredPane.add(map, JLayeredPane.DEFAULT_LAYER);
        jLayeredPane.add(scoreBar, JLayeredPane.DEFAULT_LAYER);
        jLayeredPane.add(pacman, JLayeredPane.PALETTE_LAYER);
        jLayeredPane.add(ghost1, JLayeredPane.PALETTE_LAYER);
        jLayeredPane.add(ghost2, JLayeredPane.PALETTE_LAYER);
        jLayeredPane.add(ghost3, JLayeredPane.PALETTE_LAYER);
        this.setJMenuBar(menuBar);
        this.setTitle("PACMAN MAP");
        this.setIconImage(pacmanRight.getImage());
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(new Dimension(600, 720));
        this.add(jLayeredPane);
        this.setVisible(true);

        Thread thread = new Thread(this);
        thread.start();

    }



    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int x = pacman.getX();
        int y = pacman.getY();
        boolean canMove = true;


        //Odjęcie 15 pkt
        if (map.mapView[y / 30][x / 30] == 3){
            scoreBar.points-=15;
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);


            //Dodanie 5 pkt do wyniku
        } else if (map.mapView[y / 30][x / 30] == 4) {
            scoreBar.points+=5;
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);


            //Usunięcie 1 życia
        } else if (map.mapView[y / 30][x / 30] == 5) {
            scoreBar.checkLives();
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);


            // Dodanie 15 pkt
        } else if (map.mapView[y / 30][x / 30] == 6) {
            scoreBar.points+=15;
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);

            //Dodanie prędkości + 1
        } else if (map.mapView[y / 30][x / 30] == 7) {
            pacman.actualSpeed+=1;
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);
            //Dodanie 1 życia
        }else if(map.mapView[y / 30][x / 30] == 8){
            scoreBar.addLives();
            map.mapView[y / 30][x / 30] = 1;
            map.updateField(x / 30, y / 30);
        }





        if (e.getKeyCode() == KeyEvent.VK_UP) {
            pacman.setCurrentIcon(pacmanUp);
            for (int i = 0; i < countIOfPoints; i++) {
                if (y - 30 == map.pointsY.get(i)
                        && (x == map.pointsX.get(i) || (x + 30 > map.pointsX.get(i) && x + 30 <= map.pointsX.get(i) + 30) || (x < map.pointsX.get(i) + 30 && x >= map.pointsX.get(i)))) {
                    scoreBar.checkPoints(map, pacman);
                }
            }
            for (int i = 0; i < countOfWalls; i++) {
                if (y - 30 == map.wallY.get(i)
                        && (x == map.wallX.get(i) || (x + 30 > map.wallX.get(i) && x + 30 <= map.wallX.get(i) + 30) || (x < map.wallX.get(i) + 30 && x >= map.wallX.get(i)))) {
                    canMove = false;
                }
            }
            if (canMove) {
                y -= pacman.actualSpeed;
            }

        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            pacman.setCurrentIcon(pacmanDown);
            for (int i = 0; i < countIOfPoints; i++) {
                if (y + 30 == map.pointsY.get(i)
                        && (x == map.pointsX.get(i) || (x + 30 > map.pointsX.get(i) && x + 30 <= map.pointsX.get(i) + 30) || (x < map.pointsX.get(i) + 30 && x >= map.pointsX.get(i)))) {
                    scoreBar.checkPoints(map, pacman);
                }
            }
            for (int i = 0; i < countOfWalls; i++) {
                if (y + 30 == map.wallY.get(i)
                        && (x == map.wallX.get(i) || (x + 30 > map.wallX.get(i) && x + 30 <= map.wallX.get(i) + 30) || (x < map.wallX.get(i) + 30 && x >= map.wallX.get(i)))) {
                    canMove = false;
                }
            }
            if (canMove) {
                y += pacman.actualSpeed;
            }
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            pacman.setCurrentIcon(pacmanLeft);
            for (int i = 0; i < countIOfPoints; i++) {
                if (x - 30 == map.pointsX.get(i)
                        && (y == map.pointsY.get(i) || (y + 30 > map.pointsY.get(i) && y + 30 <= map.pointsY.get(i) + 30) || (y < map.pointsY.get(i) + 30 && y >= map.pointsY.get(i)))) {
                    scoreBar.checkPoints(map, pacman);
                }
            }
            for (int i = 0; i < countOfWalls; i++) {
                if (x - 30 == map.wallX.get(i)
                        && (y == map.wallY.get(i) || (y + 30 > map.wallY.get(i) && y + 30 <= map.wallY.get(i) + 30) || (y < map.wallY.get(i) + 30 && y >= map.wallY.get(i)))) {
                    canMove = false;
                }
            }
            if (canMove) {
                x -= pacman.actualSpeed;
            }
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            pacman.setCurrentIcon(pacmanRight);
            for (int i = 0; i < countIOfPoints; i++) {
                if (x + 30 == map.pointsX.get(i)
                        && (y == map.pointsY.get(i) || (y + 30 > map.pointsY.get(i) && y + 30 <= map.pointsY.get(i) + 30) || (y < map.pointsY.get(i) + 30 && y >= map.pointsY.get(i)))) {
                    scoreBar.checkPoints(map, pacman);
                }
            }
            for (int i = 0; i < countOfWalls; i++) {
                if (x + 30 == map.wallX.get(i)
                        && (y == map.wallY.get(i) || (y + 30 > map.wallY.get(i) && y + 30 <= map.wallY.get(i) + 30) || (y < map.wallY.get(i) + 30 && y >= map.wallY.get(i)))) {
                    canMove = false;
                }
            }
            if (canMove) {
                x += pacman.actualSpeed;
            }
        }

        pacman.setLocation(x, y);
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    public void run() {
        while (true) {

            if (scoreBar.lives <= 0) {
                new NameInputPanel(scoreBar.points).setVisible(true);
                dispose();
                break;
            }




            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }




    @Override
    public void actionPerformed(ActionEvent actionEvent) {
            if (actionEvent.getSource() == jMenuItem){
                new NewGame();
                this.dispose();
            }
    }
}
