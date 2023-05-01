package animations;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class KillingAnimations {

    static Texture killingRightFrames;
    static Texture killingLeftFrames;
    private static final int FRAME_COLS = 8, FRAME_ROWS = 1;

    static Animation<TextureRegion> killingRightAnimation;
    static Animation<TextureRegion> killingLeftAnimation;

    public static void createKillingAnimations() {
        killingRightFrames = new Texture(Gdx.files.internal("Images/killing_right_frames.png"));
        killingLeftFrames = new Texture(Gdx.files.internal("Images/killing_left_frames.png"));

        TextureRegion[][] killingRightTR = TextureRegion.split(killingRightFrames,
                killingRightFrames.getWidth() / FRAME_COLS,
                killingRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] killingLeftTR = TextureRegion.split(killingLeftFrames,
                killingLeftFrames.getWidth() / FRAME_COLS,
                killingLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[] killingRightSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] killingLeftSprites = new TextureRegion[FRAME_COLS];
        int rightIndex = 0;
        int leftIndex = 0;
        for (int i = 0; i < FRAME_COLS; i++) {
            killingRightSprites[rightIndex++] = killingRightTR[0][i];
            killingLeftSprites[leftIndex++] = killingLeftTR[0][i];
        }

        killingRightAnimation = new Animation<TextureRegion>(0.1f, killingRightSprites);
        killingLeftAnimation = new Animation<TextureRegion>(0.1f, killingLeftSprites);
    }
}
