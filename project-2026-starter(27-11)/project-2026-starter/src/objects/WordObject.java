package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class WordObject extends GameObject implements Movement {

    public WordObject(Point2D position) {
        super(position);
    }

    @Override
    public boolean moveAux(Direction d, GameObject obj){
        if(obj instanceof WordObject){
            return false;
        } else {
            return super.moveAux(d, obj);
        }
    }

    @Override
    public boolean blocks(GameObject object) {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return !(object instanceof WordObject);
    }
}
