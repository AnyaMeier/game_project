package objects.player;


import animations.MovingAnimations;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.mygdx.game.MyGdxGame;

import static helper.Constants.PPM;

public class OtherPlayer {
    private float x, y;
    private boolean playerInitialized = false;
    private float lastX, lastY;
    private String direction = "right";
    private String lastDirection = "right";
    private String isMoving = "no";
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    TextureRegion currentSprite;
    float stateTime;

    public OtherPlayer(float x, float y) {
        this.x = x;
        this.y = y;
        this.lastX = x;
        this.lastY = y;
        this.runningRightAnimation = MovingAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MovingAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MovingAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MovingAnimations.getIdleLeftAnimation();
        this.stateTime = 0f;
        this.playerInitialized = true;
    }

    public void setX(float x) {
        lastX = this.x;
        this.x = x;
    }

    public void setY(float y) {
        lastY = this.y;
        this.y = y;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }


    private void checkMovementDirection() {
        if (x > lastX) {
            direction = "right";
            isMoving = "yes";
            lastDirection = direction;
        }
        if (x < lastX) {
            direction = "left";
            isMoving = "yes";
            lastDirection = direction;
        }
        if (y > lastY) {
            direction = lastDirection;
            isMoving = "yes";
        }
        if (y < lastY) {
            direction = lastDirection;
            isMoving = "yes";
        }
        if (x == lastX && y == lastY) {
            isMoving = "no";
        }
    }



    public void render(SpriteBatch batch) {
        stateTime += Gdx.graphics.getDeltaTime();
        checkMovementDirection();
        if (isMoving.equals("yes")){
            switch (direction) {
                case "right":
                    currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                    break;
                case "left":
                    currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
            }
        }
        if (isMoving.equals("no")) {
            switch (direction) {
                case "right":
                    currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
                    break;
                case "left":
                    currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                    batch.draw(currentSprite, x - 19, y - 19, 40, 40);
            }
        }
    }

    public boolean isPlayerInitialized() {
        return playerInitialized;
    }
}
