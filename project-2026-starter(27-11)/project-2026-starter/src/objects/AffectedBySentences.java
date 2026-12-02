package objects;

import pt.iscte.poo.utils.Point2D;

public abstract class AffectedBySentences extends GameObject{

    private boolean move;
    private boolean stop;
    private boolean win;

    public AffectedBySentences(Point2D position) {
        super(position);
    }

    public boolean isMove() {
        return move;
    }

    public void setMove(boolean move) {
        this.move = move;
    }

    public boolean isStop() {
        return stop;
    }

    public void setStop(boolean stop){
        this.stop = stop;
    }

    public boolean isWin() {
        return win;
    }

    public void setWin(boolean win){
        this.win = win;
    }

    public abstract void setDefaultSettings();
}
