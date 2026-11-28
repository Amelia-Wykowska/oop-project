package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.game.Room;

import java.util.ArrayList;
import java.util.List;

public abstract class GameObject implements ImageTile {

	private Point2D position;
    private Room currentRoom;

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


    //Metodos abstratos para movimento
    public abstract boolean isTangible();

    public abstract boolean isMovable();

    //Metodo auxiliar para ajudar no metodo move
    public Point2D getNextPos(Direction d) {
        return position.plus(d.asVector());
    }

    //funcao utilizada para encontrar os objetos na posição pos (usa-se para encontrar o objeto interagido a frente do player (baba))
    public List<GameObject> ObjsAt(Point2D pos){
        List<GameObject> neighborObjs = new ArrayList<>();
        for(GameObject obj : getCurrentRoom().getObjects()){
            if(obj.getPosition().equals(pos)){
                neighborObjs.add(obj);
            }
        }
        return neighborObjs;
    }

    //metodo auxiliar para o move
    public boolean isInPos(Point2D pos){
        return pos.equals(position);
    }

    public void move(Direction d){

        Point2D newPos = getNextPos(d); //posicao para onde mover
        GameObject objInFront = ObjsAt(newPos).getLast(); //objeto à frente

        //EM FALTA: Dois objetos WordObject contínuos (ambos sempre moveis intransponiveis) não se podem empurrados

        //se o objeto for imóvel
        if(!objInFront.isMovable()){
            //e intangível, nada acontece
            if(!objInFront.isTangible()){
                return;
            } else {
                //se for tangivel, o objeto a mexer-se fica por cima
                setPosition(newPos);
            }
            //se for MOVEL
        } else {
            //se não tangivel
            if(!objInFront.isTangible()){
                //mover objeto para a frente
                objInFront.move(d);
                if(!objInFront.isInPos(newPos))
                    //se o objeto se mexeu(foi contra um objeto imóvel), alterar posicao atual
                    setPosition(newPos);
            } else {
                //se for intangivel (Caso Flag)
                //se o objeto não for o player, agir como um objeto movél intangivel
                if(!(this.equals(this.getCurrentRoom().getPlayer()))){
                    objInFront.move(d);
                    if(!objInFront.isInPos(newPos)){
                        setPosition(newPos);
                    }
                } else { //caso objeto for player, agir como objeto imóvel tangivel
                    setPosition(newPos);
                }
            }
        }
    }
}