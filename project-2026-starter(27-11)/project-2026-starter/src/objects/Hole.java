package objects;

import pt.iscte.poo.utils.Point2D;

import java.util.List;

public class Hole extends GameObject {

    public Hole(Point2D position){
        super(position);
        restoreCommonProperties();
    }

    @Override
    public String getName() {
        return "hole";
    }

    @Override
    public int getLayer() {
        return 10;
    }

    @Override
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(false);
        setWinCon(false);
        setDeathCon(true);
    }

    @Override
    public void react(){
        List<GameObject> gameObjectList = ObjsAt(getPosition());
        for(GameObject obj : gameObjectList){
            if(obj instanceof Box){
                obj.setUsable(false);
                this.setUsable(false);
                this.setDeathCon(false);
            }
        }
        super.react();
    }
}
