package main;

import java.awt.*;
import javax.swing.*;

class ImagePanel extends JPanel 
{ 
    private Image backgroundImage;
    public void setBackgroundImage(String path)
    {
        backgroundImage = new ImageIcon(path).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);// x,y,width,height
    }
}
