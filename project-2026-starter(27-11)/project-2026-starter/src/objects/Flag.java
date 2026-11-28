package objects;

import pt.iscte.poo.utils.Point2D;

public class Flag extends CommonObject {

    public Flag(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "flag";
    }

    @Override
    public int getLayer() {
        return 19;
    }

    @Override
    public boolean winCondition() {
        return true;
    }

    @Override
    public boolean deathCondition() {
        return false;
    }

    @Override
    public boolean isTangible() {
        return true;
    }

    @Override
    public boolean isMovable() {
        return true;
    }
}
