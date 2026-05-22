import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;


public class Map extends JPanel implements UpdatableMap {
    ImageIcon blueWallIcon;
    ImageIcon blackwallIcon;
    ImageIcon pointIcon;
    ImageIcon powerUpIconRED;
    ImageIcon powerUpIconBlue;
    ImageIcon powerUpIconGreen;
    ImageIcon powerUpIconYellow;
    ImageIcon powerUpIconPurple;
    ImageIcon powerUpPink;

    public ArrayList<Integer> wallX;
    public ArrayList<Integer> wallY;
    public ArrayList<Integer> pointsX;
    public ArrayList<Integer> pointsY;


    public int[][] mapView;


    Map(int[][]mapView) {
        this.mapView = mapView;

        blueWallIcon = new ImageIcon("Images/wallImage.png");
        blackwallIcon = new ImageIcon("Images/blackWall.png");
        pointIcon = new ImageIcon("Images/point.jpg");

        powerUpIconRED = new ImageIcon("Images/powerUpRed.jpg");
        powerUpIconYellow = new ImageIcon("Images/powerUpYellow.png");
        powerUpIconGreen = new ImageIcon("Images/powerUpGreen.png");
        powerUpIconPurple = new ImageIcon("Images/powerUpPurple.png");
        powerUpIconBlue = new ImageIcon("Images/powerUpBlue.png");
        powerUpPink = new ImageIcon("Images/powerUpPink.png");

        wallX = new ArrayList<Integer>();
        wallY = new ArrayList<Integer>();

        pointsX = new ArrayList<Integer>();
        pointsY = new ArrayList<Integer>();

        this.setSize(600, 600);
        this.setLayout(new GridLayout(20, 20, 0, 0));
        this.setBackground(Color.black);
        drawMap();

    }
    public void drawMap(){
        for (int i = 0; i < mapView.length; i++) {
            for (int j = 0; j < mapView.length; j++) {
                if (mapView[i][j] == 0) {
                    wallX.add(j * 30);
                    wallY.add(i * 30);
                    add(new MapImages(blueWallIcon));
                } else if (mapView[i][j] == 1) {
                    add(new MapImages(blackwallIcon));
                } else if (mapView[i][j] == 2) {
                    add(new MapImages(pointIcon));
                    pointsX.add(j * 30);
                    pointsY.add(i * 30);
                }
            }
        }
    }
    public void updateField(int x, int y) {
        Component[] components = getComponents();
        int currField = mapView[y][x];
        for (Component component : components) {
            MapImages mapImg = (MapImages) component;
            if (mapImg.getX() / 30 == x && mapImg.getY() / 30 == y) {
                if (currField == 0) {
                    mapImg.setImage(blueWallIcon);
                } else if (currField == 1) {
                    mapImg.setImage(blackwallIcon);
                } else if (currField == 2) {
                    mapImg.setImage(pointIcon);
                }else if (currField == 3) {
                    mapImg.setImage(powerUpIconRED);
                } else if (currField == 4) {
                    mapImg.setImage(powerUpIconBlue);
                } else if (currField == 5) {
                    mapImg.setImage(powerUpIconGreen);
                }else if (currField == 6) {
                    mapImg.setImage(powerUpIconPurple);
                } else if (currField == 7) {
                    mapImg.setImage(powerUpIconYellow);
                } else if (currField == 8) {
                    mapImg.setImage(powerUpPink);

                }
            }
        }
    }

    
}