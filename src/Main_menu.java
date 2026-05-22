import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class Main_menu extends JFrame implements ActionListener, MouseListener {
    final int frameHeight = 1080;
    final int frameWidth = 1920;

    JLabel label1;
    JPanel panel1;


    ImageIcon image;
    ImageIcon startIcon;
    ImageIcon afterStart;
    ImageIcon afterHighscore;
    ImageIcon afterExit;
    ImageIcon highScoreIcon;
    ImageIcon exitIcon;
    ImageIcon logo;

    JButton buttonStart;
    JButton buttonHighscore;
    JButton buttonExit;





    Main_menu() {
        // Icons4
        startIcon = new ImageIcon("Images/newgame_button.png");
        afterStart = new ImageIcon("Images/newgame_after.png");

        highScoreIcon = new ImageIcon("Images/highscore_button.png");
        afterHighscore = new ImageIcon("Images/highscore_after.png");

        exitIcon = new ImageIcon("Images/exit_button.png");
        afterExit = new ImageIcon("Images/exit_after.png");

        image = new ImageIcon("Images/Icon.jpg");
        logo = new ImageIcon("Images/Logo.png");


        // Label
        label1 = new JLabel();
        label1.setIcon(logo);
        label1.setAlignmentX(Component.CENTER_ALIGNMENT);


        // Panel1
        panel1 = new JPanel();
        panel1.setBackground(Color.black);
        panel1.setLayout(new BoxLayout(panel1, BoxLayout.Y_AXIS));


        // Start button
        buttonStart = new JButton();
        buttonStart.addActionListener(this);
        buttonStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonStart.setIcon(startIcon);
        buttonStart.setBackground(Color.black);
        buttonStart.setBorderPainted(false);
        buttonStart.addMouseListener(this);
        buttonStart.setFocusPainted(false);
        panel1.add(buttonStart);
        panel1.add(Box.createRigidArea(new Dimension(0, 20)));

        // High Score button
        buttonHighscore = new JButton();
        buttonHighscore.addActionListener(this);
        buttonHighscore.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonHighscore.setIcon(highScoreIcon);
        buttonHighscore.setBackground(Color.black);
        buttonHighscore.setBorderPainted(false);
        buttonHighscore.addMouseListener(this);
        buttonHighscore.setFocusPainted(false);
        panel1.add(buttonHighscore);
        panel1.add(Box.createRigidArea(new Dimension(0, 20)));

        // Exit button
        buttonExit = new JButton();
        buttonExit.addActionListener(this);
        buttonExit.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonExit.setIcon(exitIcon);
        buttonExit.setBorderPainted(false);
        buttonExit.setFocusPainted(false);
        buttonExit.setBackground(Color.black);
        buttonExit.addMouseListener(this);
        panel1.add(buttonExit);

        // Frame settings
        this.setTitle("PACMAN");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameWidth, frameHeight);
        this.setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        this.add(Box.createRigidArea(new Dimension(0, 50)));
        this.add(label1);
        this.add(panel1);

        this.getContentPane().setBackground(Color.black);
        this.setIconImage(image.getImage());
        this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        {
            if (e.getSource() == buttonStart) {
                this.dispose();
               new NewGame();

            } else if (e.getSource() == buttonHighscore) {
                
                this.dispose();
                new HighScore_Menu();

            } else if (e.getSource() == buttonExit) {
                System.exit(0);
            }


        }

    }

    public static void main(String[] args) {
        new Main_menu();
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == buttonStart){
            buttonStart.setIcon(afterStart);
        } else if (mouseEvent.getSource() == buttonHighscore) {
            buttonHighscore.setIcon(afterHighscore);
        } else if (mouseEvent.getSource() == buttonExit) {
            buttonExit.setIcon(afterExit);
        }

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == buttonStart){
            buttonStart.setIcon(startIcon);
        } else if (mouseEvent.getSource() == buttonHighscore) {
            buttonHighscore.setIcon(highScoreIcon);
        } else if (mouseEvent.getSource() == buttonExit) {
            buttonExit.setIcon(exitIcon);

        }

    }


}
