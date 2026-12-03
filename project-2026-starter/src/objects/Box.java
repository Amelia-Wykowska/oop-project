package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Box extends AffectedBySentences implements Movement, Reactive, Cover, UtilitySwitch {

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


    @Override
    public String getName() {
        return "box";
    }

    @Override
    public int getLayer() {
        return 17;
    }
    
    
	@Override
	public void toggleUtility() {
		usable = false;
	}
	
	@Override
    public boolean isUsable() {
        return usable;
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
