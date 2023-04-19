package screens;

import animations.MovingAnimations;
import com.badlogic.gdx.*;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import network.NetworkMain;
import box2dLight.PointLight;
import box2dLight.RayHandler;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.MyGdxGame;
import helper.TiledMapHelper;
import objects.player.OtherPlayer;
import objects.player.Player;

import static helper.Constants.PPM;

public class GameScreen implements Screen {

    private final MyGdxGame game;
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

    // Ray handler and point light for lights.
    private RayHandler rayHandler;
    private PointLight spriteLight;

    // HUD
    private Hud hud;
    private Viewport viewport;

    public GameScreen(MyGdxGame game) {
        this.game = game;
        this.clientNetwork = game.getClientNetwork();
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.viewport = new ExtendViewport(350, 350, camera);
        this.batch = game.getBatch();
        this.img = new Texture("Images/test_sprite_panda_no_bg.png");
        this.world = new World(new Vector2(0, 0), false);
        this.box2DDebugRenderer = new Box2DDebugRenderer();

        this.tiledMapHelper = new TiledMapHelper(this, clientNetwork);
        this.orthogonalTiledMapRenderer = tiledMapHelper.setupMap();

        // Lights
        rayHandler = new RayHandler(world);
        rayHandler.setAmbientLight(0f);
        rayHandler.useDiffuseLight(true);

        spriteLight = new PointLight(rayHandler, 50, Color.WHITE, 6, 0, 0);
        spriteLight.setSoftnessLength(5f);
        spriteLight.attachToBody(player.getBody());

        // HUD
        this.hud = new Hud(batch);

        // extra
        // this.viewport = new FitViewport(512, 512);
    }

    private void update() {
        world.step(1 / 60f, 6, 2);

        // Lights
        rayHandler.update();

        cameraUpdate();

        // Lights
        batch.setProjectionMatrix(viewport.getCamera().combined);
        rayHandler.setCombinedMatrix(camera.combined.cpy().scl(PPM));

        orthogonalTiledMapRenderer.setView(camera);
        player.update();

        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }

        // HUD
        hud.update(Gdx.graphics.getDeltaTime());
    }

    private void cameraUpdate() {
        Vector3 position = camera.position;
        position.x = Math.round(player.getBody().getPosition().x * PPM * 10) / 10f;
        position.y = Math.round(player.getBody().getPosition().y * PPM * 10) / 10f;
        camera.position.set(position);
        camera.update();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        this.update();

        viewport.apply();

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
        int[] floorLayer = {0, 1, 2, 3};
        int[] playerLayer = {4};
        int[] upperLayers = {5, 6, 7, 8, 9, 10};
        orthogonalTiledMapRenderer.render(floorLayer);
        orthogonalTiledMapRenderer.render(playerLayer);
        // render all the objects
        batch.begin();
        // render other players
        if (!clientNetwork.getListOfOtherPlayers().isEmpty()) {
            for (OtherPlayer otherPlayer : clientNetwork.getListOfOtherPlayers()) {
                otherPlayer.render(batch);
            }
        }
        // render client player
        player.render(batch);
        batch.end();
        orthogonalTiledMapRenderer.render(upperLayers);
        // Lights
        rayHandler.render();
        // For debugging hitboxes
        // box2DDebugRenderer.render(world, camera.combined.scl(PPM));

        // HUD
        batch.setProjectionMatrix(hud.stage.getCamera().combined);
        hud.stage.draw();

        if (hud.isTimeUp()) {
            game.setScreen(new TimeOutEndingScreen(game));
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, (int) (width * ((float) height / (float) width)));
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    public World getWorld() {
        return world;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    @Override
    public void dispose() {
        // Lights
        rayHandler.dispose();
        batch.dispose();
        hud.dispose();
    }
}
