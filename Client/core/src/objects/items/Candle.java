package objects.items;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import screens.GameScreen;

import static helper.Constants.PPM;

public class Candle extends Item {

    public Candle(GameScreen gameScreen, float x, float y) {
        super(gameScreen, x, y);
        texture = new Texture(Gdx.files.internal("Images/item.png"));
        setRegion(texture);
    }

    @Override
    public void defineItem() {
        BodyDef bdef = new BodyDef();
        bdef.position.set(getX(), getY());
        bdef.type = BodyDef.BodyType.StaticBody;
        body = world.createBody(bdef);

        FixtureDef fdef = new FixtureDef();
        CircleShape shape = new CircleShape();
        shape.setRadius(6 / PPM);

        fdef.shape = shape;
        body.createFixture(fdef).setUserData(this);
    }

    @Override
    public void update(float dt) {
        super.update(dt);
        setCenter(body.getPosition().x, body.getPosition().y);
    }
}
