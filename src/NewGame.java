import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class    NewGame extends JFrame implements ActionListener, MouseListener {

    final int frameHeight = 1080;
    final int frameWidth = 1920;

    JPanel topPanel;
    JPanel bottomPanel;
    JPanel middlePanel;
    JLabel firstLabel;
    JLabel secoundLabel;
    JLabel thirdLabel;
    JLabel fourthLabel;
    JLabel fifthLabel;
    JLabel logoLabel;
    JLabel exitLabel;
    JLabel menuLabel;
    JLabel highScoreLabel;

    JButton map1Button;
    JButton map2Button;
    JButton map3Button;
    JButton map4Button;
    JButton map5Button;
    JButton menuButton;
    JButton quitButton;
    JButton highScoreButton;


    ImageIcon icon;
    ImageIcon exitIcon;
    ImageIcon exitIconAfter;
    ImageIcon menuIcon;
    ImageIcon menuIconAfter;
    ImageIcon highscoreIcon;
    ImageIcon highscoreIconAfter;
    ImageIcon logo;
    ImageIcon mapFirstImage;
    ImageIcon mapFirstAfterImage;
    ImageIcon mapSecondImage;
    ImageIcon mapSecondAfterImage;
    ImageIcon mapThirdImage;
    ImageIcon mapThirdAfterImage;
    ImageIcon mapFourthImage;
    ImageIcon mapFourthAfterImage;
    ImageIcon mapFifthImage;
    ImageIcon mapFifthAfterImage;
    ScoreBar scoreBar;

    NewGame() {
        scoreBar = new ScoreBar();


        //Panels
        topPanel = new JPanel();
        middlePanel = new JPanel();
        bottomPanel = new JPanel();

        // Icons
        icon = new ImageIcon("Images/Icon.jpg");
        logo = new ImageIcon("Images/logo.png");

        //Exit Icon
        exitIcon = new ImageIcon("Images/exit_button.png");
        exitIconAfter = new ImageIcon("Images/exit_after.png");

        //Menu Icon
        menuIcon = new ImageIcon("Images/menu_button.png");
        menuIconAfter = new ImageIcon("Images/buttonMenu_after.png");

        //HighScore Icon
        highscoreIcon = new ImageIcon("Images/highscore_button.png");
        highscoreIconAfter = new ImageIcon("Images/highscore_after.png");

        //First Map Image
        mapFirstImage = new ImageIcon("Images/map1image.png");
        mapFirstAfterImage = new ImageIcon("Images/map1after.png");

        //Secound Map Image
        mapSecondImage = new ImageIcon("Images/map2image.png");
        mapSecondAfterImage = new ImageIcon("Images/map2after.png");

        //Third Map Image
        mapThirdImage = new ImageIcon("Images/map3image.png");
        mapThirdAfterImage = new ImageIcon("Images/map3after.png");

        //Fourth Map Image
        mapFourthImage = new ImageIcon("Images/map4image.png");
        mapFourthAfterImage = new ImageIcon("Images/map4after.png");

        //Fifth Map Image
        mapFifthImage = new ImageIcon("Images/map5image.png");
        mapFifthAfterImage = new ImageIcon("Images/map5after.png");

        // 1 Button Map
        map1Button = new JButton();
        map1Button.setIcon(mapFirstImage);
        map1Button.setBorderPainted(false);
        map1Button.setFocusPainted(false);
        map1Button.setBackground(Color.green);
        map1Button.setContentAreaFilled(false);
        map1Button.setVisible(true);
        map1Button.addMouseListener(this);

        // 2 Button Map
        map2Button = new JButton();
        map2Button.setIcon(mapSecondImage);
        map2Button.setBorderPainted(false);
        map2Button.setFocusPainted(false);
        map2Button.setBackground(Color.black);
        map2Button.setContentAreaFilled(false);
        map2Button.setVisible(true);
        map2Button.addMouseListener(this);

        //3 Button Map
        map3Button = new JButton();
        map3Button.setIcon(mapThirdImage);
        map3Button.setBorderPainted(false);
        map3Button.setFocusPainted(false);
        map3Button.setBackground(Color.black);
        map3Button.setContentAreaFilled(false);
        map3Button.setVisible(true);
        map3Button.addMouseListener(this);

        //4 Button Map
        map4Button = new JButton();
        map4Button.setIcon(mapFourthImage);
        map4Button.setBorderPainted(false);
        map4Button.setFocusPainted(false);
        map4Button.setBackground(Color.black);
        map4Button.setContentAreaFilled(false);
        map4Button.setVisible(true);
        map4Button.addMouseListener(this);

        //5 Button Map
        map5Button = new JButton();
        map5Button.setIcon(mapFifthImage);
        map5Button.setBorderPainted(false);
        map5Button.setFocusPainted(false);
        map5Button.setBackground(Color.black);
        map5Button.setContentAreaFilled(false);
        map5Button.setVisible(true);
        map5Button.addMouseListener(this);

        //Menu Button
        menuButton = new JButton();
        menuButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuButton.setIcon(menuIcon);
        menuButton.setBorderPainted(false);
        menuButton.setFocusPainted(false);
        menuButton.setBackground(Color.black);
        menuButton.setContentAreaFilled(false);
        menuButton.addMouseListener(this);


        //Quit Button
        quitButton = new JButton();
        quitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitButton.setIcon(exitIcon);
        quitButton.setBorderPainted(false);
        quitButton.setFocusPainted(false);
        quitButton.setContentAreaFilled(false);
        quitButton.setBackground(Color.black);
        quitButton.addMouseListener(this);

        //Highscore Button
        highScoreButton = new JButton();
        highScoreButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        highScoreButton.setIcon(highscoreIcon);
        highScoreButton.setBorderPainted(false);
        highScoreButton.setFocusPainted(false);
        highScoreButton.setContentAreaFilled(false);
        highScoreButton.setBackground(Color.black);
        highScoreButton.addMouseListener(this);


        //First Label
        firstLabel = new JLabel();
        firstLabel.setLayout(new BorderLayout());
        firstLabel.setPreferredSize(new Dimension(350, 300));
        firstLabel.setBackground(Color.black);
        firstLabel.setOpaque(true);
        firstLabel.add(map1Button);

        //Secound Label
        secoundLabel = new JLabel();
        secoundLabel.setLayout(new BorderLayout());
        secoundLabel.setPreferredSize(new Dimension(350, 300));
        secoundLabel.setBackground(Color.black);
        secoundLabel.setOpaque(true);
        secoundLabel.add(map2Button);

        //Third Label
        thirdLabel = new JLabel();
        thirdLabel.setLayout(new BorderLayout());
        thirdLabel.setPreferredSize(new Dimension(350, 300));
        thirdLabel.setBackground(Color.black);
        thirdLabel.setOpaque(true);
        thirdLabel.add(map3Button);

        //Fourth Label
        fourthLabel = new JLabel();
        fourthLabel.setLayout(new BorderLayout());
        fourthLabel.setPreferredSize(new Dimension(350, 300));
        fourthLabel.setBackground(Color.black);
        fourthLabel.setOpaque(true);
        fourthLabel.add(map4Button);

        //Fifth Label
        fifthLabel = new JLabel();
        fifthLabel.setLayout(new BorderLayout());
        fifthLabel.setPreferredSize(new Dimension(350, 300));
        fifthLabel.setBackground(Color.black);
        fifthLabel.setOpaque(true);
        fifthLabel.add(map5Button);


        //Logo Label
        logoLabel = new JLabel();
        logoLabel.setIcon(logo);
        logoLabel.setBackground(Color.black);
        logoLabel.setVisible(true);

        //Exit Label
        exitLabel = new JLabel();
        exitLabel.setIcon(exitIcon);
        exitLabel.setBackground(Color.black);
        exitLabel.setVisible(true);

        //Menu Label
        menuLabel = new JLabel();
        menuLabel = new JLabel();
        menuLabel.setIcon(menuIcon);
        menuLabel.setBackground(Color.black);
        menuLabel.setVisible(true);

        //HighScores label
        highScoreLabel = new JLabel();
        highScoreLabel = new JLabel();
        highScoreLabel = new JLabel();
        highScoreLabel.setIcon(highscoreIcon);
        highScoreLabel.setBackground(Color.black);
        highScoreLabel.setVisible(true);


        //Top Panel
        topPanel.setLayout(new FlowLayout());
        topPanel.setPreferredSize(new Dimension(1920, 360));
        topPanel.setBackground(Color.black);
        topPanel.add(logoLabel);

        // Bottom Panel
        middlePanel.setLayout(new FlowLayout());
        middlePanel.setPreferredSize(new Dimension(1920, 360));
        middlePanel.setBackground(Color.black);
        middlePanel.add(menuButton);
        middlePanel.add(highScoreButton);
        middlePanel.add(quitButton);


        //Middle Panel
        bottomPanel.setLayout(new FlowLayout());
        bottomPanel.setPreferredSize(new Dimension(1920, 360));
        bottomPanel.setBackground(Color.black);
        bottomPanel.add(firstLabel);
        bottomPanel.add(secoundLabel);
        bottomPanel.add(thirdLabel);
        bottomPanel.add(fourthLabel);
        bottomPanel.add(fifthLabel);



        this.add(topPanel);
        this.add(bottomPanel);
        this.add(middlePanel);
        this.setSize(new Dimension(frameWidth, frameHeight));
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.getContentPane().setBackground(Color.black);
        this.setIconImage(icon.getImage());
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == map1Button) {
            new MapFrame(MapLayout.getMap(0),scoreBar.points);
            this.dispose();

        } else if (mouseEvent.getSource() == map2Button) {
             new MapFrame(MapLayout.getMap(1),scoreBar.points);
            this.dispose();

        }else if (mouseEvent.getSource() == map3Button) {
            new MapFrame(MapLayout.getMap(2),scoreBar.points);
            this.dispose();

        }else if (mouseEvent.getSource() == map4Button) {
            new MapFrame(MapLayout.getMap(3),scoreBar.points);
            this.dispose();

        }else if (mouseEvent.getSource() == map5Button) {
            new MapFrame(MapLayout.getMap(4),scoreBar.points);
            this.dispose();

        } else if (mouseEvent.getSource() == menuButton) {
            new Main_menu();
            this.dispose();

        } else if (mouseEvent.getSource() == quitButton) {
            System.exit(0);

        } else if (mouseEvent.getSource() == highScoreButton) {
           new HighScore_Menu();
        }

    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {


    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {
        if (mouseEvent.getSource() == map1Button) {
            map1Button.setIcon(mapFirstAfterImage);

        } else if (mouseEvent.getSource() == map2Button) {
            map2Button.setIcon(mapSecondAfterImage);

        }else if (mouseEvent.getSource() == map3Button) {
            map3Button.setIcon(mapThirdAfterImage);

        }else if (mouseEvent.getSource() == map4Button) {
            map4Button.setIcon(mapFourthAfterImage);

        }else if (mouseEvent.getSource() == map5Button) {
            map5Button.setIcon(mapFifthAfterImage);

        } else if (mouseEvent.getSource() == menuButton) {
            menuButton.setIcon(menuIconAfter);

        } else if (mouseEvent.getSource() == quitButton) {
            quitButton.setIcon(exitIconAfter);

        } else if (mouseEvent.getSource() == highScoreButton) {
            highScoreButton.setIcon(highscoreIconAfter);
        }

    }

        @Override
        public void mouseExited (MouseEvent mouseEvent){
            if (mouseEvent.getSource() == map1Button) {
                map1Button.setIcon(mapFirstImage);

            } else if (mouseEvent.getSource() == map2Button) {
                map2Button.setIcon(mapSecondImage);

            }else if (mouseEvent.getSource() == map3Button) {
                map3Button.setIcon(mapThirdImage);

            }else if (mouseEvent.getSource() == map4Button) {
                map4Button.setIcon(mapFourthImage);

            }else if (mouseEvent.getSource() == map5Button) {
                map5Button.setIcon(mapFifthImage);

            }else if (mouseEvent.getSource() == menuButton) {
                menuButton.setIcon(menuIcon);

            } else if (mouseEvent.getSource() == quitButton) {
                quitButton.setIcon(exitIcon);

            } else if (mouseEvent.getSource() == highScoreButton) {
                highScoreButton.setIcon(highscoreIcon);
            }
        }
    }




