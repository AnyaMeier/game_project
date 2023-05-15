package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;

public class Hud implements Screen {
    private MyGdxGame game;
    private GameScreen screen;
    private SpriteBatch batchHUD;
    public Stage stage;
    public Viewport viewport;
    private Skin skin;
    private int timeLimit;
    private float timeCount;
    private boolean timeUp = false;
    private Label time;
    private Label items;
    private OrthographicCamera camera;
    private Table timeTable;
    private Table itemsTable;


    public Hud(MyGdxGame game, GameScreen screen) {
        this.game = game;
        this.screen = screen;
        this.batchHUD = new SpriteBatch();
        this.camera = new OrthographicCamera();
        this.viewport = new ExtendViewport(350, 350, camera);
        this.stage = new Stage(viewport, batchHUD);

        this.skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
        this.timeLimit = 180;
        this.timeTable = new Table();
        this.time = new Label(String.valueOf(timeLimit), skin);
        timeTable.setFillParent(true);
        this.itemsTable = new Table();
        this.items = new Label("Candles: " + String.valueOf(8 - screen.getClientNetwork().getInGameCandlesList().size()) + "/8", skin);
        itemsTable.setFillParent(true);

        items.setFontScale(0.5F, 0.5F);
        itemsTable.add(items);
        itemsTable.align(Align.topLeft);
        itemsTable.padTop(10);
        itemsTable.padLeft(10);
        time.setFontScale(0.8F, 0.8F);
        timeTable.add(time);
        timeTable.align(Align.top | Align.center);
        timeTable.padTop(10);

        stage.addActor(itemsTable);
        stage.addActor(timeTable);
    }

    public boolean isTimeUp() {
        return timeUp;
    }

    public void update(float delta) {
        timeCount += delta;
        if (timeCount >= 1) {
            if (timeLimit > 0) {
                timeLimit--;
                time.setText(timeLimit);
                timeCount = 0;
            } else {
                time.setText(timeLimit);
                timeUp = true;
            }
        }
        items.setText((CharSequence) "Candles: " + String.valueOf(8 - screen.getClientNetwork().getInGameCandlesList().size()) + "/8");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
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

    public void dispose() {
        skin.dispose();
        stage.dispose();
    }
}
