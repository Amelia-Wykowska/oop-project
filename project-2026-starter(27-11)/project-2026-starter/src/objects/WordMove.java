package objects;

import pt.iscte.poo.utils.Point2D;

public class WordMove extends AdjWords {

    public WordMove(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "word-move";
    }

    @Override
    public int getLayer() {
        return 18;
    }

    @Override
    public void setAtribute(String objStr) {
        for(GameObject object : getCurrentRoom().getObjects()){
            if(object.getName().equals(objStr) && object.isUsable()){
                object.setMovable(true);
            }
        }
    }

}
