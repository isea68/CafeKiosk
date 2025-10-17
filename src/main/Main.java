package main;

import gui.MainGui;
import javax.swing.SwingUtilities;

public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> initGUI());
	}

	    private static void initGUI() {
	        new MainGui();
	    }

	}
