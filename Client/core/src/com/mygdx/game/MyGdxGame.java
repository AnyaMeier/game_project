package com.mygdx.game;

import animations.KillingAnimations;
import animations.MovingAnimations;
import animations.MurdererMovementAnimations;
import network.NetworkMain;
import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import screens.MenuScreen;

public class MyGdxGame extends Game {

    private NetworkMain clientNetwork;
    private SpriteBatch batch;
    public static final int width = 1440;
    public static final int height = 900;

    @Override
    public void create() {
        this.batch = new SpriteBatch();
        // Initialize moving animations
        MovingAnimations.createRunningAnimations();
        KillingAnimations.createKillingAnimations();
        MurdererMovementAnimations.createRunningAnimations();
        setScreen(new MenuScreen(this));
    }

    public NetworkMain getClientNetwork() {
        return clientNetwork;
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public void setClientNetwork(NetworkMain clientNetwork) {
        this.clientNetwork = clientNetwork;
    }
}


