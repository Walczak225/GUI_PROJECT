import javax.swing.*;
import java.awt.*;

    public class MapImages extends JLabel {
        ImageIcon icon;

        MapImages(ImageIcon icon) {
            setImage(icon);
            setBackground(Color.blue);
        }

        public void setImage(ImageIcon icon) {
            this.icon = new ImageIcon(icon.getImage().getScaledInstance(150, 110, Image.SCALE_SMOOTH));
            setIcon(icon);
        }
    }

