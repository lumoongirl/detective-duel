package main;

import javax.swing.*;
import java.awt.*;

public class ScreenManagerPanel extends JPanel {

    private final CardLayout layout = new CardLayout();

    private final StartupPanel startup;
    private final BoardPanel board;

    private static final String STARTUP = "STARTUP";
    private static final String BOARD = "BOARD";

    public ScreenManagerPanel() {
        setLayout(layout);

        startup = new StartupPanel(this::startGame, this::showRulesPopup);
        board = new BoardPanel(this::endTurn);

        add(startup, STARTUP);
        add(board, BOARD);

        layout.show(this, STARTUP);
    }

    private void startGame() {
        board.currentPlayer = board.player1;
        layout.show(this, BOARD);

        //set border + show popup for Player 1
        board.setPlayerTheme(board.currentPlayer);
        JOptionPane.showMessageDialog(
                SwingUtilities.getWindowAncestor(this),
                "Player 1's turn.",
                "Changeover",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void endTurn() {
        Player player = (board.currentPlayer == board.player1) ? board.player2 : board.player1;
        if(player.turnPlayable)
        {
            board.currentPlayer = player;
            board.currentPlayer.turnCount++;

            //board stays visible — only border changes
            board.setPlayerTheme(board.currentPlayer);

            board.playerButtons.removeAll();
            board.displayPanel.removeAll();
            board.turnOptions();
            board.changeDisplayPanel(board.currentPlayer.getLocationIndex().getBackgroundImg());

            //popup blocks until OK is pressed
            JOptionPane.showMessageDialog(
                SwingUtilities.getWindowAncestor(this),
                "Player " + board.currentPlayer.getPlayerID() + "'s turn.",
                "Change Over",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
        else
        {
            board.playerButtons.removeAll();
            board.displayPanel.removeAll();
            board.turnOptions();
            board.changeDisplayPanel(board.currentPlayer.getLocationIndex().getBackgroundImg());
    
            JOptionPane.showMessageDialog(
                SwingUtilities.getWindowAncestor(this),
                "Player " + player.getPlayerID() + " misses a turn! Go again Player " + board.currentPlayer.getPlayerID() + ".",
                "Go Again",
                JOptionPane.INFORMATION_MESSAGE
            );

            player.turnPlayable = true;
        }
    }

    private void showRulesPopup() {
        JOptionPane.showMessageDialog(
                SwingUtilities.getWindowAncestor(this),
                """
                RULES
                
                The game is set in a town that has recently seen a major rise in carbon emissions.
                Two players play as rival detectives, racing to uncover the true source.
                
                - Players take turns moving between locations and investigating clues.
                - Any clues you collect are saved in your Notebook.
                - You may peek at an opponent’s clues when allowed at your current location.
                - When you believe you’ve found the real carbon cause, you can end the game by selecting that location.
                - Choose carefully: a wrong accusation will cause you to miss turns.
                """,
                "Rules",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    @Override
    public Dimension getPreferredSize() {
        return new Dimension(1100, 700);
    }
}
