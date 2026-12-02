package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Flag extends GameObject implements Movement, Reactive{

    public Flag(Point2D position){
        super(position);
    }

    @Override
    public String getName() {
        return "flag";
    }

    @Override
    public int getLayer() {
        return 19;
    }

    @Override
    public boolean blocks(GameObject object) {
        return !object.equals(getCurrentRoom().getPlayer());
    }

    @Override
    public boolean canBePushedBy(GameObject object) {
        return !object.equals(getCurrentRoom().getPlayer());
    }

    private boolean trigger() {
        return getPosition().equals(getCurrentRoom().getPlayer().getPosition());
    }

    @Override
    public void reaction() {
        if(trigger()){
            GameEngine.getInstance().win();
        }
    }
}
