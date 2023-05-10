package objects.other_players;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import static com.badlogic.gdx.math.Vector2.dst2;

public abstract class OtherPlayer {
    protected Sound footsteps;
    protected float x, y;
    protected long id;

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


    public float calculateFootstepVolume(float x, float y) {
        float distance = dst2(x, y, this.x, this.y);
        int range = 100;
        float volume = 1 - ((distance * distance) / ((float) ((range * 32) * (range * 32))));
        return volume;
    }

    public Sound getFootsteps() {
        return footsteps;
    }

    public long getId() {
        return id;
    }
}
