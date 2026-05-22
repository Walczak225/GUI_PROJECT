import javax.swing.*;

public class Ghost extends JLabel implements Runnable {
    int speed;
    private boolean moving;
    float velX = 0;
    float velY = 0;
    private int[][] map;
    private int targetX;
    private int targetY;
    private int stepIndex;
    Pacman pacman;
    ScoreBar scoreBar;
    ImageIcon iconP;
    private UpdatableMap uMap;

    Ghost(ImageIcon icon, int[][] map, Pacman pacman, ScoreBar scoreBar, UpdatableMap uMap) {
        this.pacman = pacman;
        iconP = new ImageIcon("Images/pacmanClose.png");
        this.scoreBar = scoreBar;
        this.uMap = uMap;
        speed = 5;
        moving = true;
        setIcon(icon);
        this.map = map;
    }

    public void startMoving() {
        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        while (moving) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            stepIndex++;
            moveGhost();
        }
    }

    public int randInt(int min, int max) {
        return (int) (Math.random() * (max - min) + min);
    }

    public void moveGhost() {
        int x = (getX() + 15) / 30;
        int y = (getY() + 15) / 30;
        if (stepIndex%100 == 0) {
            int[] powers = {3, 4, 5, 6, 7, 8};
            map[y][x] = powers[randInt(0, powers.length)];
            uMap.updateField(x, y);
        }
        setLocation(getX() + (int) (velX * 30), getY() + (int) (velY * 30));

        int targetScreenX = targetX * 30;
        int targetScreenY = targetY * 30;
        if (targetX == 0 || targetY == 0 || Math.abs(targetScreenX - getX()) + Math.abs(targetScreenY - getY()) <= 8) {
            int rX = 0;
            int rY = 0;

            int totalDistanceToPlayer = Math.abs(pacman.getX() - getX()) + Math.abs(pacman.getY() - getY());
            if (totalDistanceToPlayer < 60){
                scoreBar.checkLives();
                pacman.setBounds(30, 30, 30, 30);
            }

            int dirX = velX > 0 ? 1 : velX < 0 ? -1 : 0;
            int dirY = velY > 0 ? 1 : velY < 0 ? -1 : 0;

            int newTargetX = x + dirX;
            int newTargetY = y + dirY;
            if (velY != 0 && newTargetX < map.length && newTargetY < map[0].length && newTargetY > 0 && newTargetX > 0) {
                int element = map[newTargetY][newTargetX];
                if (element != 0) {
                    rX = dirX;
                    rY = dirY;
                }
            } else {
                if (Math.random() > 0.5) {
                    rX = Math.random() > .5 ? 1 : -1;
                } else {
                    rY = Math.random() > .5 ? 1 : -1;
                }
            }

            velX = 0;
            velY = 0;

            int nextTargetX = x + rX;
            int nextTargetY = y + rY;

            if (nextTargetX >= map.length || nextTargetX >= map[0].length || nextTargetY < 0 || nextTargetX < 0) return;
            int element = map[nextTargetY][nextTargetX];
            if (element == 0) return;
            velX = (float) rX / 10;
            velY = (float) rY / 10;
            targetX = nextTargetX;
            targetY = nextTargetY;
        }

    }



}
