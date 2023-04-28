package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;

public class Hud implements Screen {

    private SpriteBatch batchHUD;
    public Stage stage;
    public Viewport viewport;
    private Skin skin;
    private int timeLimit;
    private float timeCount;
    private boolean timeUp = false;
    private Label time;
    private OrthographicCamera camera;
    private Table table;
    private final BitmapFont font;
    private static GlyphLayout layout = new GlyphLayout();

    public Hud() {
        this.batchHUD = new SpriteBatch();
        this.camera = new OrthographicCamera();
        this.viewport = new ScreenViewport(camera);
        this.stage = new Stage(viewport, batchHUD);

        this.skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
        this.font = new BitmapFont(Gdx.files.internal("MainMenu/commodore-64.fnt"), Gdx.files.internal("MainMenu/font.png"), false);

        // time limit stuff
        this.timeLimit = 15;
        this.timeCount = 0;
        font.getData().setScale(1F);
//        this.table = new Table();
//        this.time = new Label(String.valueOf(timeLimit), skin);
////        table.top();
//        table.setFillParent(true);
//
//        time.setFontScale(1F, 1F);
//        table.add(time);
//        table.align(Align.top | Align.center);
//
//        stage.addActor(time);
    }

    public boolean isTimeUp() {
        return timeUp;
    }

    public void update(float delta) {

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        timeCount += delta;
        if (timeCount >= 1) {
            if (timeLimit > 0) {
                timeLimit--;
                timeCount = 0;
            } else {
                timeUp = true;
            }
        }
        layout.setText(font, String.valueOf(timeLimit));
        font.draw(batchHUD, layout, (viewport.getWorldWidth() / 2) - (layout.width / 2), viewport.getWorldHeight() - 30);
//        stage.act(delta);
//        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height);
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

    public SpriteBatch getBatchHUD() {
        return batchHUD;
    }

    public void dispose() {
        skin.dispose();
        font.dispose();
        stage.dispose();
    }
}
