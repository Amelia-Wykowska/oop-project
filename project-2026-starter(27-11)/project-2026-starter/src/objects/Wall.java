package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends GameObject {

    public Wall(Point2D position){
        super(position);
        restoreCommonProperties();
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
    public void restoreCommonProperties() {
        setTangible(false);
        setMovable(false);
        setWinCon(false);
        setDeathCon(false);
    }
}