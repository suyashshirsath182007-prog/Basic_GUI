import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Gaming Zone");
        frame.setSize(600, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(20, 20, 35));
        panel.setLayout(null);

        // Gaming title
        JLabel title = new JLabel("GAMING ZONE");
        title.setBounds(150, 40, 300, 50);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.CYAN);
        title.setHorizontalAlignment(JLabel.CENTER);

        // Welcome message
        JLabel subtitle = new JLabel("Welcome Player!");
        subtitle.setBounds(200, 95, 200, 30);
        subtitle.setForeground(Color.WHITE);
        subtitle.setHorizontalAlignment(JLabel.CENTER);

        // Player name input
        JTextField playerName = new JTextField();
        playerName.setBounds(190, 135, 200, 30);
        playerName.setHorizontalAlignment(JTextField.CENTER);
        playerName.setText("Enter Player Name");

        // Buttons
        JButton start = new JButton("START GAME");
        start.setBounds(190, 185, 200, 45);

        JButton settings = new JButton("SETTINGS");
        settings.setBounds(190, 245, 200, 45);

        JButton exit = new JButton("EXIT");
        exit.setBounds(190, 305, 200, 45);

        // Start button action
        start.addActionListener(e -> {

            String name = playerName.getText().trim();

            if (name.isEmpty() || name.equals("Enter Player Name")) {

                JOptionPane.showMessageDialog(frame,
                        "Please enter your player name!");
            } else {

                JOptionPane.showMessageDialog(frame,
                        "Welcome " + name + "! Game Started!");

            }
        });

        // Settings button action
        settings.addActionListener(e -> {

            JOptionPane.showMessageDialog(frame,
                    "Gaming Settings\nVersion: 1.0\nMode: Normal");

        });

        // Exit button action
        exit.addActionListener(e -> {

            frame.dispose();

        });

        // Add components
        panel.add(title);
        panel.add(subtitle);
        panel.add(playerName);
        panel.add(start);
        panel.add(settings);
        panel.add(exit);

        frame.add(panel);

        frame.setVisible(true);
    }
}