package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends CommonObject {
	
    public Rock(Point2D position){
    	super(position);
    }

    @Override
    public String getName() {
        return "rock";
    }

    @Override
    public int getLayer() {
        return 20;
    }

    @Override
    public boolean winCondition() {
        return false;
    }

    @Override
    public boolean deathCondition() {
        return false;
    }

    @Override
    public boolean isTangible() {
        return false;
    }

    @Override
    public boolean isMovable() {
        return true;
    }
}
