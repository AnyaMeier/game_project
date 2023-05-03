package objects.other_players;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class OtherPlayer {
    protected float x, y;

    protected String animationMovement;

    public OtherPlayer(float x, float y, String animationMovement) {
        this.x = x;
        this.y = y;
        this.animationMovement = animationMovement;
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

    public void setAnimationMovement(String animationMovement) {
        this.animationMovement = animationMovement;
    }

    public abstract void render(SpriteBatch batch);
}
