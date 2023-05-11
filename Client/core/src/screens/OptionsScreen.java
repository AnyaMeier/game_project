package screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;
import sun.tools.jconsole.Tab;

public class OptionsScreen implements Screen {
    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;

    public OptionsScreen(MyGdxGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        viewport = new FitViewport(1920, 1080, camera);
        camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        stage = new Stage(viewport, game.getBatch());

        textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);

        Table optionsTable = new Table();
        optionsTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        optionsTable.setFillParent(true);

        TextButton musicVolume = new TextButton("Music volume", skin);
        TextButton soundVolume = new TextButton("Sound volume", skin);


        Label title = new Label("Options", skin);

        musicVolume.getLabel().setFontScale(2F, 2F);
        soundVolume.getLabel().setFontScale(2F, 2F);
        title.setFontScale(4F, 4F);

        optionsTable.add(title).width(title.getWidth()).height(title.getHeight()).pad(0, 100, 600, 600);
        optionsTable.row();
        optionsTable.add(musicVolume).width(musicVolume.getWidth() * 0.3F).height(musicVolume.getHeight() * 0.3F).padTop(-600);
        optionsTable.row();
        optionsTable.add(soundVolume).width(soundVolume.getWidth() * 0.3F).height(soundVolume.getHeight() * 0.3F).padTop(-500);
        optionsTable.row();

        stage.addActor(optionsTable);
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

    @Override
    public void dispose() {
        skin.dispose();
        textureAtlas.dispose();
        stage.dispose();
    }
}
