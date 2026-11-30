package objects;

import pt.iscte.poo.utils.Point2D;

public class Dirt extends GameObject {

    public Dirt(Point2D position) {
        super(position);
        restoreCommonProperties();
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
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(false);
        setWinCon(false);
        setDeathCon(false);
    }
}
