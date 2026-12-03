package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Box extends AffectedBySentences implements Movement, Reactive, Coverable{

    private boolean usable = true;

    public Box(Point2D position){
        super(position);
        setDefaultSettings();
    }

    @Override
    public void setDefaultSettings() {
        setMove(false);
        setStop(false);
        setWin(false);
    }

    public boolean isUsable() {
        return usable;
    }

    public void setUsable(boolean usable) {
        this.usable = usable;
    }

    @Override
    public String getName() {
        return "box";
    }

    @Override
    public int getLayer() {
        return 17;
    }
    
    @Override
    public void setCover(boolean cover) {
    	setUsable(!cover);
    }

    @Override
    public boolean blocks(GameObject object) {
        return (isStop() || isMove()) && isUsable();
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return isMove() && isUsable();
    }

    @Override
    public void reaction() {
        if(isWin() && getPosition().equals(getCurrentRoom().getPlayer().getPosition()) && isUsable()){
            GameEngine.getInstance().win();
        }
        setDefaultSettings();
    }
}
