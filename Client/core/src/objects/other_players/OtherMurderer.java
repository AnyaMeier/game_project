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
        this.footsteps = Gdx.audio.newSound(Gdx.files.internal("Sound/mixkit-monster-footstep-1975-2.wav"));
        this.id = footsteps.loop();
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
        setFootsteps();
    }
    public void setFootsteps() {
        if (animationMovement.equals("runningRight") || animationMovement.equals("runningLeft")) {
            footsteps.setVolume(id, 0.5f);
        } else {
            footsteps.setVolume(id, 0);
        }
    }
}
