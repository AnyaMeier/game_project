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
    private float stateTime;

    private float attackTime;

    private float sprite_x = 0;
    private float sprite_y = 0;

    public OtherMurderer(float x, float y, String animationMovement, int id) {
        super(x, y, animationMovement, id);
        this.runningRightAnimation = MurdererAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MurdererAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MurdererAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MurdererAnimations.getIdleLeftAnimation();
        this.killingRightAnimation = MurdererAnimations.getKillingRightAnimation();
        this.killingLeftAnimation = MurdererAnimations.getKillingLeftAnimation();
        this.stateTime = 0f;
        this.attackTime = 0f;
    }

    @Override
    public void render(SpriteBatch batch) {
        isAttacking();
        stateTime += Gdx.graphics.getDeltaTime();
        sprite_x = x - 48;
        sprite_y = y - 20;
        switch (animationMovement) {
            case "runningRight":
                currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y);
                break;
            case "idleRight":
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y);
                break;
            case "idleLeft":
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y);
                break;
            case "swingRight":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = killingRightAnimation.getKeyFrame(attackTime, false);
                batch.draw(currentSprite, sprite_x - 2, sprite_y - 7);
                break;
            case "swingLeft":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = killingLeftAnimation.getKeyFrame(attackTime, false);
                batch.draw(currentSprite, sprite_x + 9, sprite_y - 8);
                break;
        }
    }

    private void isAttacking() {
        if (killingRightAnimation.isAnimationFinished(attackTime )
                || killingLeftAnimation.isAnimationFinished(attackTime)) {
            attackTime = 0;
        }
    }
}
