package pt.iscte.poo.game;

import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Main {

	public static void main(String[] args) {
		ImageGUI gui = ImageGUI.getInstance();
		gui.setStatusMessage("Good luck!");
		gui.registerObserver(GameEngine.getInstance());
		gui.go();
//		System.out.println(GameEngine.getInstance().getCurrentRoom().NeighborObjs(new Point2D(6, 5)));
	}
	
}
