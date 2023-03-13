package objects.murderer;

import Network.NetworkMain;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.Body;
import objects.player.Player;

import static helper.Constants.PPM;
public class Murderer extends Player {

    public Murderer(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body, clientNetwork);
        this.speed = 400;
    }
}
