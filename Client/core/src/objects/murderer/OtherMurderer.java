package objects.murderer;

import animations.MurdererMovementAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
public class OtherMurderer {
    private float x, y;

    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    private String animationMovement;

    public OtherMurderer(float x, float y, String animationMovement) {
        this.x = x;
        this.y = y;
        this.animationMovement = animationMovement;
        this.runningRightAnimation = MurdererMovementAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MurdererMovementAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MurdererMovementAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MurdererMovementAnimations.getIdleLeftAnimation();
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
                batch.draw(currentSprite, x - 48, y - 48);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 48);
                break;
            case ("idleRight"):
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 48);
                break;
            case ("idleLeft"):
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 48);
                break;
        }
    }
}
