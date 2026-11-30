package objects;

import pt.iscte.poo.utils.Point2D;

public class CrackedWall extends GameObject {

    public CrackedWall(Point2D position) {
        super(position);
        restoreCommonProperties();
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
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(false);
        setWinCon(false);
        setDeathCon(false);
    }
}
