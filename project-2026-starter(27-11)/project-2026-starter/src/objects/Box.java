package objects;

import pt.iscte.poo.utils.Point2D;

public class Box extends CommonObject {

    public Box(Point2D position){
        super(position);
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
        return true;
    }

    @Override
    public boolean isMovable() {
        return false;
    }

    @Override
    public String getName() {
        return "box";
    }

    @Override
    public int getLayer() {
        return 20;
    }
}
