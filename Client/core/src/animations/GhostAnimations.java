package animations;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class GhostAnimations {

    static Texture flyingRightFrames;
    static Texture flyingLeftFrames;
    static Texture attackingRightFrames;
    static Texture attackingLeftFrames;

    private static final int FRAME_COLS = 4, FRAME_ROWS = 1;

    static Animation<TextureRegion> flyingRightAnimation;
    static Animation<TextureRegion> flyingLeftAnimation;
    static Animation<TextureRegion> attackingRightAnimation;
    static Animation<TextureRegion> attackingLeftAnimation;

    public static void createRunningAnimations() {
        // It was all taken from LibGDX documentation.
        flyingRightFrames = new Texture(Gdx.files.internal("Images/ghost_flying_right.png"));
        flyingLeftFrames= new Texture(Gdx.files.internal("Images/ghost_flying_left.png"));
        attackingRightFrames = new Texture(Gdx.files.internal("Images/ghost_attacking_right.png"));
        attackingLeftFrames = new Texture(Gdx.files.internal("Images/ghost_attacking_left.png"));

        TextureRegion[][] flyingRightTR = TextureRegion.split(flyingRightFrames,
                flyingRightFrames.getWidth() / FRAME_COLS,
                flyingRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] flyingLeftTR = TextureRegion.split(flyingLeftFrames,
                flyingLeftFrames.getWidth() / FRAME_COLS,
                flyingLeftFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] attackingRightTR = TextureRegion.split(attackingRightFrames,
                attackingRightFrames.getWidth() / FRAME_COLS,
                attackingRightFrames.getHeight() / FRAME_ROWS);

        TextureRegion[][] attackingLeftTR = TextureRegion.split(attackingLeftFrames,
                attackingLeftFrames.getWidth() / FRAME_COLS,
                attackingLeftFrames.getHeight() / FRAME_ROWS);


        TextureRegion[] flyingRightSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] flyingLeftSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] attackingRightSprites = new TextureRegion[FRAME_COLS];
        TextureRegion[] attackingLeftSprites = new TextureRegion[FRAME_COLS];

        for (int i = 0; i < FRAME_COLS; i++) {
            flyingRightSprites[i] = flyingRightTR[0][i];
            flyingLeftSprites[i] = flyingLeftTR[0][i];
            attackingRightSprites[i] = attackingRightTR[0][i];
            attackingLeftSprites[i] = attackingLeftTR[0][i];
        }

        flyingRightAnimation = new Animation<TextureRegion>(0.1f, flyingRightSprites);
        flyingLeftAnimation = new Animation<TextureRegion>(0.1f, flyingLeftSprites);
        attackingRightAnimation = new Animation<TextureRegion>(0.1f, attackingRightSprites);
        attackingLeftAnimation = new Animation<TextureRegion>(0.1f, attackingLeftSprites);
    }

    public static Animation<TextureRegion> getFlyingRightAnimation() {
        return flyingRightAnimation;
    }

    public static Animation<TextureRegion> getFlyingLeftAnimation() {
        return flyingLeftAnimation;
    }

    public static Animation<TextureRegion> getAttackingRightAnimation() {
        return attackingRightAnimation;
    }

    public static Animation<TextureRegion> getAttackingLeftAnimation() {
        return attackingLeftAnimation;
    }

}
