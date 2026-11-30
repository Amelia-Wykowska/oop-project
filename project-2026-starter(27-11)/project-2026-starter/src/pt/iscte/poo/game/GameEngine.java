package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;

import objects.GameObject;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {

    private static GameEngine INSTANCE = new GameEngine();
    private static final String ROOMS_DIRECTORY = "rooms";

    private Room currentRoom;
    private int roomNumber = 0;
    private int lastTickProcessed = 0;

    private GameEngine() {
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room0.txt"));
        updateGUI();
    }

	public static GameEngine getInstance() {
		return INSTANCE;
	}

    @Override
    public void update(Observed source) {

        if (ImageGUI.getInstance().wasKeyPressed()) {
            int k = ImageGUI.getInstance().keyPressed();

            if (k == KeyEvent.VK_LEFT || k == KeyEvent.VK_RIGHT || k == KeyEvent.VK_UP || k == KeyEvent.VK_DOWN) {
                Direction d = Direction.directionFor(k);
                currentRoom.defineObjAtributes();
                getPlayer().move(d);
                currentRoom.defineObjAtributes();
                currentRoom.objReactions();
                updateGUI();
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
            processTick();
        }
        ImageGUI.getInstance().update();
    }

    private void processTick() {
        lastTickProcessed++;
    }

    public void updateGUI() {
        if (currentRoom != null) {
            ImageGUI.getInstance().clearImages();
            ImageGUI.getInstance().addImages(currentRoom.getObjects());
        }
    }
    
    public Room getCurrentRoom() {
    	return currentRoom;
    }

    public GameObject getPlayer() {
        return currentRoom.getPlayer();
    }

    public int getRoomNumber(){
        return roomNumber;
    }

    //PARA QUANDO ACABAR OS NÍVEIS, USAR LOADLEVEL NO UPDATE()
    public boolean loadLevel(int i){
        currentRoom = Room.readRoom(new File(ROOMS_DIRECTORY + "/room" + i + ".txt"));
        return currentRoom != null;
    }

    public void win(){
        loadLevel(++roomNumber);
    }

    public void defeat(){
        loadLevel(roomNumber);
    }
}
