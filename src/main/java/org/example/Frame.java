package org.example;

import module java.desktop;

public class Frame extends JFrame {
    Color randomColor;
    JTextArea red = new JTextArea("R");
    JTextArea green = new JTextArea("G");
    JTextArea blue = new JTextArea("B");

    JButton send = new JButton("Mandar");
    JPanel panel = new JPanel(new GridLayout(1, 4));
    JPanel colorPanel = new JPanel();

    JPanel scorePanel = new JPanel(new GridLayout(1, 2));
    JLabel scoreLabel = new JLabel("0 Pontos", SwingConstants.CENTER);
    JLabel highScoreLabel = new JLabel("Recorde: 0", SwingConstants.CENTER);

    int score = 0;
    int highScore = 0;

    public Frame() {
        setSize(800, 500);
        setResizable(false);
        setLayout(new BorderLayout());

        randomColor = new Color(
                (int) (Math.random() * 256),
                (int) (Math.random() * 256),
                (int) (Math.random() * 256)
        );

        add(panel,BorderLayout.SOUTH);
        panel.add(red);
        red.setFont(new Font("", Font.BOLD, 40));
        red.setBorder(BorderFactory.createLineBorder(Color.black, 2));

        panel.add(green);
        green.setFont(new Font("", Font.BOLD, 40));
        green.setBorder(BorderFactory.createLineBorder(Color.black, 2));

        panel.add(blue);
        blue.setFont(new Font("", Font.BOLD, 40));
        blue.setBorder(BorderFactory.createLineBorder(Color.black, 2));

        panel.add(send);
        send.setFont(new Font("", Font.BOLD, 40));
        send.setBorder(BorderFactory.createLineBorder(Color.black, 2));

        add(colorPanel);
        colorPanel.setBackground(randomColor);

        add(scorePanel, BorderLayout.NORTH);

        scorePanel.add(scoreLabel);
        scoreLabel.setFont(new Font("", Font.BOLD, 30));

        scorePanel.add(highScoreLabel);
        highScoreLabel.setFont(new Font("", Font.BOLD, 30));

        setVisible(true);

        send.addActionListener(_ -> send());
    }


    void send() {
        int redPoints;
        int greenPoints;
        int bluePoints;

        try {
            redPoints = 254 - Math.abs(randomColor.getRed() - Integer.parseInt(red.getText()));
            greenPoints = 254 - Math.abs(randomColor.getGreen() - Integer.parseInt(green.getText()));
            bluePoints = 254 - Math.abs(randomColor.getBlue() - Integer.parseInt(blue.getText()));
        } catch (NumberFormatException e) {
            return;
        }

        score = redPoints + greenPoints + bluePoints;
        scoreLabel.setText(score + " Pontos");

        if (score > highScore) {
            highScore = score;
            highScoreLabel.setText("Recorde: " + highScore);
        }

        randomColor = new Color(
                (int) (Math.random() * 256),
                (int) (Math.random() * 256),
                (int) (Math.random() * 256)
        );

        colorPanel.setBackground(randomColor);
    }

}
