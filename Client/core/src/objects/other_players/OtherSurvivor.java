package objects.other_players;


import animations.SurvivorAnimations;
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
        this.runningRightAnimation = SurvivorAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = SurvivorAnimations.getRunningLeftAnimation();
        this.deathRightAnimation = SurvivorAnimations.getDeathRightAnimation();
        this.deathLeftAnimation = SurvivorAnimations.getDeathLeftAnimation();
        this.idleRightAnimation = SurvivorAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = SurvivorAnimations.getIdleLeftAnimation();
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
