package default_package;
1
import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Dungeon_Saga {
	public static void main(String[] args) {
		System.out.println("Starting up...");
		Dungeon_Saga game = new Dungeon_Saga();

		game.GUI();
		game.Content();

	}

	// Shared Values
	Font mainFont = new Font("DejaVu Serif", Font.CENTER_BASELINE, 16);
	Font titleFont = new Font("DejaVu Serif", Font.PLAIN, 90);
	Font normalFont = new Font("DejaVu Serif", Font.PLAIN, 30);

	JFrame window;
	JPanel buttonPanel, titlePanel, startPanel;
	JLabel imageLabel, titleName;
	JPanel textPanel;
	BackgroundPanel backgroundPanel;

	String commands[];
	String roomImagePath;

	static HashMap<JButton, JPopupMenu> buttonMenus = new HashMap<>();
	static HashMap<String, String[]> menuItems = new HashMap<>();

	static JTextArea outputField = new JTextArea(3, 20);
	static JTextField inputField = new JTextField();
	static String userInput;
	static Boolean actionPerformed = false;

/////////////////////////////////////////////		GUI START		////////////////////////////////////////////////////////////////////

	// Window Settings
	public void GUI() {
		System.out.println("GUI Running");
		window = new JFrame();
		window.setTitle("Dungeon Saga");
		window.setSize(700, 700);
		window.getContentPane().setBackground(Color.BLACK);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLocationRelativeTo(null);
		window.setVisible(true);

		TitleScreen();
	}

	// Title Screen Settings
	public void TitleScreen() {

		backgroundPanel = new BackgroundPanel();
		backgroundPanel.setBounds(0, 0, 800, 600);
		backgroundPanel.setLayout(null);

		titlePanel = new JPanel();
		titlePanel.setBounds(100, 100, 600, 150);
		titlePanel.setBackground(Color.black);
		titleName = new JLabel("Dungeon Saga");
		titleName.setForeground(Color.red);
		titleName.setFont(titleFont);

		startPanel = new JPanel();
		startPanel.setBounds(325, 400, 100, 50);
		startPanel.setBackground(Color.black);

		JButton startButton;
		startButton = new JButton("START");
		startButton.setBackground(Color.black);
		startButton.setForeground(Color.white);
		startButton.setFont(normalFont);

		startButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				window.remove(backgroundPanel);
				window.revalidate();
				MainScreen();
			}
		});

		titlePanel.add(titleName);
		startPanel.add(startButton);
		backgroundPanel.add(titlePanel);
		backgroundPanel.add(startPanel);
		window.add(backgroundPanel);

		window.setVisible(true);
	}

	class BackgroundPanel extends JPanel {
		private Image backgroundImage;

		public BackgroundPanel() {
			backgroundImage = new ImageIcon("Dungeon.jpg").getImage(); // Title_Card
		}

		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
		}
	}

	// Main Screen Settings
	public void MainScreen() {

		// Initial Launch Values
		commands = new String[] { "starter Commands" };
		roomImagePath = "Room.png";

		String[] buttonImagePaths = { "Commands.png", "Inventory.png", "Options.png", "Quit.png" };
		String textOutput = ("You've made it to the dungeon, before you is a stone laid, dank room that seemingly hasn't been touched in ages, with a table on which lies a key. Ahead of you is a Door, which you assume leads further into the dungeon.  (To interact with items, type in the bolded word for the item and press enter, then type the number associated with the actions.)");

		menuItems.put("Commands.png", commands);
		menuItems.put("Inventory.png", new String[] { "Button1", "Button2", "Button3", "Button4" });

		topButtonsWithDropdown(buttonImagePaths);
		roomImage(roomImagePath);
		textBox(textOutput);

		window.add(buttonPanel, BorderLayout.NORTH);
		window.add(imageLabel, BorderLayout.CENTER);
		window.add(textPanel, BorderLayout.SOUTH);

		window.revalidate();

	}

	private JPopupMenu createCustomMenu(String[] items) {
		JPopupMenu menu = new JPopupMenu();
		menu.setBackground(Color.BLACK);
		menu.setBorder(BorderFactory.createLineBorder(Color.WHITE));

		for (String item : items) {
			JMenuItem menuItem = new JMenuItem(item);
			menuItem.setFont(mainFont);
			menuItem.setForeground(Color.WHITE);
			menuItem.setBackground(Color.BLACK);
			menuItem.addActionListener(e -> {
				System.out.println("Selected: " + item);
			});

			menuItem.addMouseListener(new MouseAdapter() {
				public void mouseEntered(MouseEvent e) {
					menuItem.setBackground(Color.DARK_GRAY);
				}

				public void mouseExited(MouseEvent e) {
					menuItem.setBackground(Color.BLACK);
				}
			});

			menu.add(menuItem);
		}
		return menu;
	}

	public void topButtonsWithDropdown(String[] imagePaths) {
		buttonPanel = new JPanel();
		buttonPanel.setBackground(Color.BLACK);

		for (String path : imagePaths) {
			ImageIcon icon = new ImageIcon(path);
			int width = icon.getIconWidth();
			int height = icon.getIconHeight();

			JButton button = new JButton(icon);
			button.setPreferredSize(new Dimension(width, height));
			button.setBorderPainted(false);
			button.setContentAreaFilled(false);

			ImageIcon darkIcon = new ImageIcon(darkenImage(icon.getImage()));

			// Handle different button types
			if (path.equals("Commands.png") || path.equals("Inventory.png")) {
				JPopupMenu menu = createCustomMenu(menuItems.get(path));
				buttonMenus.put(button, menu);

				button.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						JPopupMenu menu = buttonMenus.get(button);
						if (menu.isVisible()) {
							menu.setVisible(false);
						} else {
							buttonMenus.values().forEach(m -> m.setVisible(false));
							menu.show(button, 0, button.getHeight());
						}
					}
				});
			} else if (path.equals("Quit.png")) {
				// Add quit functionality
				button.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						int choice = JOptionPane.showConfirmDialog(window, "Are you sure you want to quit?",
								"Quit Game", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

						if (choice == JOptionPane.YES_OPTION) {
							System.exit(0);
						}
					}
				});
			} else {
				// Regular action listener for other buttons
				button.addActionListener(e -> System.out.println("Button clicked: " + path));
			}

			// Mouse hover effect
			button.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseEntered(MouseEvent e) {
					button.setIcon(darkIcon);
				}

				@Override
				public void mouseExited(MouseEvent e) {
					button.setIcon(icon);
				}
			});

			buttonPanel.add(button);
		}

		// click listener to window to close menus when clicking outside
		window.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				Component clickedComponent = SwingUtilities.getDeepestComponentAt(window.getContentPane(), e.getX(),
						e.getY());
				if (!(clickedComponent instanceof JMenuItem)) {
					buttonMenus.values().forEach(menu -> menu.setVisible(false));
				}
			}
		});
	}

	private Image darkenImage(Image img) {
		BufferedImage bufferedImage = new BufferedImage(img.getWidth(null), img.getHeight(null),
				BufferedImage.TYPE_INT_ARGB);
		Graphics2D overlayBlack = bufferedImage.createGraphics();
		overlayBlack.drawImage(img, 0, 0, null);
		overlayBlack.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
		overlayBlack.setColor(Color.BLACK);
		overlayBlack.fillRect(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight());
		overlayBlack.dispose();

		return bufferedImage;
	}

	public void roomImage(String imagePath) {
		ImageIcon icon = new ImageIcon(imagePath);
		imageLabel = new JLabel(icon);
	}

	public void textBox(String textOutput) {
		textPanel = new JPanel();
		textPanel.setLayout(new BorderLayout());

		// Create the outputField for displaying text
		outputField.setFont(mainFont);
		outputField.setText(textOutput);
		outputField.setEditable(false);
		outputField.setLineWrap(true);
		outputField.setWrapStyleWord(true);
		outputField.setForeground(Color.WHITE);
		outputField.setBackground(Color.BLACK);
		outputField.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		textPanel.add(outputField, BorderLayout.CENTER);

		// Create the inputField where user types text
		inputField.setFont(mainFont);
		inputField.setForeground(Color.WHITE);
		inputField.setBackground(Color.BLACK);
		inputField.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
		textPanel.add(inputField, BorderLayout.SOUTH);

		inputField.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String input = inputField.getText();
				System.out.println("Text entered: " + input);
				inputField.setText("");

				userInput = input;
				
			/////////EXAMPLE USES//////////
				// Update Command Menu
				commands = new String[] { "1 - command", "2 - Command" };
				commandUpdate();
				// Update Image
				updateRoomImage("Room99.png");
			/////////EXAMPLE USES//////////

				actionPerformed = true;
			}
		});
	}

	// Update command menu
	private void commandUpdate() {
		JButton commandsButton = null;

		// Add current commands array
		menuItems.put("Commands.png", commands);

		// Find button
		for (Component comp : buttonPanel.getComponents()) {
			if (comp instanceof JButton) {
				JButton button = (JButton) comp;
				ImageIcon icon = (ImageIcon) button.getIcon();
				if (icon != null && icon.getDescription().equals("Commands.png")) {
					commandsButton = button; // Assign the matching button
					break; // Exit the loop once the button is found
				}
			}
		}

		// Update Button if found
		if (commandsButton != null) {
			// Create a new menu with the updated commands
			JPopupMenu newMenu = createCustomMenu(menuItems.get("Commands.png"));
			buttonMenus.put(commandsButton, newMenu); // Update the menu for the button
		} else {
			System.out.println("Commands button not found!");
		}
	}

	// Update image
	public void updateRoomImage(String newImagePath) {
		// Change the image path
		roomImagePath = newImagePath;

		// Create a new ImageIcon with the new image path
		ImageIcon newImage = new ImageIcon(roomImagePath);

		// Update the image displayed in the imageLabel
		imageLabel.setIcon(newImage);

		// Revalidate and repaint to update the GUI
		window.revalidate(); // This updates the layout of the window
		window.repaint(); // This repaints the window to reflect the changes
	}

	// Waits for and Outputs User Input
	public static String userInputDelay() {
		// Wait until the action is performed
		while (!actionPerformed) {
			try {
				Thread.sleep(100); // Wait for 100 milliseconds
			} catch (InterruptedException ex) {
				// Handle interruption
			}
		}

		actionPerformed = false;
		return userInput;
	}

/*////////////////////////////////////////////		GUI END		////////////////////////////////////////////////////////////////////

NOTICE: Around line 320, inputField.addActionListener, there are EXAMPLE USES of the 
methods that will execute when ENTER is hit in the input box.
These methods are meant to be used in room objects. 
Delete example if not desired.

//Take User Input ( Replaces user.next() )
	            userInputDelay();		           
//Display in Main Text Box ( Replaces System.out.print() )
	            outputField.setText();
//Change Room Image ( Execute as one of the first things your room does )
				updateRoomImage("Room99.png");    	            
//Update Command Menu
	            commands = new String[] {"1 - command", "2 - Command"};	           
	            commandUpdate();
	            
*/////////////////////////////////////////////		ROOMS START		////////////////////////////////////////////////////////////////////

	private void Content() {
		String currentRoom = "room1";
		while(!currentRoom.equals("roomEnd")) {
			switch(currentRoom) {
			case "room1":
				currentRoom = Room1();
				break;
			}
		}
		System.out.print("You enter one final room, within is a portal of swirling, inky black. What may it contain? "
				+ "You reach forward, feeling the thrill of the rest of your adeventure close to your fingertips.  "
				+ "This has been the Dungeon Saga first Dungeon, thank you from our Dev Team for playing, "
				+ "we hope to see you in further adventures!");

	}
	
	public static class interactable {
		private String description; // The word that will begin interacting with an item.
		private HashMap<String, String> actions;

		public interactable() {

		}

		public interactable(String desc) {
			this.description = desc;
			this.actions = new HashMap<String, String>();
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String desc) {
			this.description = desc;
		}

		public HashMap getActions() {
			return actions;
		}

		public void setActions(HashMap actions) {
			this.actions = actions;
		}

		public void addAction(String action, String result) {
			this.actions.put(action, result);
		}

	}

	public static class room {
		private String description;
		private String img;
		private ArrayList<interactable> interactions = new ArrayList<>();

		public room() {

		}

		public room(String description, String img, ArrayList interactions) {
			this.description = description;
			this.img = img;
			this.interactions = interactions;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getImg() {
			return img;
		}

		public void setImg(String img) {
			this.img = img;
		}

		public void addInteractable(interactable interactable) {
			interactions.add(interactable);
		}

		public void setInteractions(ArrayList interactables) {
			this.interactions = interactables;
		}

		public ArrayList<interactable> getInteractions() {
			return interactions;
		}
	}

	public static String Room1() {
		// Creation of room one.
		ArrayList<interactable> IList = new ArrayList<interactable>();

		// Make Key Interactable and add to interactable list
		String tempIdescription = "The key is a mixture of yellow and orange, giving the impression that it is made out of gold or bronze, though you cannot say for sure.";
		IList.add(new interactable(tempIdescription));
		IList.get(0).getActions().put("1", "pick up the key");
		IList.get(0).getActions().put("2", "back");

		// Make Door interactable and add to interactable list
		tempIdescription = "This door appears to be made of solid wood, despite its age the iron bars that hold the wood seem to have avoided rusting away. There is a keyhole above the knob.";
		IList.add(new interactable(tempIdescription));
		IList.get(1).getActions().put("1", "Try the Door handle.");
		IList.get(1).getActions().put("2", "KICK IN THE DOOR!");
		IList.get(1).getActions().put("3", "Back");

		// Making room description and image, then making room object
		String Rdescription = "Youâ€™ve made it to the dungeon, before you is a stone laid, dank room that seemingly hasnâ€™t been touched in ages, with a table on which lies a key. Ahead of you is a Door, which you assume leads further into the dungeon.  (To interact with items, type in the bolded word for the item and press enter, then type the number associated with the actions.)";
		String Rimg = "nope.png";

		room x = new room(Rdescription, Rimg, IList);
		// Running room one.
		char haskey = 'n';
		outputField.setText(x.getDescription());
		Scanner user = new Scanner(System.in);
		String input = " ";

		while (!input.equals("key") || !input.equals("door")) {

			input = user.next();

			switch (input) {
			case "key":
				System.out.println(x.getInteractions().get(0).getDescription());
				x.getInteractions().get(0).getActions().forEach((k, v) -> {
					System.out.println("- " + k + " " + v);
				});
				while (!x.getInteractions().get(0).getActions().containsKey(input)) {

					input = user.next();

					switch (input) {
					case "1":
						System.out.print("You obtained a key!");
						input = " ";
						haskey = 'y';
						break;
					case "2":
						System.out.print(x.getDescription());
						break;
					default:
						System.out.println("You can't do that here.");
					}
				}
				break;
			case "door":
				System.out.println(x.getInteractions().get(1).getDescription());
				x.getInteractions().get(1).getActions().forEach((k, v) -> {
					System.out.println("- " + k + " " + v);
				});
				if (haskey == 'y') {
					System.out.println("- 4 Put the key in the keyhole.");
				}
				while (!x.getInteractions().get(1).getActions().containsKey(input)) {

					input = user.next();

					switch (input) {
					case "1":
						System.out.println("You try the door handle, it jiggles but does not open.");
						input = " ";
						break;
					case "2":
						System.out.println("You slam your foot into the solid wood of the door. . . Ouch.");
						input = " ";
						break;
					case "3":
						System.out.print(x.getDescription());
						break;
					case "4":
						if (haskey == 'y') {
							System.out.println("You unlock the door and head into the next room.");
							return "room2";
						} else {
							System.out.println("You're a dirty little cheater, aren't you?");
							break;
						}
					default:
						System.out.println("You can't do that here.");
					}
				}
				break;
			default:
				System.out.println("You can't do that here.");
			}
		}

		// If this string is reached, the while loop terminated when it shouldn't have.
		return "You broke it.";
	}

/////////////////////////////////////////////		ROOMS END		////////////////////////////////////////////////////////////////////
}
