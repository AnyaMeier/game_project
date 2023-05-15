package screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.StretchViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;

public class TimeOutEndingScreen implements Screen {

    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;

    public TimeOutEndingScreen(MyGdxGame game) {
        // FOR TESTING:
        // Replace setScreen in MyGdxGame with this -> setScreen(new TimeOutEndingScreen(this));

        this.game = game;

        camera = new OrthographicCamera();
        viewport = new StretchViewport(MyGdxGame.width, MyGdxGame.height, camera);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        stage = new Stage(viewport, game.getBatch());

        textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
        game.getClientNetwork().disconnectPlayer();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);

        Table timeOutTable = new Table();
        Table returnToMenuMessage = new Table();

        timeOutTable.setFillParent(true);
        returnToMenuMessage.setFillParent(true);

        Label timeOut = new Label("Playtime is over...", skin);
        timeOut.setFontScale(2F, 2F);
        Label byeBye = new Label("goodbye...", skin);
        byeBye.setFontScale(2F, 2F);
        Label tapToContinue = new Label("Click anywhere to continue", skin);
        tapToContinue.setFontScale(1.2F, 1.2F);

        timeOutTable.setWidth(stage.getWidth());
        timeOutTable.align(Align.center);

        timeOutTable.add(timeOut);
        timeOutTable.row();
        timeOutTable.add(byeBye);
        timeOutTable.row();

        returnToMenuMessage.setWidth(stage.getWidth());
        returnToMenuMessage.align(Align.center | Align.bottom);

        returnToMenuMessage.add(tapToContinue);
        returnToMenuMessage.row();
        returnToMenuMessage.pad(0, 0, 20, 0);

        stage.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen menuScreen = new MenuScreen(game);
                ((Game) Gdx.app.getApplicationListener()).setScreen(menuScreen);
            }
        });

        tapToContinue.addAction(Actions.forever(Actions.sequence(Actions.fadeOut(0.75f), Actions.fadeIn(0.75f))));

        stage.addActor(timeOutTable);
        stage.addActor(returnToMenuMessage);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();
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
