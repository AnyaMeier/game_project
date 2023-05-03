package objects.other_players;

import animations.MurdererAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
public class OtherMurderer  extends OtherPlayer {
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    Animation<TextureRegion> killingRightAnimation;
    Animation<TextureRegion> killingLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    public OtherMurderer(float x, float y, String animationMovement) {
        super(x, y, animationMovement);
        this.runningRightAnimation = MurdererAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MurdererAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MurdererAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MurdererAnimations.getIdleLeftAnimation();
        this.killingRightAnimation = MurdererAnimations.getKillingRightAnimation();
        this.killingLeftAnimation = MurdererAnimations.getKillingLeftAnimation();
        this.stateTime = 0f;
    }

    @Override
    public void render(SpriteBatch batch) {
        stateTime += Gdx.graphics.getDeltaTime();
        switch (animationMovement) {
            case "runningRight":
                currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 20);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 20);
                break;
            case "idleRight":
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 20);
                break;
            case "idleLeft":
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x - 48, y - 20);
                break;
        }
    }
}
