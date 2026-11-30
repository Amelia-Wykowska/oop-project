package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Flag extends GameObject {

    public Flag(Point2D position){
        super(position);
        restoreCommonProperties();
    }

    @Override
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(true);
        setWinCon(true);
        setDeathCon(false);
    }

    @Override
    public String getName() {
        return "flag";
    }

    @Override
    public int getLayer() {
        return 19;
    }

    @Override
    public boolean moveAux(Direction d, GameObject obj){
        if(obj.equals(getCurrentRoom().getPlayer())){
            obj.setPosition(this.getPosition());
            return true;
        } else {
            return super.moveAux(d, obj);
        }
    }
}
