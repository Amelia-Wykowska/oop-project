package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends GameObject implements Movement {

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
    public boolean blocks(GameObject object) {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return false;
    }
}