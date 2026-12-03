package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

import java.util.ArrayList;
import java.util.List;

public class Hole extends GameObject implements Reactive {

    private boolean usable = true;

    public Hole(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "hole";
    }

    @Override
    public int getLayer() {
        return 10;
    }

    private boolean trigger() {
        return ObjsAt(getPosition()).size() > 2 && usable;
    }

    private void setUsable(boolean usable){
        this.usable = usable;
    }

    @Override
    public void reaction() {
        if(trigger()){
            List<GameObject> temp = new ArrayList<>(ObjsAt(getPosition()));
            for(GameObject obj : temp){
                if(obj.equals(getCurrentRoom().getPlayer())){
                    GameEngine.getInstance().defeat();
                } 
                if (obj instanceof Coverable cover){
                    this.setUsable(false);
                    cover.setCover(true);
                }
                if (obj instanceof Droppable) {
                 getCurrentRoom().removeObject(obj);
                }
            }
        }
    }
}
