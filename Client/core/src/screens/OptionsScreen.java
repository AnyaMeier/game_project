package screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.mygdx.game.MyGdxGame;
import sound.Sound;

public class OptionsScreen implements Screen {

    private final MyGdxGame game;
    protected Stage stage;
    private Viewport viewport;
    private OrthographicCamera camera;
    protected Skin skin;
    private final TextureAtlas textureAtlas;

    public static final int width = 1440;
    public static final int height = 900;

    private Table titleTable;
    private Table buttonTable;
    private Image soundPic;
    private Sound sound;
    private int soundValue;
    private float volume;

    public OptionsScreen(MyGdxGame game) {
        this.game = game;
        this.camera = new OrthographicCamera();
        this.viewport = new FitViewport(1920, 1080, camera);
        this.camera.position.set(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2, 0);
        this.stage = new Stage(viewport, game.getBatch());

        this.textureAtlas = new TextureAtlas("MainMenu/uiskin.atlas");
        this.skin = new Skin(Gdx.files.internal("MainMenu/uiskin.json"));

        this.titleTable = new Table();
        this.buttonTable = new Table();
        this.soundPic = new Image(skin.newDrawable("sound"));
        this.soundValue =  0;
        this.volume = 0;
        this.sound = Sound.getInstance();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);

        titleTable.setBackground(new TextureRegionDrawable(new TextureRegion(new Texture("MainMenu/test_main_menu_bg.png"))));
        titleTable.setFillParent(true);
        buttonTable.setFillParent(true);

        Label title = new Label("Options", skin);
        title.setFontScale(4F, 4F);

        Slider soundSlider = new Slider(0, 100, 1, false, skin);
        soundSlider.setVisualPercent(soundSlider.getPercent());
        soundSlider.setValue(50);

        Container<Image> soundPicContainer = new Container<Image>(soundPic);
        soundPicContainer.setTransform(true);
        soundPicContainer.size(100, 60);
        soundPicContainer.setOrigin(soundPicContainer.getWidth() / 2, soundPicContainer.getHeight() / 2);
        soundPicContainer.setPosition(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 1.7f);
//        soundPicContainer.setScale(2);

        Container<Slider> container = new Container<Slider>(soundSlider);
        container.setTransform(true);
        container.size(150, 60);
        container.setOrigin(container.getWidth() / 2, container.getHeight() / 2);
        container.setPosition(viewport.getWorldWidth() / 2, viewport.getWorldHeight() / 2);
        container.setScale(3);

        TextButton goBackButton = new TextButton("Back", skin);
        goBackButton.getLabel().setFontScale(2F, 2F);


        goBackButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                MenuScreen menuScreen = new MenuScreen(game);
                ((Game) Gdx.app.getApplicationListener()).setScreen(menuScreen);
            }
        });

        soundSlider.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent changeEvent, Actor actor) {
                if (soundSlider.isDragging()) {
                    soundValue = (int) soundSlider.getValue();
                    game.getSound().setVolume(soundValue / 100F);
                }
            }
        });


        titleTable.add(title);
        titleTable.row();
        titleTable.pad(90);

        titleTable.align(Align.center | Align.top);

        buttonTable.setWidth(stage.getWidth());
        buttonTable.align(Align.center | Align.bottom);
        buttonTable.pad(100);

        buttonTable.add(goBackButton);
        buttonTable.row();

        stage.addActor(titleTable);
        stage.addActor(soundPicContainer);
        stage.addActor(buttonTable);
        stage.addActor(container);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(.1f, .12f, .16f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.draw();
        stage.act();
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
