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
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;

import java.util.List;
import java.util.Set;

public class LobbyScreen implements Screen {
    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;


    public LobbyScreen(MyGdxGame game) {
        this.game = game;

        camera = new OrthographicCamera();
        viewport = new StretchViewport(MyGdxGame.width, MyGdxGame.height, camera);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        stage = new Stage(viewport, game.getBatch());

        textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);

        Label title = new Label("Lobby", skin);
        title.setFontScale(4F, 4F);

        Table playersTable = new Table();
        playersTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        playersTable.setFillParent(true);

        Table buttonTable = new Table();
        buttonTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        buttonTable.setFillParent(true);

        TextButton startGameButton = new TextButton("Start", skin);
        TextButton goBackButton = new TextButton("Back", skin);

        startGameButton.getLabel().setFontScale(2F, 2F);
        goBackButton.getLabel().setFontScale(2F, 2F);

        startGameButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                GameScreen gameScreen = new GameScreen(game);
                if (game.getClientNetwork().getClientId() != 0) {
                    ((Game) Gdx.app.getApplicationListener()).setScreen(gameScreen);
                }
            }
        });
        goBackButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen menuScreen = new MenuScreen(game);
                if (game.getClientNetwork().getClientId() != 0) {
                    ((Game) Gdx.app.getApplicationListener()).setScreen(menuScreen);
                }
            }
        });

        playersTable.add(title).width(title.getWidth()).height(title.getHeight()).pad(0, 100, 600, 600);
        playersTable.row();

        List<Integer> players = game.getClientNetwork().getPlayersInLobby();
        // Get player id onto lobby screen
        if (!players.isEmpty()) {
            playersTable.clear();
            for (Integer id : players) {
                Label playerlabel = makePlayerLabel(id);
                playersTable.add(playerlabel).width(playerlabel.getWidth() * 0.3F).height(playerlabel.getHeight() * 0.3F).padTop(-400);
                playersTable.row();
            }
        }

        playersTable.add(startGameButton).width(startGameButton.getWidth() * 0.3F).height(startGameButton.getHeight() * 0.3F).padTop(-400);
        playersTable.row();

        buttonTable.add(goBackButton).width(goBackButton.getWidth() * 0.3F).height(goBackButton.getHeight() * 0.3F).padTop(-300);
        buttonTable.row();

        stage.addActor(playersTable);
        stage.addActor(buttonTable);
    }

    private Label makePlayerLabel(int id) {
        Label playerIdLabel = new Label("Player id: " + id, skin);
        playerIdLabel.setFontScale(2F, 2F);
        return playerIdLabel;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(.1f, .12f, .16f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        camera.update();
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
