package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends GameObject implements Movement {
	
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
    public boolean canBePushedBy(GameObject object) {
        return true;
    }

    @Override
    public boolean blocks(GameObject object) {
        return true;
    }
}
