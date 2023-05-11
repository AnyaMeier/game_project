package objects.client_player;

import animations.MurdererAnimations;
import com.badlogic.gdx.math.Vector2;
import network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import objects.other_players.OtherPlayer;

import java.util.List;
import java.util.Vector;

import static helper.Constants.PPM;

public class ClientMurderer extends ClientPlayer {
    private String direction = "right";
    private String lastDirection = "right";
    private String isMoving = "no";
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleRightAnimation;
    Animation<TextureRegion> idleLeftAnimation;
    Animation<TextureRegion> killingRightAnimation;
    Animation<TextureRegion> killingLeftAnimation;

    TextureRegion currentSprite;
    private String animationMovement;
    private float stateTime;

    private boolean isAttacking = false;

    private float attackTime;
    private NetworkMain clientNetwork;

    public ClientMurderer(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body);
        this.speed = 400;
        this.clientNetwork = clientNetwork;
        this.runningRightAnimation = MurdererAnimations.getRunningRightAnimation();
        this.runningLeftAnimation = MurdererAnimations.getRunningLeftAnimation();
        this.idleRightAnimation = MurdererAnimations.getIdleRightAnimation();
        this.idleLeftAnimation = MurdererAnimations.getIdleLeftAnimation();
        this.killingRightAnimation = MurdererAnimations.getKillingRightAnimation();
        this.killingLeftAnimation = MurdererAnimations.getKillingLeftAnimation();

        this.attackTime = 0f;
        this.stateTime = 0f;
    }

    @Override
    public void update() {
        x = body.getPosition().x * PPM;
        y = body.getPosition().y * PPM;
        if (isAttacking) {
            switch (direction) {
                case "right":
                    animationMovement = "swingRight";
                    clientNetwork.sendPlayerMovement(x, y, animationMovement);
                    break;
                case "left":
                    animationMovement = "swingLeft";
                    clientNetwork.sendPlayerMovement(x, y, animationMovement);
                    break;
            }
            checkIfSurvivorWasHit();
            isAttacking();
        } else if (isMoving.equals("yes")) {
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
        } else if (isMoving.equals("no")) {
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
    }

    @Override
    public void render(SpriteBatch batch) {
        stateTime += Gdx.graphics.getDeltaTime();
        x = body.getPosition().x * PPM - 48;
        y = body.getPosition().y * PPM - 20;

        switch (animationMovement) {
            case "runningRight":
                currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y);
                break;
            case "runningLeft":
                currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y);
                break;
            case "idleRight":
                currentSprite = idleRightAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y);
                break;
            case "idleLeft":
                currentSprite = idleLeftAnimation.getKeyFrame(stateTime, true);
                batch.draw(currentSprite, x, y);
                break;
            case "swingRight":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = killingRightAnimation.getKeyFrame(attackTime, false);
                batch.draw(currentSprite, x - 2, y - 7);
                break;
            case "swingLeft":
                attackTime += Gdx.graphics.getDeltaTime();
                currentSprite = killingLeftAnimation.getKeyFrame(attackTime, false);
                batch.draw(currentSprite, x + 9, y - 8);
                break;
        }
    }


    private void checkUserInput() {
        velX = 0;
        velY = 0;
        if (!isAttacking) {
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
            if (Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
                direction = lastDirection;
                isAttacking = true;
            }
            if (!Gdx.input.isKeyPressed(Input.Keys.ANY_KEY)) {
                isMoving = "no";
            }
        }

        body.setLinearVelocity(velX * speed * Gdx.graphics.getDeltaTime(),
                velY * speed * Gdx.graphics.getDeltaTime());
    }

    private void isAttacking() {
        if (killingRightAnimation.isAnimationFinished(attackTime)
                || killingLeftAnimation.isAnimationFinished(attackTime)) {
            attackTime = 0;
            isAttacking = false;
            isMoving = "no";
        }
    }

    private void checkIfSurvivorWasHit() {
        Vector2 murdererCenter = new Vector2(x, y);
        for (OtherPlayer otherPlayer : clientNetwork.getListOfOtherPlayers()) {
            Vector2 otherPlayerCenter = new Vector2(otherPlayer.getX(), otherPlayer.getY());
            if (direction.equals("left") && murdererCenter.x > otherPlayerCenter.x && murdererCenter.dst(otherPlayerCenter) < 34) {
                clientNetwork.killPlayer(otherPlayer);
            } else if (direction.equals("right") && murdererCenter.x < otherPlayerCenter.x && murdererCenter.dst(otherPlayerCenter) < 34) {
                clientNetwork.killPlayer(otherPlayer);
            }
        }
    }
}
