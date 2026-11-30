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

    public boolean verticalSentenceFormed(){
        return this.ObjsAt(this.getNextPos(Direction.UP)).getLast() instanceof NameWords && this.ObjsAt(this.getNextPos(Direction.DOWN)).getLast() instanceof AdjWords;
    }

    public boolean horizontalSentenceFormed(){
        return this.ObjsAt(this.getNextPos(Direction.LEFT)).getLast() instanceof NameWords && this.ObjsAt(this.getNextPos(Direction.RIGHT)).getLast() instanceof AdjWords;
    }

    public void sentenceFormed(){
        verify(Direction.UP);
        verify(Direction.LEFT);
    }

    public void verify(Direction d){
        WordObject wo1 = getNextObjs(this.getNextPos(d));
        WordObject wo2 = getNextObjs(this.getNextPos(d.opposite()));
        if(wo1 == null || wo2 == null){
            return;
        }
        if(!differentType(wo1, wo2)){
            return;
        }
        if(wo1 instanceof AdjWords adj){
            NameWords name = (NameWords) wo2;
            adj.setAtribute(name.getObjName());
        } else {
            NameWords name = (NameWords) wo1;
            AdjWords adj = (AdjWords) wo2;
            adj.setAtribute(name.getObjName());
        }
    }

    private WordObject getNextObjs(Point2D wordPos){
        List<GameObject> objectList = ObjsAt(wordPos);
        for(GameObject obj : objectList){
            if(obj instanceof WordObject wordObj){
                return wordObj;
            }
        }
        return null;
    }

    private boolean differentType(WordObject wo1, WordObject wo2){
        return ((wo1 instanceof NameWords && wo2 instanceof AdjWords)
         || (wo2 instanceof NameWords && wo1 instanceof AdjWords));
    }


}
