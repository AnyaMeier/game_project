package objects.other_entities;


import animations.SurvivorAnimations;
import com.badlogic.gdx.Gdx;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import sound.Sound;


public class OtherSurvivor extends OtherPlayer {

    private Animation<TextureRegion> runningRightAnimation;
    private Animation<TextureRegion> runningLeftAnimation;
    private Animation<TextureRegion> deathRightAnimation;
    private Animation<TextureRegion> deathLeftAnimation;
    private Animation<TextureRegion> idleRightAnimation;
    private Animation<TextureRegion> idleLeftAnimation;
    private TextureRegion currentSprite;
    private float stateTime;

    private float deathTime;

    private Sound sound;
    private com.badlogic.gdx.audio.Sound runningSound;
    private com.badlogic.gdx.audio.Sound deathSound;
    private boolean runningSoundPlaying;
    private boolean deathSoundPlaying = false;
    private long runningSoundId;
    private long deathSoundId;


    public OtherSurvivor(float x, float y, String animationMovement, int id) {
        super(x, y, animationMovement, id);
        this.runningRightAnimation = SurvivorAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = SurvivorAnimations.getRunningLeftAnimation();
        this.deathRightAnimation = SurvivorAnimations.getDeathRightAnimation();
        this.deathLeftAnimation = SurvivorAnimations.getDeathLeftAnimation();
        this.idleRightAnimation = SurvivorAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = SurvivorAnimations.getIdleLeftAnimation();
        this.stateTime = 0f;
        this.deathTime = 0f;
        this.sound = Sound.getInstance();
        this.runningSound = sound.getSurvivorRunningSound();
        this.deathSound = sound.getSurvivorDeathSound();
    }

    @Override
    public void render(SpriteBatch batch) {
        if (!isDeathAnimationFinished()) {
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
                case "deathRight":
                    deathTime += Gdx.graphics.getDeltaTime();
                    currentSprite = deathRightAnimation.getKeyFrame(deathTime, false);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                    break;
                case "deathLeft":
                    deathTime += Gdx.graphics.getDeltaTime();
                    currentSprite = deathLeftAnimation.getKeyFrame(deathTime, false);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                    break;
            }
        }
    }

    private boolean isDeathAnimationFinished() {
        if (deathRightAnimation.isAnimationFinished(deathTime)
                || deathLeftAnimation.isAnimationFinished(deathTime)) {
            deathTime = 0;
            return true;
        }
        return false;
    }

    public boolean isMoving() {
        return animationMovement.equals("runningRight") || animationMovement.equals("runningLeft");
    }

    public boolean isDying() {
        return animationMovement.equals("deathRight") || animationMovement.equals("deathLeft");
    }

    public void sound(float volume) {
        if (isDying() && !deathSoundPlaying) {
            deathSoundId = deathSound.loop();
            deathSound.setLooping(deathSoundId, false);
            deathSound.setVolume(deathSoundId, 0.5f * sound.getVolumePercentage());
            deathSoundPlaying = true;
        } else if (isMoving()) {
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
    }
}
