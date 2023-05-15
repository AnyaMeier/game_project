package screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;
import network.NetworkMain;
import sound.Sound;

public class MenuScreen implements Screen {
    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;

    private Sound sound;

    public MenuScreen(MyGdxGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        viewport = new FitViewport(1920, 1080, camera);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        stage = new Stage(viewport, game.getBatch());

        textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
        sound = Sound.getInstance();
        sound.playMenuMusic();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);

        Table menuTable = new Table();
        // NEED A BACKGROUND PIC, rn there is a test one
        menuTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        menuTable.setFillParent(true);

        TextButton startButton = new TextButton("Start", skin);
        TextButton optionsButton = new TextButton("Options", skin);
        TextButton exitButton = new TextButton("Exit", skin);

        Label title = new Label("Spooky game", skin);

        startButton.getLabel().setFontScale(2F, 2F);
        exitButton.getLabel().setFontScale(2F, 2F);
        optionsButton.getLabel().setFontScale(2F, 2F);
        title.setFontScale(4F, 4F);

        // Add all button listeners later
        startButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setClientNetwork(new NetworkMain(game));
                game.getClientNetwork().requestClientId();
//                LobbyScreen lobbyScreen = new LobbyScreen(game);
                // Lobby screen is set
//                if (game.getClientNetwork().getClientId() != 0) {
//                    ((Game) Gdx.app.getApplicationListener()).setScreen(lobbyScreen);
//                }
            }
        });

        optionsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                OptionsScreen optionsScreen = new OptionsScreen(game);
                game.setScreen(optionsScreen);
            }
        });

        exitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // Exit the game
                Gdx.app.exit();
            }
        });

        menuTable.add(title).width(title.getWidth()).height(title.getHeight()).pad(0, 100, 600, 600);
        menuTable.row();
        menuTable.add(startButton).width(startButton.getWidth() * 0.3F).height(startButton.getHeight() * 0.3F).padTop(-600);
        menuTable.row();
        menuTable.add(optionsButton).width(optionsButton.getWidth() * 0.3F).height(optionsButton.getHeight() * 0.3F).padTop(-500);
        menuTable.row();
        menuTable.add(exitButton).width(exitButton.getWidth() * 0.3F).height(exitButton.getHeight() * 0.3F).padTop(-400);

        stage.addActor(menuTable);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(.1f, .12f, .16f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();
        // Lobby screen is set
        if (game.getClientNetwork() != null && game.getClientNetwork().getClientId() != 0) {
            LobbyScreen lobbyScreen = new LobbyScreen(game);
            ((Game) Gdx.app.getApplicationListener()).setScreen(lobbyScreen);
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, (int) (width * ((float) height / (float) width)));
//        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
//        camera.update();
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

    @Override
    public void dispose() {
        skin.dispose();
        textureAtlas.dispose();
        stage.dispose();
    }
}
