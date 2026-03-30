package main;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStreamImpl;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.InputStream;
import java.net.URL;

public class StartupPanel extends JPanel {

    private final JLabel titleImageLabel = new JLabel("", SwingConstants.CENTER);
    

    public StartupPanel(Runnable onStart, Runnable onRules) {
        //setBackground(new Color(18, 18, 20));
        ImagePanel backImage = new ImagePanel();
        backImage.setPreferredSize(new Dimension(1100, 700));
        backImage.setBackgroundImage("assets/title.jpeg");
        add(backImage);
        backImage.setLayout(new BorderLayout());

        //title page
        titleImageLabel.setOpaque(false);
        titleImageLabel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        backImage.add(titleImageLabel, BorderLayout.NORTH);

        //buttons
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new GridBagLayout()); //easiest way to perfectly centre

        JPanel buttonBox = new JPanel();
        buttonBox.setOpaque(false);
        buttonBox.setLayout(new BoxLayout(buttonBox, BoxLayout.Y_AXIS));

        Button startBtn = new Button("Start Game");
        startBtn.setPreferredSize(new Dimension(240, 52));
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        Button rulesBtn = new Button("Rules");
        rulesBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        rulesBtn.setPreferredSize(new Dimension(240, 52));

        //styleButton(startBtn, true);
        //styleButton(rulesBtn, false);

        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        rulesBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        startBtn.addActionListener(e -> onStart.run());
        rulesBtn.addActionListener(e -> onRules.run());

        buttonBox.add(Box.createRigidArea(new Dimension(0, 40)));
        buttonBox.add(startBtn);
        buttonBox.add(Box.createRigidArea(new Dimension(0, 14)));
        buttonBox.add(rulesBtn);

        center.add(buttonBox);
        backImage.add(center, BorderLayout.CENTER);
    }
}
