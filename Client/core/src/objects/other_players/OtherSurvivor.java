package objects.other_players;


import animations.MovingAnimations;
import com.badlogic.gdx.Gdx;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


public class OtherSurvivor extends OtherPlayer {

    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> deathRightAnimation;
    Animation<TextureRegion> deathLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    public OtherSurvivor(float x, float y, String animationMovement) {
        super(x, y, animationMovement);
        this.runningRightAnimation = MovingAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MovingAnimations.getRunningLeftAnimation();
        this.deathRightAnimation = MovingAnimations.getDeathRightAnimation();
        this.deathLeftAnimation = MovingAnimations.getDeathLeftAnimation();
        this.idleRightAnimation = MovingAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MovingAnimations.getIdleLeftAnimation();
        this.stateTime = 0f;
    }

    @Override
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
            case "idleRight":
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
            case "idleLeft":
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                break;
        }
    }
}
