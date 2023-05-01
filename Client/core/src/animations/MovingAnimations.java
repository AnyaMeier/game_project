package animations;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class MovingAnimations {

    static Texture runningRightFrames;
    static Texture runningLeftFrames;
    static Texture idleRightFrames;
    static Texture idleLeftFrames;
    static Texture deathLeftFrames;
    static Texture deathRightFrames;
    private static final int FRAME_COLS = 8, IDLE_FRAME_COLS = 2, FRAME_ROWS = 1;

    static Animation<TextureRegion> runningRightAnimation;
    static Animation<TextureRegion> runningLeftAnimation;
    static Animation<TextureRegion> deathLeftAnimation;
    static Animation<TextureRegion> deathRightAnimation;
    static Animation<TextureRegion> idleRightAnimation;
    static Animation<TextureRegion> idleLeftAnimation;

    public static void createRunningAnimations() {
        // It was all taken from LibGDX documentation.
        runningRightFrames = new Texture(Gdx.files.internal("Images/running_right_frames.png"));
        runningLeftFrames = new Texture(Gdx.files.internal("Images/running_left_frames.png"));
        deathLeftFrames = new Texture(Gdx.files.internal("Images/left_death_frames.png"));
        deathRightFrames = new Texture(Gdx.files.internal("Images/right_death_frames.png"));
        idleRightFrames = new Texture(Gdx.files.internal("Images/idle_right_frames.png"));
        idleLeftFrames = new Texture(Gdx.files.internal("Images/idle_left_frames.png"));

        TextureRegion[][] runningRightTR = TextureRegion.split(runningRightFrames,
                runningRightFrames.getWidth() / FRAME_COLS,
                runningRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] runningLeftTR = TextureRegion.split(runningLeftFrames,
                runningLeftFrames.getWidth() / FRAME_COLS,
                runningLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] deathLeftTR = TextureRegion.split(deathLeftFrames,
                deathLeftFrames.getWidth() / FRAME_COLS,
                deathLeftFrames.getHeight() / FRAME_ROWS);
        TextureRegion[][] deathRightTR = TextureRegion.split(deathRightFrames,
                deathRightFrames.getWidth() / FRAME_COLS,
                deathRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleRightTR = TextureRegion.split(idleRightFrames,
                idleRightFrames.getWidth() / IDLE_FRAME_COLS,
                idleRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleLeftTR = TextureRegion.split(idleLeftFrames,
                idleLeftFrames.getWidth() / IDLE_FRAME_COLS,
                idleLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[] runningRightSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] runningLeftSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] deathLeftSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] deathRightSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] idleRightSprites = new TextureRegion[IDLE_FRAME_COLS];
        TextureRegion[] idleLeftSprites = new TextureRegion[IDLE_FRAME_COLS];
        int rightIndex = 0;
        int leftIndex = 0;
        for (int i = 0; i < FRAME_COLS; i++) {
            runningRightSprites[rightIndex++] = runningRightTR[0][i];
            runningLeftSprites[leftIndex++] = runningLeftTR[0][i];
            deathLeftSprites[leftIndex++] = deathLeftTR[0][i];
            deathRightSprites[rightIndex++] = deathRightTR[0][i];
        }
        int idleRightIndex = 0;
        int idleLeftIndex = 0;
        for (int i = 0; i < IDLE_FRAME_COLS; i++) {
            idleRightSprites[idleRightIndex++] = idleRightTR[0][i];
            idleLeftSprites[idleLeftIndex++] = idleLeftTR[0][i];
        }

        runningRightAnimation = new Animation<TextureRegion>(0.1f, runningRightSprites);
        runningLeftAnimation = new Animation<TextureRegion>(0.1f, runningLeftSprites);
        deathLeftAnimation = new Animation<TextureRegion>(0.1f, deathLeftSprites);
        deathRightAnimation = new Animation<TextureRegion>(0.1f, deathRightSprites);
        idleRightAnimation = new Animation<TextureRegion>(0.1f, idleRightSprites);
        idleLeftAnimation = new Animation<TextureRegion>(0.1f, idleLeftSprites);
    }

    public static Animation<TextureRegion> getRunningRightAnimation() {
        return runningRightAnimation;
    }

    public static Animation<TextureRegion> getRunningLeftAnimation() {
        return runningLeftAnimation;
    }

    public static Animation<TextureRegion> getDeathLeftAnimation() {
        return deathLeftAnimation;
    }

    public static Animation<TextureRegion> getDeathRightAnimation() {
        return deathRightAnimation;
    }

    public static Animation<TextureRegion> getIdleRightAnimation() {
        return idleRightAnimation;
    }

    public static Animation<TextureRegion> getIdleLeftAnimation() {
        return idleLeftAnimation;
    }
}
