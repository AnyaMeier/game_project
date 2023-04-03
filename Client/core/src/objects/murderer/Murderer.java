package objects.murderer;

import network.NetworkMain;
import com.badlogic.gdx.physics.box2d.Body;
import objects.player.Player;

public class Murderer extends Player {

    public Murderer(float width, float height, Body body, NetworkMain clientNetwork) {
        super(width, height, body, clientNetwork);
        this.speed = 400;
    }
}
