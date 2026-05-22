import javax.swing.*;
import java.time.Instant;

public class Pacman extends JLabel {
    ImageIcon currIcon;
    private final Pacman pacman;
    int animationTime = 200;
    int actualSpeed;
    Pacman(ImageIcon currIcon){
        pacman = this;
        this.currIcon = currIcon;
        this.setIcon(currIcon);
        actualSpeed = 5;

        Thread t = new Thread(new Runnable() {
            ImageIcon closeIcon = new ImageIcon("Images/pacmanClose.png");



            @Override
            public void run() {
                boolean close = false;
                long currentTime = Instant.now().toEpochMilli();
                while (true){
                    long time = Instant.now().toEpochMilli();
                    long deltaTime = time - currentTime;
                    if (deltaTime < animationTime) continue;
                    currentTime = time;
                    try {
                        Thread.sleep(20);
                        if (close){
                            pacman.setIcon(pacman.getCurrentIcon());
                            close = false;
                        }else{
                            pacman.setIcon(closeIcon);
                            close = true;
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        });
        t.start();
    }
    public void setCurrentIcon (ImageIcon pacmanIcon){
        currIcon = pacmanIcon;
    }
    public  ImageIcon getCurrentIcon(){
        return currIcon;
    }



}
