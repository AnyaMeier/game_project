package com.mygdx.game;

import Network.NetworkMain;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import helper.TiledMapHelper;
import objects.player.OtherPlayer;
import objects.player.Player;

import java.util.HashMap;

import static helper.Constants.PPM;

public class GameScreen extends ScreenAdapter {
    private OrthographicCamera camera;
    private SpriteBatch batch;
    private Texture img;
    private World world;
    private Box2DDebugRenderer box2DDebugRenderer;
    // extra
    // FitViewport viewport;

    private OrthogonalTiledMapRenderer orthogonalTiledMapRenderer;
    private TiledMapHelper tiledMapHelper;

    // game objects
    private Player player;

    private NetworkMain clientNetwork;


    public GameScreen(NetworkMain clientNetwork, SpriteBatch batch, Texture img) {
        this.clientNetwork = clientNetwork;
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.batch = batch;
        this.img = img;
        this.world = new World(new Vector2(0, 0), false);
        this.box2DDebugRenderer = new Box2DDebugRenderer();

        this.tiledMapHelper = new TiledMapHelper(this, clientNetwork);
        this.orthogonalTiledMapRenderer = tiledMapHelper.setupMap();

        // extra
        // this.viewport = new FitViewport(512, 512);
    }

    private void update() {
        world.step(1 / 60f, 6, 2);
        cameraUpdate();

        batch.setProjectionMatrix(camera.combined);
        orthogonalTiledMapRenderer.setView(camera);
        player.update();

        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }

    private void cameraUpdate() {
        Vector3 position = camera.position;
        position.x = Math.round(player.getBody().getPosition().x * PPM * 10) / 10f;
        position.y = Math.round(player.getBody().getPosition().y * PPM * 10) / 10f;
        camera.position.set(position);
        camera.update();
    }

    @Override
    public void render(float delta) {
        this.update();

        Gdx.gl.glClearColor((float) 0.5, (float) 0.5, (float) 0.5, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // makes screen move with player
        // correct speed can be set later

        // if (Gdx.input.isKeyPressed(Input.Keys.D)) {
        //     viewport.getCamera().translate(20, 0, 0);
        // }
        // if (Gdx.input.isKeyPressed(Input.Keys.A)) {
        //     viewport.getCamera().translate(-20, 0, 0);
        // }
        // if (Gdx.input.isKeyPressed(Input.Keys.W)) {
        //     viewport.getCamera().translate(0, 20, 0);
        // }
        // if (Gdx.input.isKeyPressed(Input.Keys.S)) {
        //     viewport.getCamera().translate(0, -20, 0);
        // }
        // viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        // float deltaTime = Gdx.graphics.getDeltaTime();
        int[] floorLayer = {0, 1};
        int[] playerLayer = {2};
        int[] upperLayers = {3, 4, 5, 6, 7, 8};
        orthogonalTiledMapRenderer.render(floorLayer);
        orthogonalTiledMapRenderer.render(playerLayer);
        // render all the objects
        batch.begin();
        // render client player
        player.render(batch);
        // render other players
        if (!clientNetwork.getListOfOtherPlayers().isEmpty()) {
            for (OtherPlayer otherPlayer : clientNetwork.getListOfOtherPlayers()) {
                batch.draw(img, otherPlayer.getX() - 19, otherPlayer.getY() -19,
                        40, 40);
            }
        }
        batch.end();
        orthogonalTiledMapRenderer.render(upperLayers);

        // For debugging hitboxes
        // box2DDebugRenderer.render(world, camera.combined.scl(PPM));
    }

    public World getWorld() {
        return world;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    @Override
    public void dispose() {
        super.dispose();
    }
}
