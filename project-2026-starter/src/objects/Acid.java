package objects;

import pt.iscte.poo.utils.Point2D;

public class Acid extends GameObject implements Movement, Droppable {

	
	public Acid(Point2D position) {
		super(position);
	}
	
	@Override
	public String getName() {
		return "acid";
	}

	@Override
	public int getLayer() {
		return 20;
	}
	
    @Override
    public boolean blocks(GameObject object) {
        return true;
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return true;
    }

}