package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends CommonObject {

    public Wall(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "wall";
    }

    @Override
    public int getLayer() {
        return 25;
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
        return false;
    }
}