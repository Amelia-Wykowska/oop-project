package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Ghost extends GameObject {

	public Ghost(Point2D position) {
		super(position);
	}

	@Override
	public String getName() {
		return "ghost";
	}

	@Override
	public int getLayer() {
		return 25;
	}

}
