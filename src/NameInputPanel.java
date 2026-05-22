import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class NameInputPanel extends JFrame implements ActionListener {
    private JTextField nameField;
    private JButton submitButton;
    private JLabel nameLabel;
    private int score;
    ImageIcon icon;

    public NameInputPanel(int score) {
        icon = new ImageIcon("Images/ghost1.png");
        this.score = score;
        this.setIconImage(icon.getImage());

        setTitle("GAME OVER");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.black);

        JLabel promptLabel = new JLabel("Podaj nick:");
        promptLabel.setForeground(Color.yellow);
        promptLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
        promptLabel.setBounds(10, 20, 100, 25);
        panel.add(promptLabel);

        nameField = new JTextField(20);
        nameField.setBackground(Color.black);
        nameField.setFont(new Font("MV Boli", Font.BOLD, 15));
        nameField.setForeground(Color.yellow);
        nameField.setBounds(120, 20, 150, 25);
        panel.add(nameField);


        submitButton = new JButton("Wyślij");
        submitButton.setBounds(90, 60, 100, 25);
        submitButton.addActionListener(this);
        panel.add(submitButton);

        nameLabel = new JLabel("");
        nameLabel.setBounds(10, 90, 260, 25);
        nameLabel.setFont(new Font("MV Boli", Font.BOLD, 15));
        nameLabel.setForeground(Color.yellow);
        panel.add(nameLabel);



        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {

        String name = nameField.getText();
        nameLabel.setText("Witaj, " + name + "! Twój wynik: " + score);

        try {
            FileWriter writer = new FileWriter("Highscores.txt", true);
            writer.write(name + "\n" + score + "\n");
            writer.close();
        } catch (IOException ee) {
            ee.printStackTrace();
        }
        if (actionEvent.getSource() == submitButton){
            new HighScore_Menu();
            dispose();
        }
    }
    }
