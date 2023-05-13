package objects.items;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.*;
import screens.GameScreen;

public class Candle {

    private GameScreen gameScreen;
    private Texture texture;
    private float x, y;
    private World world;
    private boolean pickedUp;
    private boolean toPickUp;
    private static int nextID = 0;
    private int id;

    public Candle(GameScreen gameScreen, float x, float y) {
        this.gameScreen = gameScreen;
        this.world = gameScreen.getWorld();
        this.x = x;
        this.y = y;
        this.pickedUp = false;
        this.toPickUp = false;
        this.id = getAndIncrementNextID();
        texture = new Texture(Gdx.files.internal("Images/item.png"));
    }

    private static int getAndIncrementNextID() {
        return nextID++;
    }

    public void update() {
        if (toPickUp  && !pickedUp) {
            pickedUp = true;
        }
    }

    public void draw(SpriteBatch batch) {
        if (!pickedUp) {
            batch.draw(texture, x - 16, y - 16, 28, 28);
        }
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setToPickUp(boolean toPickUp) {
        this.toPickUp = toPickUp;
    }

    public int getCandleId() {
        return id;
    }
}
