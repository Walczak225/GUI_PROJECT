import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class HighScore_Menu extends JFrame implements ActionListener, MouseListener {
    final int frameHeight = 1080;
    final int frameWidth = 1920;
    ImageIcon highScoreLogo;
    ImageIcon icon;
    ImageIcon buttonAfter;
    ImageIcon menuButton;
    JPanel panelTop;
    JPanel panelBottom;
    JLabel label;
    JButton button;
    JList<Player> list;
    JScrollPane scroll;
    Container playerContainer;
    Scanner read;
    File HighscoreFile;

    HighScore_Menu() {
        highScoreLogo = new ImageIcon("Images/highscore_logo.png");
        icon = new ImageIcon("Images/Icon.jpg");
        menuButton = new ImageIcon("Images/menu_button.png");
        buttonAfter = new ImageIcon("Images/buttonMenu_after.png");

        this.setLayout(new FlowLayout());
        this.setTitle("HIGH SCORE");
        this.getContentPane().setBackground(Color.BLACK);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(frameWidth, frameHeight);
        this.setIconImage(icon.getImage());

        ArrayList<Player> PlayerList = new ArrayList<>();
        PlayerList = read();
        Collections.sort(PlayerList);

        DefaultListModel<Player> defaultListModel = new DefaultListModel<>();
        for (Player player : PlayerList) {
            defaultListModel.addElement(player);
        }
        list = new JList<>(defaultListModel);
        list.setVisibleRowCount(7);
        list.setPreferredSize(new Dimension(400, 300));
        list.setFont(new Font("Arial", Font.BOLD, 25));
        list.setForeground(Color.ORANGE);
        list.setBackground(Color.BLACK);
        scroll = new JScrollPane(list);

        playerContainer = getContentPane();

        // Add scroll pane (which contains the list) to the panelBottom

        panelBottom = new JPanel();
        panelBottom.setBackground(Color.black);
        panelBottom.setPreferredSize(new Dimension(500, 780));
        panelBottom.setLayout(new FlowLayout());
        panelBottom.add(scroll);

        // Button

        button = new JButton();
        button.setVisible(true);
        button.setIcon(menuButton);
        button.addActionListener(this);
        button.setAlignmentX(Component.BOTTOM_ALIGNMENT);
        button.setBackground(Color.black);
        button.setBorderPainted(false);
        button.addMouseListener(this);
        button.setFocusPainted(false);

        // Label

        label = new JLabel();
        label.setIcon(highScoreLogo);
        label.setBackground(Color.black);
        label.setOpaque(true);
        label.setBounds(790,150,400,200);

        // Panel
        panelTop = new JPanel();
        panelTop.setLayout(null);
        panelTop.add(label);
        panelTop.setBackground(Color.black);
        panelTop.setPreferredSize(new Dimension(1920, 300));

        panelBottom.add(button);

        this.add(panelTop);
        this.add(panelBottom);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            this.dispose();
            new Main_menu();
        }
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
        if (mouseEvent.getSource() == button) {
            button.setIcon(buttonAfter);
        }
    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == button) {
            button.setIcon(menuButton);
        }
    }

    public ArrayList<Player> read() {
        ArrayList<Player> list = new ArrayList<>();
        String Name;
        String PointsString;

        try {
            HighscoreFile = new File("Highscores.txt");
            read = new Scanner(HighscoreFile);
            while (read.hasNextLine()) {
                Name = read.nextLine();
                PointsString = read.nextLine();
                int Points = Integer.parseInt(PointsString);
                list.add(new Player(Name, Points));
            }
            read.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        return list;
    }
}
