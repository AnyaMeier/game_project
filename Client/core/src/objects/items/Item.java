package objects.items;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.*;
import screens.GameScreen;

import static helper.Constants.PPM;

public abstract class Item extends Sprite {

    protected GameScreen gameScreen;
    protected Texture texture;
    protected World world;
    protected boolean pickedUp;
    protected boolean toPickUp;
    protected Body body;

    public Item(GameScreen gameScreen, float x, float y) {
        this.gameScreen = gameScreen;
        this.world = gameScreen.getWorld();
        setPosition(x, y);
        setBounds(getX(), getY(), 16 / PPM, 16 / PPM);
        defineItem();
        this.pickedUp = false;
        this.toPickUp = false;
    }

    public abstract void defineItem();

    public void pickUp() {
        toPickUp = true;
    }

    public void update(float dt) {
        if (toPickUp  && !pickedUp) {
            world.destroyBody(body);
            pickedUp = true;
        }
    }

    public void draw(SpriteBatch batch) {
        if (!pickedUp) {
            batch.draw(texture, getX(), getY());
        }
    }
}
