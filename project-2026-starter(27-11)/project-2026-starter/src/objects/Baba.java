package objects;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

import java.util.List;

import pt.iscte.poo.game.GameEngine;

public class Baba extends GameObject {

    private String direction;

    public Baba(Point2D position, String direction) {
    	super(position);
        this.direction = direction;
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
    public boolean isTangible() {
        return false;
    }

    @Override
    public boolean isMovable() {
        return true;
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
