package objects.other_players;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class OtherPlayer {
    protected float x, y;
    protected int id;
    protected String animationMovement;
    protected boolean alive = true;
    public OtherPlayer(float x, float y, String animationMovement, int id) {
        this.x = x;
        this.y = y;
        this.animationMovement = animationMovement;
        this.id = id;
    }


    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getId() {
        return id;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public void setAnimationMovement(String animationMovement) {
        this.animationMovement = animationMovement;
    }

    public abstract void render(SpriteBatch batch);
}
