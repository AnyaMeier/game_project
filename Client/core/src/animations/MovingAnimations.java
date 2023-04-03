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
    private static final int RUN_FRAME_COLS = 8, IDLE_FRAME_COLS = 2, FRAME_ROWS = 1;

    static Animation<TextureRegion> runningRightAnimation;
    static Animation<TextureRegion> runningLeftAnimation;
    static Animation<TextureRegion> idleRightAnimation;
    static Animation<TextureRegion> idleLeftAnimation;

    public static void createRunningAnimations() {
        // Creating frames, will have to move to a different class in the future.
        // Also, it was all taken from LibGDX documentation.
        runningRightFrames = new Texture(Gdx.files.internal("Images/running_right_frames.png"));
        runningLeftFrames = new Texture(Gdx.files.internal("Images/running_left_frames.png"));
        idleRightFrames = new Texture(Gdx.files.internal("Images/idle_right_frames.png"));
        idleLeftFrames = new Texture(Gdx.files.internal("Images/idle_left_frames.png"));

        TextureRegion[][] runningRightTR = TextureRegion.split(runningRightFrames,
                runningRightFrames.getWidth() / RUN_FRAME_COLS,
                runningRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] runningLeftTR = TextureRegion.split(runningLeftFrames,
                runningLeftFrames.getWidth() / RUN_FRAME_COLS,
                runningLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleRightTR = TextureRegion.split(idleRightFrames,
                idleRightFrames.getWidth() / IDLE_FRAME_COLS,
                idleRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleLeftTR = TextureRegion.split(idleLeftFrames,
                idleLeftFrames.getWidth() / IDLE_FRAME_COLS,
                idleLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[] runningRightSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] runningLeftSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] idleRightSprites = new TextureRegion[IDLE_FRAME_COLS];
        TextureRegion[] idleLeftSprites = new TextureRegion[IDLE_FRAME_COLS];
        int runRightIndex = 0;
        int runLeftIndex = 0;
        for (int i = 0; i < RUN_FRAME_COLS; i++) {
            runningRightSprites[runRightIndex++] = runningRightTR[0][i];
            runningLeftSprites[runLeftIndex++] = runningLeftTR[0][i];
        }
        int idleRightIndex = 0;
        int idleLeftIndex = 0;
        for (int i = 0; i < IDLE_FRAME_COLS; i++) {
            idleRightSprites[idleRightIndex++] = idleRightTR[0][i];
            idleLeftSprites[idleLeftIndex++] = idleLeftTR[0][i];
        }

        runningRightAnimation = new Animation<TextureRegion>(0.1f, runningRightSprites);
        runningLeftAnimation = new Animation<TextureRegion>(0.1f, runningLeftSprites);
        idleRightAnimation = new Animation<TextureRegion>(0.1f, idleRightSprites);
        idleLeftAnimation = new Animation<TextureRegion>(0.1f, idleLeftSprites);
    }

    public static Animation<TextureRegion> getRunningRightAnimation() {
        return runningRightAnimation;
    }

    public static Animation<TextureRegion> getRunningLeftAnimation() {
        return runningLeftAnimation;
    }

    public static Animation<TextureRegion> getIdleRightAnimation() {
        return idleRightAnimation;
    }

    public static Animation<TextureRegion> getIdleLeftAnimation() {
        return idleLeftAnimation;
    }
}
