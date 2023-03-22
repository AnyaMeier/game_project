package objects.player;

import Network.NetworkMain;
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

    Texture runningRightFrames;
    Texture runningLeftFrames;
    Texture idleRightFrames;
    Texture idleLeftFrames;
    private static final int RUN_FRAME_COLS = 8, IDLE_FRAME_COLS = 2, FRAME_ROWS = 1;
    private String direction = "right";
    private String lastDirection = "right";
    private String isMoving = "no";
    SpriteBatch spriteBatch;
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
        createRunningAnimations();
    }

    private void createRunningAnimations() {
        // Creating frames, will have to move to a different class in the future.
        // Also, it was all taken from LibGDX documentation.
        runningRightFrames = new Texture(Gdx.files.internal("Images/running_right_frames.png"));
        runningLeftFrames = new Texture(Gdx.files.internal("Images/running_left_frames.png"));
        idleRightFrames = new Texture(Gdx.files.internal("Images/idle_right_frames.png"));
        idleLeftFrames = new Texture(Gdx.files.internal("Images/idle_left_frames.png"));

        TextureRegion[][] runningRightTR = TextureRegion.split(runningRightFrames,
                runningRightFrames.getWidth() / RUN_FRAME_COLS,
                runningRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] runningLeftTR = TextureRegion.split(runningLeftFrames,
                runningLeftFrames.getWidth() / RUN_FRAME_COLS,
                runningLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleRightTR = TextureRegion.split(idleRightFrames,
                idleRightFrames.getWidth() / IDLE_FRAME_COLS,
                idleRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleLeftTR = TextureRegion.split(idleLeftFrames,
                idleLeftFrames.getWidth() / IDLE_FRAME_COLS,
                idleLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[] runningRightSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] runningLeftSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] idleRightSprites = new TextureRegion[IDLE_FRAME_COLS];
        TextureRegion[] idleLeftSprites = new TextureRegion[IDLE_FRAME_COLS];
        int runRightIndex = 0;
        int runLeftIndex = 0;
        for (int i = 0; i < RUN_FRAME_COLS; i++) {
            runningRightSprites[runRightIndex++] = runningRightTR[0][i];
            runningLeftSprites[runLeftIndex++] = runningLeftTR[0][i];
        }
        int idleRightIndex = 0;
        int idleLeftIndex = 0;
        for (int i = 0; i < IDLE_FRAME_COLS; i++) {
            idleRightSprites[idleRightIndex++] = idleRightTR[0][i];
            idleLeftSprites[idleLeftIndex++] = idleLeftTR[0][i];
        }

        runningRightAnimation = new Animation<TextureRegion>(0.1f, runningRightSprites);
        runningLeftAnimation = new Animation<TextureRegion>(0.1f, runningLeftSprites);
        idleRightAnimation = new Animation<TextureRegion>(0.1f, idleRightSprites);
        idleLeftAnimation = new Animation<TextureRegion>(0.1f, idleLeftSprites);

        stateTime = 0f;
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
