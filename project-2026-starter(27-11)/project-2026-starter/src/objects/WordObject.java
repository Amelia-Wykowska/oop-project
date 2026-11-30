package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class WordObject extends GameObject {

    public WordObject(Point2D position) {
        super(position);
        restoreCommonProperties();
    }

    @Override
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(true);
        setWinCon(false);
        setDeathCon(false);
    }

    @Override
    public boolean moveAux(Direction d, GameObject obj){
        if(obj instanceof WordObject){
            return false;
        } else {
            return super.moveAux(d, obj);
        }
    }
}
