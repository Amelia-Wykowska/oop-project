package objects;

import pt.iscte.poo.utils.Point2D;

public class WordBox extends NameWords {

    public WordBox(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "word-box";
    }

    @Override
    public int getLayer() {
        return 18;
    }
    
}
