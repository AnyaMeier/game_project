package com.mygdx.game;

import animations.GhostAnimations;
import animations.SurvivorAnimations;
import animations.MurdererAnimations;
import network.NetworkMain;
import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import screens.MenuScreen;
import sound.Sound;

public class MyGdxGame extends Game {

    private NetworkMain clientNetwork;

    private SpriteBatch batch;
    public static final int width = 1440;
    public static final int height = 900;

    @Override
    public void create() {
        this.batch = new SpriteBatch();
        // Initialize moving animations
        SurvivorAnimations.createRunningAnimations();
        MurdererAnimations.createRunningAnimations();
        GhostAnimations.createRunningAnimations();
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


