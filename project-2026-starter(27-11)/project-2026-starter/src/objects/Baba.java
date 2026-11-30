package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import pt.iscte.poo.game.GameEngine;

public class Baba extends GameObject {

    private String direction;

    public Baba(Point2D position, String direction) {
    	super(position);
        this.direction = direction;
        restoreCommonProperties();
    }

    @Override
    public String getName() {
        return "baba-" + direction;
    }

    @Override
    public int getLayer() {
        return 25;
    }


    @Override
    public void restoreCommonProperties() {
        setTangible(true);
        setMovable(true);
        setWinCon(false);
        setDeathCon(false);
    }

    @Override
    public void move(Direction d) {

        if(d == Direction.DOWN){
            direction = "d";
        }
        if(d == Direction.LEFT){
            direction = "l";
        }
        if(d == Direction.RIGHT){
            direction = "r";
        }
        if(d == Direction.UP){
            direction = "u";
        }

        super.move(d);
    }
}
