package animations;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class MurdererMovementAnimations {

    static Texture idleFramesRight;
    static Texture runningFramesRight;

    static Texture idleFramesLeft;
    static Texture runningFramesLeft;
    private static final int FRAME_ROWS = 1, IDLE_FRAME_COLS = 5, RUN_FRAME_COLS= 8;

    static Animation<TextureRegion> runningRightAnimation;
    static Animation<TextureRegion> runningLeftAnimation;
    static Animation<TextureRegion> idleRightAnimation;
    static Animation<TextureRegion> idleLeftAnimation;

    public static void createRunningAnimations() {
        // Creating frames, will have to move to a different class in the future.
        // Also, it was all taken from LibGDX documentation.
        runningFramesRight = new Texture(Gdx.files.internal("Images/running_murderer_right.png"));
        idleFramesRight = new Texture(Gdx.files.internal("Images/idle_murderer_right.png"));
        runningFramesLeft = new Texture(Gdx.files.internal("Images/running_murderer_left.png"));
        idleFramesLeft = new Texture(Gdx.files.internal("Images/idle_murderer_left.png"));

        TextureRegion[][] runningTR = TextureRegion.split(runningFramesRight,
                runningFramesRight.getWidth() / RUN_FRAME_COLS,
                runningFramesRight.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleTR = TextureRegion.split(idleFramesRight,
                idleFramesRight.getWidth() / IDLE_FRAME_COLS,
                idleFramesRight.getHeight() / FRAME_ROWS);

        TextureRegion[][] runningTL = TextureRegion.split(runningFramesLeft,
                runningFramesRight.getWidth() / RUN_FRAME_COLS,
                runningFramesRight.getHeight() / FRAME_ROWS);

        TextureRegion[][] idleTL = TextureRegion.split(idleFramesLeft,
                idleFramesRight.getWidth() / IDLE_FRAME_COLS,
                idleFramesRight.getHeight() / FRAME_ROWS);


        TextureRegion[] runningRightSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] runningLeftSprites = new TextureRegion[RUN_FRAME_COLS];
        TextureRegion[] idleRightSprites = new TextureRegion[IDLE_FRAME_COLS];
        TextureRegion[] idleLeftSprites = new TextureRegion[IDLE_FRAME_COLS];

        int runRightIndex = 0;
        int runLeftIndex = 0;
        for (int i = 0; i < RUN_FRAME_COLS; i++) {
            runningRightSprites[runRightIndex++] = runningTR[0][i];
            runningLeftSprites[runLeftIndex++] = runningTL[0][i];
        }
        int idleRightIndex = 0;
        int idleLeftIndex = 0;
        for (int i = 0; i < IDLE_FRAME_COLS; i++) {
            idleRightSprites[idleRightIndex++] = idleTR[0][i];
            idleLeftSprites[idleLeftIndex++] = idleTL[0][i];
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
