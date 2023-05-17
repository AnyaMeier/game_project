package screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import network.NetworkMain;
import box2dLight.PointLight;
import box2dLight.RayHandler;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.mygdx.game.MyGdxGame;
import helper.TiledMapHelper;
import objects.client_player.ClientMurderer;
import objects.client_player.ClientPlayer;
import objects.client_player.ClientSurvivor;
import objects.items.Candle;
import objects.other_players.Ghost;
import objects.other_players.OtherMurderer;
import objects.other_players.OtherPlayer;
import objects.other_players.OtherSurvivor;
import sound.Sound;

import static helper.Constants.PPM;

public class GameScreen implements Screen {

    private final MyGdxGame game;
    private OrthographicCamera camera;
    private SpriteBatch batch;
    private World world;
    private Box2DDebugRenderer box2DDebugRenderer;
    // extra
    // FitViewport viewport;

    private OrthogonalTiledMapRenderer orthogonalTiledMapRenderer;
    private TiledMapHelper tiledMapHelper;

    // game objects
    private ClientPlayer clientPlayer;

    private NetworkMain clientNetwork;

    // Ray handler and point light for lights.
    private RayHandler rayHandler;
    private PointLight survivorLight;
    private PointLight murdererLight;


    // HUD
    private Hud hud;
    private Viewport viewport;

    // sounds
    private Sound sound;
    private com.badlogic.gdx.audio.Sound candleSound;
    private float gameTime;

    public GameScreen(MyGdxGame game) {
        this.game = game;
        this.clientNetwork = game.getClientNetwork();
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        this.viewport = new ExtendViewport(350, 350, camera);
        this.batch = game.getBatch();
        this.world = new World(new Vector2(0, 0), false);
        this.box2DDebugRenderer = new Box2DDebugRenderer();

        this.tiledMapHelper = new TiledMapHelper(this, clientNetwork);
        this.orthogonalTiledMapRenderer = tiledMapHelper.setupMap();

        // Lights
        rayHandler = new RayHandler(world);
        rayHandler.setAmbientLight(0f);
        rayHandler.useDiffuseLight(true);

        if (clientPlayer instanceof ClientSurvivor) {
            survivorLight = new PointLight(rayHandler, 50, Color.WHITE, 6, 0, 0);
            survivorLight.setSoftnessLength(5f);
            survivorLight.attachToBody(clientPlayer.getBody());
        }

        if (clientPlayer instanceof ClientMurderer) {
            murdererLight = new PointLight(rayHandler, 50, Color.WHITE, 10, 0, 0);
            murdererLight.setSoftnessLength(5f);
            murdererLight.attachToBody(clientPlayer.getBody());
        }

        // HUD
        this.hud = new Hud(game, this);

        // sound
        this.sound = Sound.getInstance();
        this.candleSound = sound.getCandleSound();
        sound.playGameMusic();

        this.gameTime = 0;
    }

    private void update() {
        otherPlayersSound();

        world.step(1 / 60f, 6, 2);

        // Lights
        rayHandler.update();

        cameraUpdate();

        // Lights
        batch.setProjectionMatrix(viewport.getCamera().combined);
        rayHandler.setCombinedMatrix(camera.combined.cpy().scl(PPM));

        orthogonalTiledMapRenderer.setView(camera);
        clientPlayer.update();

        // Items
        for (Candle candle : clientNetwork.getInGameCandlesList()) {
            candle.update();
            if (clientPlayer instanceof ClientSurvivor) {
                checkCandleCollision(candle);
            }
        }

        hud.update(Gdx.graphics.getDeltaTime());

        if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }

    private void checkCandleCollision(Candle candle) {
        Vector2 clientPlayerVector = new Vector2(clientPlayer.getX(), clientPlayer.getY());
        Vector2 itemVector = new Vector2(candle.getX(), candle.getY());
        float distance = clientPlayerVector.dst(itemVector);
        if (distance < 15) {
            candle.setToPickUp(true);
            long candleSoundID = candleSound.loop();
            candleSound.setLooping(candleSoundID, false);
            candleSound.setVolume(candleSoundID, sound.getVolumePercentage());
            clientNetwork.pickUpCandle(candle.getCandleId());
        }
    }

    private void otherPlayersSound() {
        if (!clientNetwork.getListOfOtherPlayers().isEmpty()) {
            Vector2 clientVector = new Vector2(clientPlayer.getX(), clientPlayer.getY());
            for (OtherPlayer otherPlayer : clientNetwork.getListOfOtherPlayers()) {
                Vector2 otherPlayerVector = new Vector2(otherPlayer.getX(), otherPlayer.getY());
                float distance = clientVector.dst(otherPlayerVector);
                if (distance <= 500 && otherPlayer instanceof OtherSurvivor) {
                    float volume = ((-1f / 500f) * distance + 1);
                    ((OtherSurvivor) otherPlayer).sound(volume);
                } else if (distance <= 800 && otherPlayer instanceof OtherMurderer) {
                    float volume = ((-1f / 800f) * distance + 1);
                    ((OtherMurderer) otherPlayer).sound(volume);
                } else if (distance <= 800 && otherPlayer instanceof Ghost) {
                    float volume = ((-1f / 800f) * distance + 1);
                    ((Ghost) otherPlayer).sound(volume);
                }
            }
        }
    }

    public NetworkMain getClientNetwork() {
        return clientNetwork;
    }

    private void cameraUpdate() {
        Vector3 position = camera.position;
        position.x = Math.round(clientPlayer.getBody().getPosition().x * PPM * 10) / 10f;
        position.y = Math.round(clientPlayer.getBody().getPosition().y * PPM * 10) / 10f;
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

        int[] floorLayer = {0, 1, 2, 3};
        int[] playerLayer = {4};
        int[] upperLayers = {5, 6, 7, 8, 9, 10};
        orthogonalTiledMapRenderer.render(floorLayer);
        orthogonalTiledMapRenderer.render(playerLayer);

        gameTime += delta;

        // render all the objects
        batch.begin();

        // Items
        if (clientPlayer instanceof ClientSurvivor) {
            for (Candle candle : clientNetwork.getInGameCandlesList()) {
                candle.draw(batch);
            }
        }

        // render other players
        if (!clientNetwork.getListOfOtherPlayers().isEmpty()) {
            for (OtherPlayer otherPlayer : clientNetwork.getListOfOtherPlayers()) {
                otherPlayer.render(batch);
            }
        }

        // render client player
        clientPlayer.render(batch);

        batch.end();

        orthogonalTiledMapRenderer.render(upperLayers);

        // Lights
        rayHandler.render();
        // For debugging hitboxes
        box2DDebugRenderer.render(world, camera.combined.scl(PPM));

        // HUD
        batch.setProjectionMatrix(hud.stage.getCamera().combined);
        hud.stage.draw();

        if (clientNetwork.getInGameCandlesList().isEmpty()) {
            sound.stopGameMusic();
            if (clientPlayer instanceof ClientMurderer) {
                ((ClientMurderer) clientPlayer).getRunningSound().stop(((ClientMurderer) clientPlayer).getRunningSoundId());
            } else if (clientPlayer instanceof ClientSurvivor) {
                ((ClientSurvivor) clientPlayer).getRunningSound().stop(((ClientSurvivor) clientPlayer).getRunningSoundId());
            }
            game.setScreen(new SurvivorVictoryScreen(game));
        } else if (clientNetwork.getListOfOtherPlayers().isEmpty() && gameTime > 2) {
            if (clientPlayer instanceof ClientMurderer) {
                sound.stopGameMusic();
                ((ClientMurderer) clientPlayer).getRunningSound().stop(((ClientMurderer) clientPlayer).getRunningSoundId());
                game.setScreen(new MurdererVictoryScreen(game));
            }
        } else if (hud.isTimeUp() || !clientPlayer.isAlive()) {
            sound.stopGameMusic();
            if (clientPlayer instanceof ClientMurderer) {
                ((ClientMurderer) clientPlayer).getRunningSound().stop(((ClientMurderer) clientPlayer).getRunningSoundId());
            } else if (clientPlayer instanceof ClientSurvivor) {
                ((ClientSurvivor) clientPlayer).getRunningSound().stop(((ClientSurvivor) clientPlayer).getRunningSoundId());
            }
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

    public void setPlayer(ClientPlayer clientSurvivor) {
        this.clientPlayer = clientSurvivor;
    }

    @Override
    public void dispose() {
        // Lights
        rayHandler.dispose();
        batch.dispose();
        hud.dispose();
    }
}
