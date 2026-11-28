package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class CommonObject extends GameObject{

    public CommonObject(Point2D position) {
        super(position);
    }

    public abstract boolean winCondition();

    public abstract boolean deathCondition();

}
