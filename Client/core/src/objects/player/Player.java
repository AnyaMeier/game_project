package objects.player;

import animations.MovingAnimations;
import network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import objects.GameEntity;

import static helper.Constants.PPM;

public class Player extends GameEntity {
    private String direction = "right";
    private String lastDirection = "right";
    private String isMoving = "no";
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    private NetworkMain clientNetwork;
    public Player(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body);
        this.speed = 400;
        this.clientNetwork = clientNetwork;
        this.runningRightAnimation = MovingAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MovingAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MovingAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MovingAnimations.getIdleLeftAnimation();
        this.stateTime = 0f;
    }

    @Override
    public void update() {
        x = body.getPosition().x * PPM;
        y = body.getPosition().y * PPM;
        clientNetwork.sendPlayerMovement(x, y);
        checkUserInput();
    }

    @Override
    public void render(SpriteBatch batch) {
        stateTime += Gdx.graphics.getDeltaTime();

        x = body.getPosition().x * PPM - 19;
        y = body.getPosition().y * PPM - 19;

        if (isMoving.equals("yes")){
            switch (direction) {
                case "right":
                    currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x, y, 40, 40);
                    break;
                case "left":
                    currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x, y, 40, 40);
            }
        }
        if (isMoving.equals("no")) {
            switch (direction) {
                case "right":
                    currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x, y, 40, 40);
                    break;
                case "left":
                    currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x, y, 40, 40);
            }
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
}
