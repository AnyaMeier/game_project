package objects.other_players;


import animations.GhostAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import sound.Sound;

public class Ghost extends OtherPlayer {
    private Animation<TextureRegion> flyingRightAnimation;
    private Animation<TextureRegion> flyingLeftAnimation;
    private Animation<TextureRegion> attackingRightAnimation;
    private Animation<TextureRegion> attackingLeftAnimation;
    private TextureRegion currentSprite;
    private float stateTime;
    private float attackTime;
    private Sound sound;
    private com.badlogic.gdx.audio.Sound ghostBreathingSound;
    private com.badlogic.gdx.audio.Sound ghostBiteSound;
    private boolean breathingSoundPlaying;
    private boolean biteSoundPlaying;
    private long breathingSoundId;
    private long biteSoundId;

    public Ghost(float x, float y, String animationMovement, int id) {
        super(x, y, animationMovement, id);
        this.flyingRightAnimation = GhostAnimations.getFlyingRightAnimation();
        this.flyingLeftAnimation = GhostAnimations.getFlyingLeftAnimation();
        this.attackingRightAnimation = GhostAnimations.getAttackingRightAnimation();
        this.attackingLeftAnimation = GhostAnimations.getAttackingLeftAnimation();
        this.stateTime = 0f;
        this.attackTime = 0f;
        this.sound = Sound.getInstance();
        this.ghostBreathingSound = sound.getGhostBreathing();
        this.ghostBiteSound = sound.getGhostBite();
    }

    @Override
    public void render(SpriteBatch batch) {
        isAttackFinished();
        stateTime += Gdx.graphics.getDeltaTime();
        float sprite_x = x - 19;
        float sprite_y = y - 19;

        switch (animationMovement) {
            case "flyingRight":
                currentSprite = flyingRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y, 40, 40);
                break;
            case "flyingLeft":
                currentSprite = flyingLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y, 40, 40);
                break;
            case "attackingRight":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = attackingRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y, 40, 40);
                break;
            case "attackingLeft":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = attackingLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, sprite_x, sprite_y, 40, 40);
                break;
        }
    }

    private void isAttackFinished() {
        if (attackingRightAnimation.isAnimationFinished(attackTime)
                || attackingLeftAnimation.isAnimationFinished(attackTime)) {
            attackTime = 0;
        }
    }

    public boolean isMoving() {
        return animationMovement.equals("flyingRight") || animationMovement.equals("flyingLeft");
    }

    public boolean isAttacking() {
        return animationMovement.equals("attackingRight") || animationMovement.equals("attackingLeft");
    }

    public void sound(float volume) {
        if (isMoving()) {
            if (!breathingSoundPlaying) {
                this.breathingSoundId = ghostBreathingSound.loop();
                breathingSoundPlaying = true;
            }
            ghostBreathingSound.setVolume(breathingSoundId, volume * sound.getVolumePercentage());
        } else if (!isMoving()) {
            if (breathingSoundPlaying) {
                ghostBreathingSound.stop(this.breathingSoundId);
                breathingSoundPlaying = false;
            }
        }
        if (isAttacking() && !biteSoundPlaying) {
            biteSoundId = ghostBiteSound.play();
            ghostBiteSound.setVolume(biteSoundId, volume * sound.getVolumePercentage());
            biteSoundPlaying = true;
        } else if (!isAttacking() && biteSoundPlaying) {
            ghostBiteSound.stop(biteSoundId);
            biteSoundPlaying = false;
        }
    }
}
