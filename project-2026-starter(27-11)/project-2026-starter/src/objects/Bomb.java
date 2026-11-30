package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject {

    public Bomb(Point2D position) {
        super(position);
        restoreCommonProperties();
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
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(true);
        setWinCon(false);
        setDeathCon(false);
    }
}
