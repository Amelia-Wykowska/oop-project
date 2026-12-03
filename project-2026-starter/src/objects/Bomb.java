package objects;

import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject implements Movement, Reactive, Tickable{
	
	private static final int FUSETICKS = 10;
	private int activationTime = -1;

    public Bomb(Point2D position) {
        super(position);
    }

    @Override
    public String getName() {
        return "bomb";
    }

    @Override
    public int getLayer() {
        return 18;
    }

    @Override
    public boolean blocks(GameObject object) {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return true;
    }

    @Override
    public void reaction() {
    	
    }

	@Override
	public void onTick() {
		if(activationTime < 0)
			return;
		activationTime--;
		if(activationTime == 0)
			explode();
	}
    
	public void explode(){
        List<Point2D> surroundPos = getPosition().getWideNeighbourhoodPoints();
        surroundPos.add(getPosition());
        for(Point2D pos : surroundPos){
            if(pos.equals(getCurrentRoom().getPlayer().getPosition())){
                GameEngine.getInstance().defeat();
            } else {
                for(GameObject obj : ObjsAt(pos)){
                    if(obj instanceof Wall){
                        getCurrentRoom().removeObject(obj);
                        getCurrentRoom().addObject(new CrackedWall(pos));
                    }
                    if(!(obj instanceof Dirt || obj instanceof Hole)){
                        if(obj instanceof UtilitySwitch utilitySwitch){
                            if(utilitySwitch.isUsable()){
                                getCurrentRoom().removeObject(obj);
                            }
                        } else {
                            getCurrentRoom().removeObject(obj);
                        }
                    }
                }
            }
        }
    }
	
	@Override
	public boolean moveAux(Direction d, GameObject obj) {
		if(obj.equals(getCurrentRoom().getPlayer()))
			lightFuse();
		return super.moveAux(d, obj);
	}

	
	public void lightFuse() {
		if(activationTime < 0)
			activationTime = FUSETICKS;
	}
    
}
