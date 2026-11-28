package objects;

import pt.iscte.poo.utils.Point2D;

public class Dirt extends CommonObject {

    public Dirt(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "dirt";
    }

    @Override
    public int getLayer() {
        return 5;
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
}
