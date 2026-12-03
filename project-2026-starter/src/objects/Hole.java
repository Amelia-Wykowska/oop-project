package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

import java.util.ArrayList;
import java.util.List;

public class Hole extends GameObject implements Reactive, UtilitySwitch {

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
    
	@Override
	public boolean isUsable() {
		return usable;
	}

	@Override
	public void toggleUtility() {
		usable = false;
	}

    @Override
    public void reaction() {
        if(trigger()){
            List<GameObject> temp = ObjsAt(getPosition());
            for(GameObject obj : temp){
                if(obj.equals(getCurrentRoom().getPlayer())){
                    GameEngine.getInstance().defeat();
                } 
                if (obj instanceof Cover cover){
                   toggleUtility();
                   if(cover instanceof UtilitySwitch utilityswitch)
                	   utilityswitch.toggleUtility();
                } else if(!(obj.equals(this)) && !(obj instanceof Dirt)) {
                    getCurrentRoom().removeObject(obj);
                }
            }
        }
    }

}
