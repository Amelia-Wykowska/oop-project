package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends CommonObject {

    public Bomb(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "bomb";
    }

    @Override
    public int getLayer() {
        return 18;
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
