package objects;

public interface Movement {

    boolean blocks(GameObject object);

    boolean canBePushedBy(GameObject object);

}
