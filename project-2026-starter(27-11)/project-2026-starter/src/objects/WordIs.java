package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import java.util.List;

public class WordIs extends WordObject {

    public WordIs(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "word-is";
    }

    @Override
    public int getLayer() {
        return 18;
    }


    //Tentativa de verificar se as frases são válidas
    //AINDA NÃO IMPLEMENTADA, PODE DAR ERRO
    public boolean isSentenceFormed(){
        Direction[] directions = Direction.values();
        boolean SentenceH = this.ObjsAt(this.getNextPos(directions[0])).getLast() instanceof NameWords && this.ObjsAt(this.getNextPos(directions[2])).getLast() instanceof AdjWords;
        boolean SentenceV = this.ObjsAt(this.getNextPos(directions[1])).getLast() instanceof NameWords && this.ObjsAt(this.getNextPos(directions[3])).getLast() instanceof AdjWords;
        if(SentenceV && SentenceH){
            //restart level
            return false;
        }
        return SentenceH || SentenceV;
    }

}
