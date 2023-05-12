package com.mygdx.game;

import animations.SurvivorAnimations;
import animations.MurdererAnimations;
import network.NetworkMain;
import com.badlogic.gdx.*;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import screens.MenuScreen;
import sound.Sound;

public class MyGdxGame extends Game {

    private NetworkMain clientNetwork;

    private Sound sound;
    private SpriteBatch batch;
    public static final int width = 1440;
    public static final int height = 900;

    @Override
    public void create() {
        this.batch = new SpriteBatch();
        this.sound = new Sound();
        // Initialize moving animations
        SurvivorAnimations.createRunningAnimations();
        MurdererAnimations.createRunningAnimations();
        setScreen(new MenuScreen(this));
    }

    public NetworkMain getClientNetwork() {
        return clientNetwork;
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public Sound getSound() {
        return sound;
    }

    public void setClientNetwork(NetworkMain clientNetwork) {
        this.clientNetwork = clientNetwork;
    }
}


