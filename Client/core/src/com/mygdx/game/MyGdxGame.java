package com.mygdx.game;

import Network.NetworkMain;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.esotericsoftware.kryonet.Client;
import sun.security.mscapi.CPublicKey;

public class MyGdxGame extends Game {

    public static MyGdxGame INSTANCE;
    private int widthScreen, heightScreen;
    private OrthographicCamera orthographicCamera;

    private SpriteBatch batch;
    private Texture img;

    public MyGdxGame() {
        INSTANCE = this;
    }


    @Override
    public void create() {
        this.widthScreen = Gdx.graphics.getWidth();
        this.heightScreen = Gdx.graphics.getHeight();
        this.orthographicCamera = new OrthographicCamera();
        this.orthographicCamera.setToOrtho(false, widthScreen, heightScreen);
        this.batch = new SpriteBatch();
        this.img = new Texture("Images/test_sprite_panda_no_bg.png");
        NetworkMain clientNetwork = new NetworkMain(img);
        GameScreen gameScreen = new GameScreen(orthographicCamera, clientNetwork, batch, img);
        // Screen is set when connection is confirmed
        if (clientNetwork.getClientId() != 0)
            setScreen(gameScreen);
    }
}
