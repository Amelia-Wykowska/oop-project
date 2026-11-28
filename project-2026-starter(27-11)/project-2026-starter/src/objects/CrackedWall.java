package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends CommonObject {

    public CrackedWall(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "cracked-wall";
    }

    @Override
    public int getLayer() {
        return 6;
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
