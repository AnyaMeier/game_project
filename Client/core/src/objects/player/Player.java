package objects.player;

import Network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Body;
import com.esotericsoftware.kryonet.Client;
import objects.GameEntity;

import static helper.Constants.PPM;

public class Player extends GameEntity {

    private Sprite sprite = new Sprite(new Texture("Images/test_sprite_panda_no_bg.png"));

    private NetworkMain clientNetwork;
    public Player(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body);
        this.speed = 400;
        this.clientNetwork = clientNetwork;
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
        x = body.getPosition().x * PPM - 19;
        y = body.getPosition().y * PPM - 19;
        sprite.setSize(40, 40);
        sprite.setPosition(x, y);
        sprite.draw(batch);
    }

    private void checkUserInput() {
        velX = 0;
        velY = 0;
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            velX = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            velX = -1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            velY = 1;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            velY = -1;
        }

        body.setLinearVelocity(velX * speed * Gdx.graphics.getDeltaTime(),
                velY * speed * Gdx.graphics.getDeltaTime());
    }
}
