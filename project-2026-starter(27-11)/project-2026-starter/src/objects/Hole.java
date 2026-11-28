package objects;

import pt.iscte.poo.utils.Point2D;

public class Hole extends CommonObject {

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


    @Override
    public boolean winCondition() {
        return false;
    }

    @Override
    public boolean deathCondition() {
        return true;
    }

    @Override
    public boolean isTangible() {
        return true;
    }

    @Override
    public boolean isMovable() {
        return false;
    }
}
