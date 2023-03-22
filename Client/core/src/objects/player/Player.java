package objects.player;

import Network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.esotericsoftware.kryonet.Client;
import objects.GameEntity;

import static helper.Constants.PPM;

public class Player extends GameEntity {

    private Sprite sprite = new Sprite();
    Texture sprites;
    private static final int FRAME_COLS = 8, FRAME_ROWS = 1;
    public String direction = "right";
    public String lastDirection = direction;
    SpriteBatch spriteBatch;
    Animation<TextureRegion> runningRightAnimation;
    Animation<TextureRegion> runningLeftAnimation;
    Animation<TextureRegion> idleAnimation;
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
        // Creating sprites, will have to move to a different class in the future.
        // Also, it was all taken from LibGDX documentation.
        sprites = new Texture(Gdx.files.internal("Images/running_frames.png"));

        TextureRegion[][] textureRegions = TextureRegion.split(sprites,
                sprites.getWidth() / FRAME_COLS,
                sprites.getHeight() / FRAME_ROWS);

        TextureRegion[] runningSprites = new TextureRegion[FRAME_COLS];
        int index = 0;
        for (int i = 0; i < FRAME_COLS; i++) {
            runningSprites[index++] = textureRegions[0][i];
        }

        runningRightAnimation = new Animation<TextureRegion>(0.1f, runningSprites);

        spriteBatch = new SpriteBatch();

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
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stateTime += Gdx.graphics.getDeltaTime();

        x = body.getPosition().x * PPM - 19;
        y = body.getPosition().y * PPM - 19;

        currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);

//        batch.begin();
        batch.draw(currentSprite, x, y);
//        batch.end();
//
//        switch (direction) {
//            case "right":
//                TextureRegion currentSprite = runningRightAnimation.getKeyFrame(stateTime, true);
//                break;
//            case "left":
//                TextureRegion currentSprite = runningLeftAnimation.getKeyFrame(stateTime, true);
//        }
//
//        sprite.setSize(40, 40);
//        sprite.setPosition(x, y);
//        sprite.draw(batch);
    }

    private void checkUserInput() {
        velX = 0;
        velY = 0;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            direction = lastDirection;
            velX = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            direction = "left";
            lastDirection = direction;
            velX = -1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            direction = lastDirection;
            velY = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            direction = "right";
            lastDirection = direction;
            velY = -1;
        }

        body.setLinearVelocity(velX * speed * Gdx.graphics.getDeltaTime(),
                velY * speed * Gdx.graphics.getDeltaTime());
    }
}
