package objects.other_players;

import animations.MurdererAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import sound.Sound;

public class OtherMurderer extends OtherPlayer {
    private Animation<TextureRegion> runningRightAnimation;
    private Animation<TextureRegion> runningLeftAnimation;
    private Animation<TextureRegion> idleRightAnimation;
    private Animation<TextureRegion> idleLeftAnimation;
    private Animation<TextureRegion> killingRightAnimation;
    private Animation<TextureRegion> killingLeftAnimation;
    private TextureRegion currentSprite;
    private float stateTime;

    private float attackTime;

    private float sprite_x = 0;
    private float sprite_y = 0;

    private Sound sound;
    private com.badlogic.gdx.audio.Sound runningSound;

    private com.badlogic.gdx.audio.Sound attackingSound;

    private boolean runningSoundPlaying;
    private boolean attackingSoundPlaying;
    private long runningSoundId;

    private long attackSoundId;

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
        this.sound = Sound.getInstance();
        this.runningSound = sound.getMurdererRunningSound();
        this.attackingSound = sound.getMurdererAttackSound();
    }

    @Override
    public void render(SpriteBatch batch) {
        isAttackFinished();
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

    private void isAttackFinished() {
        if (killingRightAnimation.isAnimationFinished(attackTime)
                || killingLeftAnimation.isAnimationFinished(attackTime)) {
            attackTime = 0;
        }
    }

    public boolean isMoving() {
        return animationMovement.equals("runningRight") || animationMovement.equals("runningLeft");
    }

    public boolean isAttacking() {
        return animationMovement.equals("swingRight") || animationMovement.equals("swingLeft");
    }

    public void sound(float volume) {
        if (isMoving()) {
            if (!runningSoundPlaying) {
                this.runningSoundId = runningSound.loop();
                runningSoundPlaying = true;
            }
            runningSound.setVolume(runningSoundId, volume * sound.getVolumePercentage());
        } else if (!isMoving()) {
            if (runningSoundPlaying) {
                runningSound.stop(this.runningSoundId);
                runningSoundPlaying = false;
            }
        }
        if (isAttacking() && !attackingSoundPlaying) {
            attackSoundId = attackingSound.play();
            attackingSound.setVolume(attackSoundId, volume * sound.getVolumePercentage());
            attackingSoundPlaying = true;
        } else if (!isAttacking() && attackingSoundPlaying) {
            attackingSound.stop(attackSoundId);
            attackingSoundPlaying = false;
        }
    }
}
