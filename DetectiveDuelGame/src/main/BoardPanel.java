package main;

import javax.swing.*;
import java.io.*;
import java.util.Currency;
import java.util.Optional;

import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.event.MouseEvent;
import javax.swing.event.MouseInputAdapter;

import java.awt.*;

public class BoardPanel extends JPanel {

	final int originalTileSize = 16, scale = 3; // tile size setup
	final int tileSize = originalTileSize * scale;
	final int maxScreenCol = 16, maxScreenRow = 12; // grid dimensions
	final int screenWidth = tileSize * maxScreenCol; // screen size calculation
	final int screenHeight = tileSize * maxScreenRow;

	// private final JTextField choiceField = new JTextField(2); // text input box 2
	// char wide

	private final CardLayout rightCards = new CardLayout();
	private final JPanel rightPanel = new JPanel(rightCards); // where its visible

	public ImagePanel displayPanel = new ImagePanel(); // "/assets/pixel-map.png",
	public String MapPath = "assets/pixel-map.jpeg";

	// private final JTextArea notebookArea = new JTextArea(20, 28);

	private final Runnable onEndTurn; // When the turn ends, run this piece of code basically

	// dialogue / notifications box
	private final JTextArea dialogueArea = new JTextArea(4, 30);

	public Container playerButtons;

	// player labels
	private JLabel player1Label;
	private JLabel player2Label;

	JLabel notebookPage1;
	JLabel notebookPage2;

	// player variables
	static Player player1 = new Player(1, "FirstPlayer", Location.values()[(int) (Math.random() * 6)]);
	static Player player2 = new Player(2, "SecondPlayer", Location.values()[(int) (Math.random() * 6)]);
	static Player currentPlayer = player1;
	static Location problemLocation = Location.values()[(int) (Math.random() * 6)];
	static ClueCard[][] clueGroups = new ClueCard[6][3];

	static int pageNo = 0;
	// TOKEN----------------------------------------------------------------------------------
	Location newLocation;
	Location tempLocation;
	// TOKEN IMAGE
	Image player1TokenImg = new ImageIcon("assets/red-detective.png").getImage();
	Image player2TokenImg = new ImageIcon("assets/blue-detective.png").getImage();
	// Player Tokens
	Token player1Token = new Token(player1.getLocationIndex(), player1TokenImg, player1);
	Token player2Token = new Token(player2.getLocationIndex(), player2TokenImg, player2);

	// JPanel Buttons for Navigate
	// JBUTTONS
	JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
	JPanel mapContainer = new JPanel(new BorderLayout());

	public BoardPanel(Runnable onEndTurn) {
		this.onEndTurn = onEndTurn;
		// initialization... move somewhere else?
		fileRead();

		setPreferredSize(new Dimension(screenWidth, screenHeight));
		setLayout(new BorderLayout(10, 10));

		// left side of the panel
		JPanel left = new JPanel();
		left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
		left.setPreferredSize(new Dimension(220, 0));
		left.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		left.setBackground(new Color(40, 40, 40));

		left.add(buildPlayersBox());
		left.add(Box.createRigidArea(new Dimension(0, 14)));

		JLabel optionsTitle = new JLabel("Options");
		optionsTitle.setForeground(Color.WHITE);
		optionsTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
		optionsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
		left.add(optionsTitle);
		left.add(Box.createRigidArea(new Dimension(0, 14)));

		playerButtons = new Container();
		playerButtons.setLayout(new BoxLayout(playerButtons, BoxLayout.Y_AXIS));
		left.add(playerButtons);
		turnOptions();

		add(left, BorderLayout.WEST);
		rightPanel.add(displayPanel);

		// dialogue box setup
		dialogueArea.setEditable(false);
		dialogueArea.setLineWrap(true);
		dialogueArea.setWrapStyleWord(true);
		dialogueArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
		dialogueArea.setBackground(new Color(245, 245, 245));
		dialogueArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
		dialogueArea.setText("Dialogue will appear here...");

		JPanel dialogueWrap = new JPanel(new BorderLayout());
		dialogueWrap.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));
		dialogueWrap.add(new JLabel("  Dialogue / Notifications"), BorderLayout.NORTH);
		dialogueWrap.add(new JScrollPane(dialogueArea), BorderLayout.CENTER);

		// put rightPanel + dialogueWrap into one container (stacked)
		JPanel rightStack = new JPanel();
		rightStack.setLayout(new BorderLayout(8, 8));
		rightStack.add(rightPanel, BorderLayout.CENTER);
		rightStack.add(dialogueWrap, BorderLayout.SOUTH);

		add(rightStack, BorderLayout.CENTER);

		// default theme
		setPlayerTheme(currentPlayer);
	}

	public void turnOptions() {
		changeDisplayPanel(currentPlayer.getLocationIndex().getBackgroundImg());
		playerButtons.removeAll();
		displayPanel.removeAll();

		Button btnNavigate = new Button("1) Navigation");
		Button btnInvestigate = new Button("2) Investigation");
		Button btnPeek = new Button("3) Peek at card");
		Button btnDecision = new Button("4) Make decision");
		Button btnMap = new Button("View Map");
		Button btnNotebook = new Button("Notebook");
		JButton btnEndTurn = new JButton("End Turn");

		// style of the end turn button
		btnEndTurn.setFont(new Font("SansSerif", Font.BOLD, 14));
		btnEndTurn.setFocusPainted(false);
		btnEndTurn.setAlignmentX(Component.LEFT_ALIGNMENT);

		btnNavigate.addActionListener(e -> navigate());
		btnInvestigate.addActionListener(e -> canInvestigate());
		btnPeek.addActionListener(e -> canPeek());
		btnDecision.addActionListener(e -> checkDecision());
		btnMap.addActionListener(e -> showMap());
		btnNotebook.addActionListener(e -> showNotebook("MENU"));
		btnEndTurn.addActionListener(e -> {
			if (onEndTurn != null)
				onEndTurn.run();
		});

		playerButtons.add(btnNavigate);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		playerButtons.add(btnInvestigate);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		playerButtons.add(btnPeek);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		playerButtons.add(btnDecision);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 100)));
		playerButtons.add(btnMap);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		playerButtons.add(btnNotebook);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
	}

	// add text to dialogue box
	private void log(String message) {
		dialogueArea.append("\n" + message);
		dialogueArea.setCaretPosition(dialogueArea.getDocument().getLength()); // auto-scroll
	}

	public void changeDisplayPanel(String path) {
		displayPanel.setBackgroundImage(path);
		displayPanel.repaint();
		repaint();
	}

	private JPanel buildPlayersBox() {
		JPanel box = new JPanel();
		box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
		box.setAlignmentX(Component.LEFT_ALIGNMENT);
		box.setBackground(new Color(55, 55, 60));
		box.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(90, 90, 95), 1, true),
				BorderFactory.createEmptyBorder(10, 10, 10, 10)));
		box.setMaximumSize(new Dimension(240, 120));

		JLabel title = new JLabel("Players");
		title.setForeground(Color.WHITE);
		title.setFont(new Font("SansSerif", Font.BOLD, 16));

		player1Label = new JLabel("Player 1 (Red)");
		player2Label = new JLabel("Player 2 (Blue)");

		player1Label.setForeground(Color.WHITE);
		player2Label.setForeground(Color.WHITE);

		player1Label.setOpaque(true);
		player2Label.setOpaque(true);

		player1Label.setBackground(new Color(55, 55, 60));
		player2Label.setBackground(new Color(55, 55, 60));

		box.add(title);
		box.add(Box.createRigidArea(new Dimension(0, 8)));
		box.add(player1Label);
		box.add(Box.createRigidArea(new Dimension(0, 6)));
		box.add(player2Label);

		return box;
	}

	public void setPlayerTheme(Player player) {
		if (player == player1) {
			setBorder(new LineBorder(Color.RED, 14, true));
		} else {
			setBorder(new LineBorder(Color.BLUE, 14, true));
		}

		if (player1Label != null && player2Label != null) {
			if (player == player1) {
				player1Label.setBackground(new Color(120, 30, 30));
				player2Label.setBackground(new Color(55, 55, 60));
				dialogueArea.setText("");
				log("🔴 Player 1's turn.");
			} else {
				player2Label.setBackground(new Color(30, 60, 130));
				player1Label.setBackground(new Color(55, 55, 60));
				dialogueArea.setText("");
				log("🔵 Player 2's turn.");
			}
		}

		repaint();
	}

	private void navigate() {
		// styling buttons
		Color beige = new Color(254, 247, 218);
		Color brown = new Color(217, 153, 117);
		Border border = BorderFactory.createLineBorder(brown, 5);
		JButton select = new JButton("SELECT");
		JButton right = new JButton();
		JButton left = new JButton();
		select.setBackground(brown);
		right.setBackground(brown);
		left.setBackground(brown);
		buttonPanel.add(left);
		buttonPanel.add(right);
		buttonPanel.add(select);
		buttonPanel.setBackground(beige);
		buttonPanel.setBorder(border);

		playerButtons.removeAll();
		Button btnReturn = new Button("Return to turn menu");
		playerButtons.add(btnReturn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
		btnReturn.addActionListener(e -> {
			buttonPanel.removeAll();
			mapContainer.remove(buttonPanel);
			rightPanel.remove(mapContainer);
			rightPanel.add(displayPanel, "DISPLAY");
			rightCards.show(rightPanel, "DISPLAY");
			rightCards.show(rightPanel, "MAIN");
			turnOptions();
			rightPanel.revalidate();
			rightPanel.repaint();
		});
		changeDisplayPanel(MapPath);
		mapContainer.add(displayPanel, BorderLayout.CENTER);

		// RIGHT PANEL
		rightPanel.add(mapContainer, "MAP");
		rightCards.show(rightPanel, "MAP");
		// TOKENS
		displayPanel.setLayout(null);
		displayPanel.add(player1Token);
		player1Token.changeLocation(player1.getLocationIndex(), player1);
		displayPanel.add(player2Token);
		player2Token.changeLocation(player2.getLocationIndex(), player2);

		buttonPanel.add(select);
		buttonPanel.add(left);
		buttonPanel.add(right);

		leftLocation(currentPlayer.getLocationIndex(), left);
		rightLocation(currentPlayer.getLocationIndex(), right);
		// button events
		left.addActionListener(e -> {
			tempLocation = currentPlayer.getLocationIndex();
			newLocation = leftLocation(currentPlayer.getLocationIndex(), left);
			getPlayerToken(currentPlayer).changeLocation(newLocation, currentPlayer);
			getPlayerToken(currentPlayer).repaint();
			if (newLocation != tempLocation) {
				select.setEnabled(true);
			}
			left.setEnabled(false);
			right.setEnabled(true);
		});

		right.addActionListener(e -> {
			tempLocation = currentPlayer.getLocationIndex();
			newLocation = rightLocation(currentPlayer.getLocationIndex(), right);
			getPlayerToken(currentPlayer).changeLocation(newLocation, currentPlayer);
			getPlayerToken(currentPlayer).repaint();
			if (newLocation != tempLocation) {
				select.setEnabled(true);
			}
			left.setEnabled(true);
			right.setEnabled(false);

		});
		// originally not allowed to use it
		select.setEnabled(false);
		right.setEnabled(true);
		left.setEnabled(true);

		select.addActionListener(e -> {
			currentPlayer.setLocationIndex(newLocation);
			log("Changed location to " + currentPlayer.getLocationIndex().getLocationName());
			buttonPanel.removeAll();
			mapContainer.remove(buttonPanel);
			mapContainer.revalidate();
			mapContainer.repaint();
			playerButtons.removeAll();
			Button btnEndTurn = new Button("End Turn");
			btnEndTurn.addActionListener(event -> {
				if (onEndTurn != null)
					onEndTurn.run();
			});
			playerButtons.add(btnEndTurn);
			playerButtons.add(Box.createVerticalGlue());
			playerButtons.repaint();
			playerButtons.revalidate();
		});
		mapContainer.add(buttonPanel, BorderLayout.SOUTH);

		mapContainer.revalidate();
		mapContainer.repaint();

	}

	public Token getPlayerToken(Player player) {
		if (player == player1Token.player) {
			return player1Token;
		}
		return player2Token;
	}

// NAVIGATING LEFT AND RIGHT
	public Location leftLocation(Location location, JButton direction) {
		int id = location.getLocationID();
		// if location between 2 & 4 inclusive, when player presses left-> loc decrease
		if (id >= 2 && id <= 4) {
			id = id - 1;
		} else {
			// if loc=1,5,6 the location increases when go left
			id = id + 1;
			// if player at loc6 and want to go left go back to loc1
			if (id > 6) {
				id = 1;
			}
		}
		Location loc = Location.values()[id - 1];

		direction.setText(loc.getLocationName());
		direction.revalidate();
		direction.repaint();
		// new loc
		return loc;
	}

	public Location rightLocation(Location location, JButton direction) {
		int id = location.getLocationID();
		// if location between 2 & 4 inclusive, when player presses right-> loc increase
		if (id >= 2 && id <= 4) {
			id = id + 1;
		} else {
			// if loc=1,5,6 the location decreases when go left
			id = id - 1;
			// if player at loc1 and want to go right-> go back to loc6
			if (id < 1) {
				id = 6;
			}
		}
		Location loc = Location.values()[id - 1];

		direction.setText(loc.getLocationName());
		direction.revalidate();
		direction.repaint();
		// new loc
		return loc;
	}

	private void showMap() {
		playerButtons.removeAll();
		Button btnReturn = new Button("1) Return to turn menu");
		btnReturn.addActionListener(e -> turnOptions());
		playerButtons.add(btnReturn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
		changeDisplayPanel(MapPath);
		displayPanel.add(player1Token);
		displayPanel.add(player2Token);
		log("Opened map.");

	}

	private void canInvestigate() {
		for (int i = 0; i < ClueTypes.values().length; i++) {
			if (clueGroups[currentPlayer.getLocationIndex().getLocationID() - 1][i] != null) {
				investigate();
				return;
			}
		}
		log("Someones already investigated this location... better check somewhere else.");
	}

	private void investigate() {
		playerButtons.removeAll();
		Button btnReturn = new Button("Return to turn menu");
		btnReturn.addActionListener(e -> turnOptions());
		playerButtons.add(btnReturn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
		GridBagConstraints cardButtonConst = new GridBagConstraints();
		displayPanel.setLayout(new GridBagLayout());

		for (int i = 0; i < ClueTypes.values().length; i++) {
			int clueType = i;
			ImageIcon buttonIcon = new ImageIcon(ClueTypes.values()[clueType].getCardImage());
			Image buttonImg = buttonIcon.getImage().getScaledInstance(150, 240, Image.SCALE_SMOOTH);
			JButton button = new JButton(new ImageIcon(buttonImg));

			button.setPreferredSize(new Dimension(150, 240));
			button.setContentAreaFilled(false);
			cardButtonConst.insets = new Insets(0, 40, 0, 40);
			cardButtonConst.gridy = 0;
			cardButtonConst.gridx = clueType;
			cardButtonConst.fill = GridBagConstraints.NONE;
			displayPanel.add(button, cardButtonConst);
			button.setEnabled(false);
			if (clueGroups[currentPlayer.getLocationIndex().getLocationID() - 1][i] != null) {
				button.setEnabled(true);
			}
			button.addActionListener(e -> selectClue(clueType));
		}
		displayPanel.revalidate();
		displayPanel.repaint();
	}

	public void selectClue(int clueType) {
		playerButtons.removeAll();
		Button btnNotebook = new Button("1) Continue to notebook");
		btnNotebook.addActionListener(e -> showNotebook("INVESTIGATE"));
		playerButtons.add(btnNotebook);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		Button btnEndTurn = new Button("2) End Turn");
		btnEndTurn.addActionListener(e -> {
			if (onEndTurn != null)
				onEndTurn.run();
		});
		playerButtons.add(btnEndTurn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
		log(clueGroups[currentPlayer.getLocationIndex().getLocationID() - 1][clueType].getText());
		currentPlayer.getNotebook().addNote(clueGroups[currentPlayer.getLocationIndex().getLocationID() - 1][clueType]);
		clueGroups[currentPlayer.getLocationIndex().getLocationID() - 1][clueType] = null;

		Component[] components = displayPanel.getComponents();
		for (int i = 0; i < 3; i++) {
			if (i == clueType) {
				displayPanel.remove(components[i]);
				GridBagConstraints cardButtonConst = new GridBagConstraints();
				cardButtonConst.gridy = 0;
				cardButtonConst.gridx = clueType;
				cardButtonConst.fill = GridBagConstraints.NONE;
				cardButtonConst.insets = new Insets(0, 40, 0, 40);
				String imagePath = ClueTypes.values()[clueType].getCardImage();
				ImageIcon buttonIcon = new ImageIcon(imagePath.substring(0, imagePath.length() - 4) + "_reveal.png");
				Image buttonImg = buttonIcon.getImage().getScaledInstance(150, 240, Image.SCALE_SMOOTH);
				JButton displayButton = new JButton(new ImageIcon(buttonImg));
				displayButton.setPreferredSize(new Dimension(150, 240));
				displayPanel.add(displayButton, cardButtonConst);
			} else {
				components[i].setEnabled(false);
			}
		}
		displayPanel.revalidate();
		displayPanel.repaint();
	}

	private void canPeek() {
		if (!(player2.getLocationIndex() == player1.getLocationIndex())) {
			peekCard();
		} else {
			log("Players are at the same location, you are unable to peek!");
		}
	}

	private void peekCard() {
		Player playerPeekedAt = (currentPlayer == player1) ? player2 : player1;
		playerButtons.removeAll();
		Button btnPeek = new Button("1) Confirm peek");
		btnPeek.addActionListener(e -> confirmPeek(currentPlayer, playerPeekedAt));
		playerButtons.add(btnPeek);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
		Button btnReturn = new Button("2) Return to turn menu");
		btnReturn.addActionListener(e -> turnOptions());
		playerButtons.add(btnReturn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();
		changeDisplayPanel(playerPeekedAt.getLocationIndex().getBackgroundImg());
		ImageIcon playerToken = new ImageIcon(
				getPlayerToken(playerPeekedAt).image.getScaledInstance(210, 240, Image.SCALE_SMOOTH));
		JLabel displayPlayerToken = new JLabel(playerToken);
		displayPanel.setLayout(new BorderLayout());
		displayPanel.add(displayPlayerToken, BorderLayout.CENTER);
		displayPanel.repaint();
		displayPanel.revalidate();
		log("Do you want to peek at " + playerPeekedAt.getPlayerName() + " at "
				+ playerPeekedAt.getLocationIndex().getLocationName() + "?");
	}

	private Peek peekSystem = new Peek(true);

	private void confirmPeek(Player currentPlayer, Player playerPeekedAt) {
		Optional<ClueCard> result = peekSystem.peekAndRecord(currentPlayer, playerPeekedAt);

		if (result.isPresent()) {
			ClueCard clue = result.get();

			log(currentPlayer.getPlayerName() + " peeked " + playerPeekedAt.getPlayerName() + "'s notes at the "
					+ clue.getCardLocation().getLocationName() + " and discovered the clue type: "
					+ clue.getClueType().getClueName() + ".\n");
		} else {
			log("Peek failed, there are no new clues available for this player!");
		}

		playerButtons.removeAll();

		Button btnNotebook = new Button("1) Continue to notebook");
		btnNotebook.addActionListener(e -> showNotebook("INVESTIGATE"));
		playerButtons.add(btnNotebook);
		playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));

		Button btnEndTurn = new Button("2) End Turn");
		btnEndTurn.addActionListener(e -> {
			if (onEndTurn != null)
				onEndTurn.run();
		});

		playerButtons.add(btnEndTurn);
		playerButtons.add(Box.createVerticalGlue());

		playerButtons.repaint();
		playerButtons.revalidate();
	}

	static Boolean emptyNotes(Player target) {
		for (int i = 0; i < 3; i++) {
			if (target.getNotebook().returnNote(target.getLocationIndex(), ClueTypes.values()[i]) != null) {
				return false;
			}
		}
		return true;
	}

	public void checkDecision() {
		if (currentPlayer.turnCount < 5)
		{
			log("You cannot make a decision until 5 turns have passed!");
		} else {
			decision();
		}
	}

	public void decision() {
		playerButtons.removeAll();
		changeDisplayPanel("assets/all-locations.png");

		for (int i = 0; i < Location.values().length; i++) {
			int locationIndex = i;
			Button button = new Button((i + 1) + ") " + Location.values()[locationIndex].getLocationName());
			button.addActionListener(e -> handleDecisionChoice(locationIndex));
			playerButtons.add(button);

			if (i < Location.values().length - 1) {
				playerButtons.add(Box.createRigidArea(new Dimension(0, 12)));
			}
		}

		playerButtons.add(Box.createRigidArea(new Dimension(0, 50)));

		Button btnReturn = new Button("Return");
		btnReturn.addActionListener(e -> turnOptions());
		playerButtons.add(btnReturn);
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();

		log("Select the Problem Location.");
	}

	private void handleDecisionChoice(int selectedLocationIndex) {
		Location selectedLocation = Location.values()[selectedLocationIndex];
		if (selectedLocation == problemLocation) {
			log("Correct! " + selectedLocation.getLocationName() + " is the source of emissions!");
			JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this),
					"Correct! " + selectedLocation.getLocationName() + " is the source of carbon emissions!",
					"Decision Correct", JOptionPane.INFORMATION_MESSAGE);
			playerButtons.removeAll();
			winOrLose(selectedLocation);
		} else {
			log("Incorrect, miss your next turn!");
			JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Incorrect, miss your next turn!",
					"Decision Incorrect", JOptionPane.INFORMATION_MESSAGE);
			playerButtons.removeAll();
			winOrLose(selectedLocation);
		}
	}

	public void winOrLose(Location location) {
		displayPanel.removeAll();

		// current player
		String playerText = (currentPlayer == player1) ? "Player 1" : "Player 2";
		// STYLE
		Font titleFont = new Font("SansSerif", Font.BOLD, 60);
		Font playerFont = new Font("SansSerif", Font.PLAIN, 24);
		Color beige = new Color(254, 247, 218);
		Color brown = new Color(217, 153, 117);

		// LABEL
		JLabel playerLabel = new JLabel(playerText);
		playerLabel.setForeground(beige);
		playerLabel.setFont(playerFont);
		playerLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);

		// TITLE
		JLabel titleName = new JLabel("You have won!");
		titleName.setVerticalAlignment(SwingConstants.CENTER);
		titleName.setForeground(beige);
		titleName.setFont(titleFont);
		titleName.setAlignmentX(JLabel.CENTER_ALIGNMENT);

		// BUTTON
		JButton continueButton = new JButton("CONTINUE");
		continueButton.setBackground(beige);
		continueButton.setForeground(brown);

		// Now set layout
		displayPanel.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.insets = new Insets(20, 20, 20, 20);
		
		// JPANEL
		JPanel title = new JPanel();
		title.setLayout(new BoxLayout(title, BoxLayout.Y_AXIS));
		title.setOpaque(false);
		title.setBackground(new Color(0xBF, 0xD8, 0xA4)); // sets colour of the panel or font?
		title.add(playerLabel);
		title.add(javax.swing.Box.createVerticalStrut(10));
		title.add(titleName);

		JPanel ButtonPanel = new JPanel();
		ButtonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
		ButtonPanel.setBackground(new Color(0xBF, 0xD8, 0xA4));
		ButtonPanel.setOpaque(false);
		ButtonPanel.add(continueButton);
		ButtonPanel.setBackground(new Color(0xBF, 0xD8, 0xA4));
		ButtonPanel.setOpaque(false);

		JPanel overlay = new JPanel();
		overlay.setOpaque(false);
		overlay.setLayout(new javax.swing.BoxLayout(overlay, javax.swing.BoxLayout.Y_AXIS));
		
		overlay.add(title);
		overlay.add(javax.swing.Box.createVerticalStrut(40));
		overlay.add(ButtonPanel);

		if (location == problemLocation) {
			displayPanel.add(overlay, gbc);

			displayPanel.revalidate();
			displayPanel.repaint();
			Window window = SwingUtilities.getWindowAncestor(BoardPanel.this);
			continueButton.addActionListener(e -> {
				displayPanel.removeAll();
				new CaseStudyTest(location);
				window.dispose();
			});
		} else {
			titleName.setText("You lose a turn!");
			displayPanel.add(overlay, gbc);
			displayPanel.revalidate();
			displayPanel.repaint();
			continueButton.addActionListener(e -> {
				displayPanel.removeAll();
				if (onEndTurn != null)
					onEndTurn.run();
			});
			currentPlayer.setTurnPlayable(false);
		}
	}

	private void showNotebook(String access) {
		playerButtons.removeAll();
		displayPanel.removeAll();
		pageNo = 0;
		if (access == "MENU") {
			Button btnReturn = new Button("Return to turn menu");
			btnReturn.addActionListener(e -> turnOptions());
			playerButtons.add(btnReturn);
		} else {
			Button btnEndTurn = new Button("End Turn");
			btnEndTurn.addActionListener(e -> {
				if (onEndTurn != null)
					onEndTurn.run();
			});
			playerButtons.add(btnEndTurn);
		}
		playerButtons.add(Box.createVerticalGlue());
		playerButtons.repaint();
		playerButtons.revalidate();

		changeDisplayPanel("assets/Notebook.jpg");
		log("Opened notebook.");

		GridBagConstraints notebookConst = new GridBagConstraints();
		displayPanel.setLayout(new GridBagLayout());

		JLabel notebookTitle = new JLabel("<html> " + "<br>" + "Detective Notebook" + "<br>" + "<html>");
		notebookTitle.setFont(new Font("Bradley Hand", Font.BOLD, 30));
		notebookTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
		notebookConst.gridx = 0;
		notebookConst.gridwidth = 2;
		notebookConst.gridy = 0;
		notebookConst.insets = new Insets(0, 20, 0, 20);
		notebookConst.fill = GridBagConstraints.BOTH;
		notebookConst.weightx = 1;
		notebookConst.weighty = 0;
		displayPanel.add(notebookTitle, notebookConst);

		notebookPage1 = new JLabel("");
		notebookConst.gridwidth = 1;
		notebookConst.gridy = 1;
		notebookConst.weighty = 0.8;
		displayPanel.add(notebookPage1, notebookConst);

		notebookPage2 = new JLabel("");
		notebookConst.gridx = 1;
		displayPanel.add(notebookPage2, notebookConst);
		fillPages();

		Button backward = new Button("<");
		backward.setFont(new Font("Arial", Font.BOLD, 25));
		backward.setMargin(new Insets(10, 10, 10, 10));
		backward.setBackground(Color.decode("#BEBDB8"));
		backward.setVisible(false);
		notebookConst.gridy = 2;
		notebookConst.gridx = 0;
		notebookConst.fill = GridBagConstraints.NONE;
		displayPanel.add(backward, notebookConst);
		notebookConst.gridy = 3;
		displayPanel.add(Box.createRigidArea(new Dimension(400, 20)), notebookConst);

		Button forward = new Button(">");
		forward.setFont(new Font("Arial", Font.BOLD, 25));
		forward.setMargin(new Insets(10, 10, 10, 10));
		forward.setBackground(Color.decode("#BEBDB8"));
		forward.setVisible(false);
		if (currentPlayer.getNotebook().displayNotebook()[pageNo - 1] != null) {
			backward.addActionListener(e -> pageBackward(forward, backward));
			forward.addMouseListener(new RolloverListener("assets/Notebook_right_turn.jpg", displayPanel));
		}
		if (currentPlayer.getNotebook().displayNotebook()[pageNo + 1] != null) {
			forward.setVisible(true);
			forward.addActionListener(e -> pageForward(forward, backward));
			backward.addMouseListener(new RolloverListener("assets/Notebook_left_turn.jpg", displayPanel));
		}
		notebookConst.gridy = 2;
		notebookConst.gridx = 1;
		displayPanel.add(forward, notebookConst);
		notebookConst.gridy = 3;
		displayPanel.add(Box.createRigidArea(new Dimension(400, 20)), notebookConst);

		displayPanel.repaint();
		displayPanel.revalidate();
	}

	public void fillPages() {
		notebookPage1.setText("");
		notebookPage2.setText("");
		for (int i = 0; i < 2; i++) {
			JLabel page = ((pageNo % 2 == 0) ? notebookPage1 : notebookPage2);
			if (currentPlayer.getNotebook().displayNotebook()[pageNo] != null) {
				page.setText("<html> " + currentPlayer.getNotebook().displayNotebook()[pageNo] + "<br>" + "<html>");
				page.setFont(new Font("Bradley Hand", Font.BOLD, 15));
				if (i == 0)
					pageNo++;
			}
		}
	}

	public void pageForward(JButton forward, JButton backward) {
		pageNo++;
		backward.setVisible(true);
		if (currentPlayer.getNotebook().displayNotebook().length > pageNo + 2) {
			if (currentPlayer.getNotebook().displayNotebook()[pageNo + 2] == null) {
				forward.setVisible(false);
			}
		} else {
			forward.setVisible(false);
		}
		fillPages();
	}

	public void pageBackward(JButton forward, JButton backward) {
		pageNo = pageNo - 3;
		forward.setVisible(true);
		if (pageNo - 1 > 0) {
			if (currentPlayer.getNotebook().displayNotebook()[pageNo - 2] == null) {
				backward.setVisible(false);
			}
		} else {
			backward.setVisible(false);
		}
		fillPages();
	}

	static private void fileRead() {
		try {
			FileReader fileReader = new FileReader("assets/ClueScript.txt");
			int i;
			while ((i = fileReader.read()) != -1) // reads file until termination char
			{
				for (int a = 0; a < 6; a++) {
					int clueBits[] = new int[3];
					if (a == problemLocation.getLocationID() - 1) {
						for (int b = 0; b < clueBits.length; b++) {
							clueBits[b] = 1;
						}
					} 
					else if (a == player1.getLocationIndex().getLocationID() -1) {
						clueBits[0] = 1;
						clueBits[1] = 1;
						clueBits[2] = 0;
					}
					else if (a == player2.getLocationIndex().getLocationID() -1) {
						clueBits[0] = 0;
						clueBits[1] = 0;
						clueBits[2] = 0;
					}else {
						int total;
						do {
							total = 0;
							for (int b = 0; b < clueBits.length; b++) {
								clueBits[b] = (int) Math.round(Math.random());
								total += clueBits[b];
							}
						} while (total == 3);
					}
					for (int b = 0; b < clueBits.length; b++) {
						if (Character.getNumericValue(i) == a) {
							fileReader.read();
							if (Character.getNumericValue(i = fileReader.read()) == b) {
								fileReader.read();
								for (int c = 0; c < 2; c++) {
									i = fileReader.read();
									if (c == clueBits[b]) {
										StringBuffer clueText = new StringBuffer();
										char ch;
										while ((ch = (char) fileReader.read()) != 10) {
											clueText.append(ch);
										}
										clueGroups[a][b] = new ClueCard(Location.values()[a], ClueTypes.values()[b],
												((clueBits[b] == 0) ? false : true), clueText.toString());
										i = fileReader.read();
									} else {
										while ((char) fileReader.read() != 10) {
										}
										; // skips clues not used in the game
										i = fileReader.read();
										if (c == 0) {
											for (int d = 0; d < 4; d++) // if next clue will be used, reads its
																		// signifying digits to get cluetext
											{
												i = fileReader.read();
											}
										}
									}
								}
							}
						}
					}
					i = fileReader.read();
				}
				fileReader.close();
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	// TOKEN CLASS
	public class Token extends JComponent {

		int x;
		int y;
		Location location;
		Image image;
		Player player;

		public Token(Location loc, Image img, Player player) {
			this.player = player;
			changeLocation(loc, player);
			this.image = img;

		}

		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.drawImage(image, 0, 0, 70, 70, null);
		}

		public void changeLocation(Location loc, Player p) {
			this.location = loc;
			switch (loc) {
			case POWERPLANT:
				x = 35;
				y = 260; // power plant
				break;
			case RECYCLING_FACILITY:
				x = 260;
				y = 410;// recycling
				break;
			case FACTORY:
				x = 445;
				y = 405;// factory
				break;
			case RIVER:
				x = 725;
				y = 200;// river
				break;
			case FOREST:
				x = 525;
				y = 165;// forest
				break;
			case RESIDENTIAL_AREA:
				x = 230;
				y = 160;// residential area
				break;
			default:
				x = 0;
				y = 0;
				break;
			}
			if (player.getPlayerID() == 2) {
				x = x + 50;
			}
			setBounds(x, y, 70, 70);
			repaint();
		}
	}// END OF TOKEN CLASS

	class RolloverListener extends MouseInputAdapter {
		String path;
		ImagePanel panel;

		public RolloverListener(String path, ImagePanel panel) {
			this.path = path;
			this.panel = panel;
		};

		public void mouseEntered(MouseEvent e) {
			panel.setBackgroundImage(path);
			panel.repaint();
		}

		public void mouseExited(MouseEvent e) {
			panel.setBackgroundImage("assets/Notebook.jpg");
			panel.repaint();
		}
	}

}
