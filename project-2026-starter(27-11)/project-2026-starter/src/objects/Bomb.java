package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject implements Movement, Reactive{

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
    public boolean blocks(GameObject object) {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return true;
    }

    @Override
    public void reaction() {
        //later
    }
}
