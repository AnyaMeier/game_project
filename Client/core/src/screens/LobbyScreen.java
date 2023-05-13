package screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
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
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;
import sound.Sound;

import java.util.ArrayList;
import java.util.List;

public class LobbyScreen implements Screen {
    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;
    private Table buttonTable;
    private Table playerTable;
    private Table titleTable;

    private Table counterTable;
    int playersReady = 0;

    private List<Integer> players;

    private Label playerCounterLabel;

    private Sound sound;

    public LobbyScreen(MyGdxGame game) {
        this.game = game;
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(1920, 1080, camera);
        this.camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        this.stage = new Stage(viewport, game.getBatch());

        this.textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        this.skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
        this.buttonTable = new Table();
        this.playerTable = new Table();
        this.titleTable = new Table();
        this.counterTable = new Table();

        this.players = new ArrayList<>();

        this.sound = Sound.getInstance();
    }

    @Override
    public void show() {
        viewport.apply();
        camera.update();
        Gdx.input.setInputProcessor(stage);

        Label title = new Label("Lobby", skin);
        title.setFontScale(4F, 4F);
        this.playerCounterLabel = new Label("Players ready: " + playersReady + "/4", skin);
        playerCounterLabel.setFontScale(2F, 2F);

        titleTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        titleTable.setFillParent(true);
        counterTable.setFillParent(true);
        playerTable.setFillParent(true);
        buttonTable.setFillParent(true);


        TextButton readyGameButton = new TextButton("Ready", skin);
        TextButton goBackButton = new TextButton("Back", skin);

        readyGameButton.getLabel().setFontScale(2F, 2F);
        goBackButton.getLabel().setFontScale(2F, 2F);

        readyGameButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
//                GameScreen gameScreen = new GameScreen(game);
                if (game.getClientNetwork().getClientId() != 0) {
                    game.getClientNetwork().sendPlayerReadyStatus(!readyGameButton.isDisabled());
                    readyGameButton.setDisabled(!readyGameButton.isDisabled());
//                    ((Game) Gdx.app.getApplicationListener()).setScreen(gameScreen);
                }
            }
        });
        goBackButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen menuScreen = new MenuScreen(game);
                game.getClientNetwork().disconnectPlayer();
                ((Game) Gdx.app.getApplicationListener()).setScreen(menuScreen);
            }
        });

        titleTable.setWidth(stage.getWidth());
        titleTable.align(Align.center | Align.top);

        titleTable.add(title);
        titleTable.row();
        titleTable.pad(90);


        counterTable.add(playerCounterLabel);
        counterTable.row();
        counterTable.align(Align.center | Align.top);
        counterTable.pad(200);


        buttonTable.setWidth(stage.getWidth());
        buttonTable.align(Align.center | Align.bottom);
        buttonTable.pad(100);

        buttonTable.add(readyGameButton);
        buttonTable.row();

        buttonTable.add(goBackButton);
        buttonTable.row();

        playerTable.setWidth(stage.getWidth());
        playerTable.align(Align.center | Align.top);
        playerTable.pad(300, 0, 0, 0);

        stage.addActor(titleTable);
        stage.addActor(counterTable);
        stage.addActor(playerTable);
        stage.addActor(buttonTable);
    }

    private void updatePlayers() {
        players = game.getClientNetwork().getPlayersInLobby();
        playersReady = game.getClientNetwork().getPlayersReady();
    }

    private Label makePlayerLabel(int id) {
        Label playerIdLabel = new Label("Player id: " + id, skin);
        playerIdLabel.setFontScale(2F, 2F);
        return playerIdLabel;
    }

    private void updateTables() {
        updatePlayers();
        // Get player id onto lobby screen
        if (!players.isEmpty()) {
            playerTable.clear();
            for (Integer id : players) {
                Label playerlabel = makePlayerLabel(id);
                playerTable.add(playerlabel);
                playerTable.row();
            }
        }
        counterTable.clear();
        this.playerCounterLabel.setText("Players ready: " + playersReady + "/4");
        counterTable.add(playerCounterLabel);
        counterTable.row();
    }


    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(.1f, .12f, .16f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act();
        stage.draw();
        updateTables();
        if (game.getClientNetwork().isGameCanBeStarted()) {
            sound.stopMenuMusic();
            GameScreen gameScreen = new GameScreen(game);
            game.setScreen(gameScreen);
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
