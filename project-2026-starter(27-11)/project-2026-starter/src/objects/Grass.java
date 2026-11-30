package objects;

import pt.iscte.poo.utils.Point2D;

public class Grass extends GameObject {

    public Grass(Point2D position) {
        super(position);
        restoreCommonProperties();
    }

    @Override
    public String getName() {
        return "grass";
    }

    @Override
    public int getLayer() {
        return 6;
    }

    @Override
    public void restoreCommonProperties() {
        setMovable(false);
        setTangible(true);
        setDeathCon(false);
        setWinCon(false);
    }
}