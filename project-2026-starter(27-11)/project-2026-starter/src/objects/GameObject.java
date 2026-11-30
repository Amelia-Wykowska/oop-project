package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.Room;

import java.util.ArrayList;
import java.util.List;

public abstract class GameObject implements ImageTile {

	private Point2D position;
    private Room currentRoom;

	private boolean winCon;
    private boolean deathCon;
    private boolean tangible;
    private boolean movable;
    private boolean usable = true;

    public GameObject(Point2D position) {
		this.position = position;
	}

    public Point2D getPosition() {
        return position;
    }

    public void setPosition(Point2D position) {
    	this.position = position;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room r) {
        currentRoom = r;
    }

    public boolean getWinCon() {
        return winCon;
    }

    public void setWinCon(boolean winCon) {
        this.winCon = winCon;
    }

    public boolean getDeathCon() {
        return deathCon;
    }

    public void setDeathCon(boolean deathCon) {
        this.deathCon = deathCon;
    }

    public boolean getTangible(){
        return tangible;
    }

    public void setTangible(boolean tangible) {
        this.tangible = tangible;
    }

    public boolean getMovable(){
        return movable;
    }

    public void setMovable(boolean movable) {
        this.movable = movable;
    }

    public boolean isUsable() {
        return usable;
    }

    public void setUsable(boolean usable){
        this.usable = usable;
    }

    public abstract void restoreCommonProperties();

    //Construção de Objetos
    public static GameObject createObjects(String objectName, String[] strArray){
        Point2D point = new Point2D(Integer.parseInt(strArray[1]), Integer.parseInt(strArray[2]));
        switch (objectName){
            case "rock" -> {
                return new Rock(point);
            }
            case "box" -> {
                return new Box(point);
            }
            case "bomb" -> {
                return new Bomb(point);
            }
            case "flag" -> {
                return new Flag(point);
            }
            case "wordBox" -> {
                return new WordBox(point);
            }
            case "wordIs" -> {
                return new WordIs(point);
            }
            case "wordMove" -> {
                return new WordMove(point);
            }
            case "wordWin" -> {
                return new WordWin(point);
            }
            case "wordStop" -> {
                return new WordStop(point);
            }
            default -> throw new IllegalArgumentException();
        }
    }

    public static GameObject createChar(String objectName, String[] strArray){
        Point2D point = new Point2D(Integer.parseInt(strArray[1]), Integer.parseInt(strArray[2]));

        switch(objectName){
            case("baba") -> {
                return new Baba(point, strArray[3]);
            }
            default -> throw new IllegalArgumentException();
        }
    }

    public static GameObject createTerrain(String str, Point2D position){
        switch(str){
            case " " -> {
                return new Dirt(position);
            }
            case "X" -> {
                return new Wall(position);
            }
            case "x" -> {
                return new CrackedWall(position);
            }
            case "g" -> {
                return new Grass(position);
            }
            case "H" -> {
                return new Hole(position);
            }
            default -> throw new IllegalArgumentException();
        }
    }

    //Metodo auxiliar para ajudar no metodo move
    public Point2D getNextPos(Direction d) {
        return position.plus(d.asVector());
    }

    //funcao utilizada para encontrar os objetos na posição pos (usa-se para encontrar o objeto interagido a frente do player (baba))
    public List<GameObject> ObjsAt(Point2D pos){
        List<GameObject> neighborObjs = new ArrayList<>();
        for(GameObject obj : currentRoom.getObjects()){
            if(obj.getPosition().equals(pos)){
                neighborObjs.add(obj);
            }
        }
        return neighborObjs;
    }

    public void react(){
        List<GameObject> gameObjectList = ObjsAt(getPosition());
        if(this.winCon && gameObjectList.contains(currentRoom.getPlayer())){
            GameEngine.getInstance().win();
        }
        if(this.deathCon){
            List<GameObject> removed = new ArrayList<>();
            for(GameObject obj : gameObjectList){
                if(obj.equals(currentRoom.getPlayer())){
                    GameEngine.getInstance().defeat();
                    return;
                }
                if(obj.equals(this) || obj instanceof Dirt){
                    continue;
                } else {
                    removed.add(obj);
                }
            }
            currentRoom.getObjects().removeIf(obj -> removed.contains(obj));
        }
    }

    //metodo auxiliar para o move
    public boolean isInPos(Point2D pos){
        return pos.equals(position);
    }

    public boolean moveAux(Direction d, GameObject obj){
        move(d);
        return !isInPos(obj.getNextPos(d));
    }

    public void move(Direction d) {

        Point2D newPos = getNextPos(d); //posicao para onde mover
        GameObject objInFront = ObjsAt(newPos).getLast(); //objeto à frente

        if (!objInFront.getTangible()) {
            return;
        } else {
            if (objInFront.getMovable()) {
                if (objInFront.moveAux(d, this)){
                    setPosition(newPos);
                }
            } else {
                setPosition(newPos);
            }
        }
    }
}