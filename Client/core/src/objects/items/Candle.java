package objects.items;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Candle {

    private Texture texture;
    private float x, y;
    private int id;
    private boolean pickedUp;
    private boolean toPickUp;

    public Candle(float x, float y, int id) {
        this.x = x;
        this.y = y;
        this.id = id;
        this.pickedUp = false;
        this.toPickUp = false;
        texture = new Texture(Gdx.files.internal("Images/item.png"));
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
