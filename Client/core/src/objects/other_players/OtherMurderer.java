package objects.other_players;

import animations.MurdererMovementAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
public class OtherMurderer  extends OtherPlayer {
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    public OtherMurderer(float x, float y, String animationMovement) {
        super(x, y, animationMovement);
        this.runningRightAnimation = MurdererMovementAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MurdererMovementAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MurdererMovementAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MurdererMovementAnimations.getIdleLeftAnimation();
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
