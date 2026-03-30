package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Detective Duel");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setResizable(false);

            window.setContentPane(new ScreenManagerPanel());

            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
