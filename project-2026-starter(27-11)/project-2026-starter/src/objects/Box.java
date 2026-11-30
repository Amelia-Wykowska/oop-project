package objects;

import pt.iscte.poo.utils.Point2D;

public class Box extends GameObject {

    public Box(Point2D position){
        super(position);
        restoreCommonProperties();
    }

    @Override
    public String getName() {
        return "box";
    }

    @Override
    public int getLayer() {
        return 20;
    }

    @Override
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(false);
        setWinCon(false);
        setDeathCon(false);
    }
}
