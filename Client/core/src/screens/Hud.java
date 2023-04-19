package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;

public class Hud implements Disposable {

    private SpriteBatch batch;
    public Stage stage;
    public Viewport viewport;
    private Skin skin;
    private int timeLimit;
    private float timeCount;
    private boolean timeUp = false;
    private Label time;
    private OrthographicCamera camera;
    private Table table;

    public Hud(SpriteBatch spriteBatch) {
        this.batch = spriteBatch;
        this.camera = new OrthographicCamera();
        this.viewport = new ExtendViewport(MyGdxGame.width, MyGdxGame.height, camera);
        this.stage = new Stage(viewport, spriteBatch);

        this.skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));

        // time limit stuff
        this.timeLimit = 100;
        this.timeCount = 0;
        this.table = new Table();
//        table.top();
        table.setFillParent(true);

        this.time = new Label(String.valueOf(timeLimit), skin);
        time.setFontScale(2F, 2F);
        table.add(time);
//        table.align(Align.top | Align.center);

        stage.addActor(time);
    }

    public boolean isTimeUp() {
        return timeUp;
    }

    public void update(float delta) {
        time.clear();
        timeCount += delta;
        if (timeCount >= 1) {
            if (timeLimit > 0) {
                timeLimit--;
                timeCount = 0;
            } else {
                timeUp = true;
            }
        }
        time.setText(String.valueOf(timeLimit));
    }

    public void dispose() {
        skin.dispose();
        stage.dispose();
    }
}
