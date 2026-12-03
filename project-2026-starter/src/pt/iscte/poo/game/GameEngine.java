package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.util.List;
import java.util.ArrayList;

import objects.AffectedBySentences;
import objects.GameObject;
import objects.Reactive;
import objects.Tickable;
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
                objReact();
                getPlayer().move(d);
                returnDefaultValues();
                objReact();
                updateGUI();
            } else if (k == KeyEvent.VK_R){
                defeat();
                updateGUI();
            }
        }
        int t = ImageGUI.getInstance().getTicks();
        while (lastTickProcessed < t) {
	    	processTick();
        }
	    updateGUI();
        ImageGUI.getInstance().update();
    }

    private void processTick() {
        lastTickProcessed++;
    	for(GameObject obj : new ArrayList<>(currentRoom.getObjects())) {
    		if(obj instanceof Tickable tickable) {
    			tickable.onTick();
    		}
    	}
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

    public int getLastTickProcessed(){
        return lastTickProcessed;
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

    private void objReact(){
        List<GameObject> temp = new ArrayList<>(getCurrentRoom().getObjects());
        for(GameObject obj : temp){
            if(obj instanceof Reactive reactive){
                reactive.reaction();
            }
        }
    }

    private void returnDefaultValues(){
        for(GameObject obj : getCurrentRoom().getObjects()){
            if(obj instanceof AffectedBySentences affected){
                affected.setDefaultSettings();
            }
        }
    }
}
