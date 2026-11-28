package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class WordObject extends GameObject {

    public WordObject(Point2D position) {
        super(position);
    }

    @Override
    public boolean isMovable() {
        return true;
    }

    @Override
    public boolean isTangible() {
        return false;
    }
}
