package objects;

import pt.iscte.poo.utils.Point2D;

public class Rock extends GameObject {
	
    public Rock(Point2D position){
    	super(position);
        restoreCommonProperties();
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
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(true);
        setWinCon(false);
        setDeathCon(false);
    }
}
