import javax.swing.*;
import java.awt.*;

public class ScoreBar extends JPanel  {
    ImageIcon heart;

    int secondsPassed;
    int lives = 1;
    int time;
    int points;
    JLabel livesLabel;
    JLabel pointsLabel;
    JLabel timeLabel;
    Thread timerThread;




    ScoreBar() {

        heart = new ImageIcon("Images/heart.png");
        livesLabel = new JLabel("" + lives, heart, JLabel.CENTER);
        livesLabel.setBounds(0, -15, 100, 100);
        livesLabel.setBackground(Color.black);
        livesLabel.setForeground(Color.yellow);
        livesLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
        livesLabel.setOpaque(true);
        livesLabel.setHorizontalAlignment(JLabel.CENTER);
        livesLabel.setVerticalAlignment(JLabel.CENTER);

        pointsLabel = new JLabel("Points: " + points);
        pointsLabel.setBounds(200, -15, 100, 100);
        pointsLabel.setBackground(Color.black);
        pointsLabel.setForeground(Color.yellow);
        pointsLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
        pointsLabel.setOpaque(true);
        pointsLabel.setHorizontalAlignment(JLabel.CENTER);
        pointsLabel.setVerticalAlignment(JLabel.CENTER);

        timeLabel = new JLabel("Time: " + time + " sec");
        timeLabel.setBounds(400, -15, 100, 100);
        timeLabel.setBackground(Color.black);
        timeLabel.setForeground(Color.yellow);
        timeLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
        timeLabel.setOpaque(true);
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setVerticalAlignment(JLabel.CENTER);


        timerThread = new Thread(new Runnable() {
            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(1000);
                        secondsPassed++;
                        updateTimerLabel();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        timerThread.start();

        this.setSize(new Dimension(600, 100));
        this.setBackground(Color.black);
        this.setFont(new Font("MV Boli", Font.BOLD, 15));
        this.add(livesLabel);
        this.add(pointsLabel);
        this.add(timeLabel);
        this.setLayout(null);
        this.setVisible(true);
    }

    private void updateTimerLabel() {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                timeLabel.setText("Time: " + secondsPassed + " sec");
                timeLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
            }
        });
    }

    public int checkLives() {
        lives--;
        livesLabel.setText("" + lives);
        return lives;
    }
    public int addLives(){
        lives++;
        livesLabel.setText("" + lives);
        return lives;
    }




    public int checkPoints(Map map, Pacman pacman) {
        int pX = pacman.getX() / 30;
        int pY = pacman.getY() / 30;
        if (map.mapView[pY][pX] != 2) return points;
        map.mapView[pY][pX] = 1;
        points += 1;
        map.updateField(pX, pY);
        pointsLabel.setText("Points: " + points);

        return points;
    }
    public int getPoints(){
        return points;
    }






}
