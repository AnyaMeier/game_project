package objects.client_player;

import animations.SurvivorAnimations;
import network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import sound.Sound;

import static helper.Constants.PPM;

public class ClientSurvivor extends ClientPlayer {
    private String direction = "right";
    private String lastDirection = "right";
    private String isMoving = "no";
    private Animation<TextureRegion> runningRightAnimation;
    private Animation<TextureRegion> runningLeftAnimation;
    private Animation<TextureRegion> deathRightAnimation;
    private Animation<TextureRegion> deathLeftAnimation;
    private Animation<TextureRegion> idleRightAnimation;
    private Animation<TextureRegion> idleLeftAnimation;
    private TextureRegion currentSprite;
    private String animationMovement;
    private float stateTime;

    private float deathTime;

    private NetworkMain clientNetwork;

    private Sound sound;

    private com.badlogic.gdx.audio.Sound runningSound;

    private com.badlogic.gdx.audio.Sound deathSound;

    private boolean runningSoundPlaying = false;

    private long runningSoundId;

    private boolean deathSoundPlaying = false;


    public ClientSurvivor(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body);
        this.speed = 400;
        this.clientNetwork = clientNetwork;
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
    public void update() {
        x = body.getPosition().x * PPM;
        y = body.getPosition().y * PPM;
        if (clientNetwork.isClientAlive()) {
            if (isMoving.equals("yes")) {
                switch (direction) {
                    case "right":
                        animationMovement = "runningRight";
                        clientNetwork.sendPlayerMovement(x, y, animationMovement);
                        break;
                    case "left":
                        animationMovement = "runningLeft";
                        clientNetwork.sendPlayerMovement(x, y, animationMovement);
                        break;
                }
            }
            if (isMoving.equals("no")) {
                switch (direction) {
                    case "right":
                        animationMovement = "idleRight";
                        clientNetwork.sendPlayerMovement(x, y, animationMovement);
                        break;
                    case "left":
                        animationMovement = "idleLeft";
                        clientNetwork.sendPlayerMovement(x, y, animationMovement);
                        break;
                }
            }
            checkUserInput();
        } else {
            if (direction.equals("right")) {
                animationMovement = "deathRight";
                clientNetwork.sendPlayerMovement(x, y, animationMovement);
            } else if (direction.equals("left")) {
                animationMovement = "deathLeft";
                clientNetwork.sendPlayerMovement(x, y, animationMovement);
            }
            deathAnimationChecker();
        }
    }

    @Override
    public void render(SpriteBatch batch) {
        sound();
        stateTime += Gdx.graphics.getDeltaTime();

        x = body.getPosition().x * PPM - 19;
        y = body.getPosition().y * PPM - 19;
        switch (animationMovement) {
            case "runningRight":
                currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
            case "idleRight":
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
            case "idleLeft":
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
            case "deathRight":
                deathTime += Gdx.graphics.getDeltaTime();
                currentSprite = deathRightAnimation.getKeyFrame(deathTime, false);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
            case "deathLeft":
                deathTime += Gdx.graphics.getDeltaTime();
                currentSprite = deathLeftAnimation.getKeyFrame(deathTime, false);
                batch.draw(currentSprite, x, y, 40, 40);
                break;
        }
    }


    private void checkUserInput() {
        velX = 0;
        velY = 0;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            direction = "right";
            isMoving = "yes";
            lastDirection = direction;
            velX = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            direction = "left";
            isMoving = "yes";
            lastDirection = direction;
            velX = -1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            direction = lastDirection;
            isMoving = "yes";
            velY = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            direction = lastDirection;
            isMoving = "yes";
            velY = -1;
        }
        if (!Gdx.input.isKeyPressed(Input.Keys.ANY_KEY)) {
            isMoving = "no";
        }

        body.setLinearVelocity(velX * speed * Gdx.graphics.getDeltaTime(),
                velY * speed * Gdx.graphics.getDeltaTime());
    }

    private void deathAnimationChecker() {
        if (deathRightAnimation.isAnimationFinished(deathTime) || deathLeftAnimation.isAnimationFinished(deathTime)) {
            alive = false;
        }
    }

    private boolean isDying() {
        return animationMovement.equals("deathRight") || animationMovement.equals("deathLeft");
    }

    private void sound() {
        if (!deathSoundPlaying & isDying()) {
            long deathSoundId = deathSound.loop();
            deathSound.setLooping(deathSoundId, false);
            deathSound.setVolume(deathSoundId, 0.5f * sound.getVolumePercentage());
            deathSoundPlaying = true;
        } else if (isMoving.equals("yes")) {
            if (!runningSoundPlaying) {
                this.runningSoundId = runningSound.loop();
                runningSound.setVolume(runningSoundId,0.8f *  sound.getVolumePercentage());
                runningSoundPlaying = true;
            }
        } else if (isMoving.equals("no")) {
            if (runningSoundPlaying) {
                runningSound.stop(this.runningSoundId);
                runningSoundPlaying = false;
            }
        }
    }

    public com.badlogic.gdx.audio.Sound getRunningSound() {
        return runningSound;
    }

    public long getRunningSoundId() {
        return runningSoundId;
    }
}