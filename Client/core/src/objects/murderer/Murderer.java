package objects.murderer;

import com.badlogic.gdx.physics.box2d.Body;
import objects.player.Player;

import static helper.Constants.PPM;
public class Murderer extends Player {

    public Murderer(float width, float height, Body body) {
        super(width, height, body);
        this.speed = 400;
    }
}
