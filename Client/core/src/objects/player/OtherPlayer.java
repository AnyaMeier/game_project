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

public class OtherPlayer {

    protected float x, y;
    private Texture img;

    private Sprite sprite = new Sprite(img);
    public OtherPlayer(Texture img, float x, float y) {
        //this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    public void render(SpriteBatch batch) {
        x = x - 19;
        y = y - 19;
        /*
        sprite.setSize(40, 40);
        sprite.setPosition(x, y);
        sprite.draw(batch);
         */
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }
}
