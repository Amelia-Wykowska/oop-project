package objects;

import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends GameObject implements Movement, Reactive, Tickable, Droppable{
	
	private static final int FUSETICKS = 10;
	private int ticksLeft = -1;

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
	public void onTick(int tick) {
		if(ticksLeft < 0)
			return;
		ticksLeft--;
		if(ticksLeft == 0)
			explode();
	}
    
	private void explode() {
		List<Point2D> points = this.getPosition().getWideNeighbourhoodPoints();
		for(Point2D p : points) {
			for(GameObject obj : ObjsAt(p)) {
				if(obj instanceof Wall) {
					getCurrentRoom().removeObject(obj);
					getCurrentRoom().addObject(new CrackedWall(p));
				}
				if (obj instanceof Baba) {
					GameEngine.getInstance().defeat();
				}
				if(!(obj instanceof Dirt)) {
					getCurrentRoom().removeObject(obj);
				}
			}
		}
		getCurrentRoom().removeObject(this);
	}

	@Override
	public void move(Direction d) {
		Point2D positionBefore = getPosition();
		super.move(d);
		if(!(positionBefore.equals(getPosition()))) {
			lightFuse();
		}
	}
	
	public void lightFuse() {
		if(ticksLeft < 0)
			ticksLeft = FUSETICKS;
	}
    
}
