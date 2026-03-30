package main;

import javax.swing.*;
import java.awt.*;

class Button extends JButton
{
    public Button(String text)
    {
        this.setText(text);
        this.setFont(new Font("SansSerif", Font.PLAIN, 15));
        this.setFocusPainted(false);
        this.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.setMaximumSize(new Dimension(220, 38));
        this.setOpaque(true);
        this.setBackground(Color.WHITE);
        this.setForeground(Color.BLACK);
        this.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        this.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
