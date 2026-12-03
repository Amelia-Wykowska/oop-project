package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class NameWords extends WordObject implements Droppable{

    private String objName;

    public NameWords(Point2D position) {
        super(position);
    }

    public String getObjName() {
        return objName;
    }

    public void setObjName(String s){
        objName = s;
    }
}
