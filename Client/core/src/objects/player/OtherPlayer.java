package objects.player;


import animations.MovingAnimations;
import com.badlogic.gdx.Gdx;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


public class OtherPlayer {
    private float x, y;

    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> deathRightAnimation;
    Animation<TextureRegion> deathLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    private String animationMovement;

    public OtherPlayer(float x, float y, String animationMovement) {
        this.x = x;
        this.y = y;
        this.animationMovement = animationMovement;
        this.runningRightAnimation = MovingAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MovingAnimations.getRunningLeftAnimation();
        this.deathRightAnimation = MovingAnimations.getDeathRightAnimation();
        this.deathLeftAnimation = MovingAnimations.getDeathLeftAnimation();
        this.idleRightAnimation = MovingAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MovingAnimations.getIdleLeftAnimation();
        this.stateTime = 0f;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public void setAnimationMovement(String animationMovement) {
        this.animationMovement = animationMovement;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }


    public void render(SpriteBatch batch) {
        stateTime += Gdx.graphics.getDeltaTime();
        switch (animationMovement) {
            case "runningRight":
                currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
            case ("idleRight"):
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
            case ("idleLeft"):
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
        }
    }
}
