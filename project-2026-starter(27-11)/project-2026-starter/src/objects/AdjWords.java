package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class AdjWords extends WordObject{

    public AdjWords(Point2D position) {
        super(position);
    }

    public abstract void setAtribute(String objStr);

}
