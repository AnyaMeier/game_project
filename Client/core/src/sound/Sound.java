package sound;

import com.badlogic.gdx.Gdx;

public class Sound {
    private static Sound instance;
    private com.badlogic.gdx.audio.Sound menuMusic;
    private com.badlogic.gdx.audio.Sound survivorRunning;
    private com.badlogic.gdx.audio.Sound murdererRunning;
    private com.badlogic.gdx.audio.Sound murdererAttack;
    private com.badlogic.gdx.audio.Sound survivorDeath;
    private com.badlogic.gdx.audio.Sound gameMusic;
    private com.badlogic.gdx.audio.Sound candleSound;

    private com.badlogic.gdx.audio.Sound ghostBreathing;
    private com.badlogic.gdx.audio.Sound ghostBite;


    private long menuMusicId;
    private long gameMusicId;
    private float volume = 1f;
    private boolean menuMusicIsPlaying = false;
    private boolean gameMusicIsPlaying = false;

    private Sound() {
        this.menuMusic = Gdx.audio.newSound(Gdx.files.internal("Music/ambient-piano-check-link-in-description-prod-by-blackpybeats.mp3"));
        this.survivorRunning = Gdx.audio.newSound(Gdx.files.internal("Sound/running-1.mp3"));
        this.survivorDeath = Gdx.audio.newSound(Gdx.files.internal("Sound/bonk.mp3"));
        this.murdererRunning = Gdx.audio.newSound(Gdx.files.internal("Sound/Footsteps-on-metal.mp3"));
        this.murdererAttack =  Gdx.audio.newSound(Gdx.files.internal("Sound/whoosh.mp3"));
        this.gameMusic = Gdx.audio.newSound(Gdx.files.internal("Music/caves-of-dawn.mp3"));
        this.candleSound = Gdx.audio.newSound(Gdx.files.internal("Sound/blowing_out_candle.mp3"));
        this.ghostBreathing = Gdx.audio.newSound(Gdx.files.internal("Sound/ghost-whispers.mp3"));
        this.ghostBite = Gdx.audio.newSound(Gdx.files.internal("Sound/zombie-bite.mp3"));
    }

    public static Sound getInstance() {
        if (instance == null) {
            instance = new Sound();
        }
        return instance;
    }

    public void playMenuMusic() {
        if (!menuMusicIsPlaying) {
            this.menuMusicId = menuMusic.loop();
            menuMusic.setVolume(menuMusicId, 0.5f * volume);
            menuMusicIsPlaying = true;
        }
    }

    public void stopMenuMusic() {
        if (menuMusicIsPlaying) {
            menuMusic.stop(menuMusicId);
            menuMusicIsPlaying = false;
        }
    }

    public void playGameMusic() {
        if (!gameMusicIsPlaying) {
            this.gameMusicId = gameMusic.loop();
            gameMusic.setVolume(gameMusicId, 0.1f * volume);
            gameMusicIsPlaying = true;
        }
    }

    public void stopGameMusic() {
        if (gameMusicIsPlaying) {
            gameMusic.stop(gameMusicId);
            gameMusicIsPlaying = false;
        }
    }

    public void setVolume(float volume) {
        this.volume = volume * 2;
        menuMusic.setVolume(menuMusicId, 0.5f * this.volume);
    }

    public float getVolumePercentage() {
        return volume;
    }

    public void stopAllSounds() {
        menuMusic.stop();
        survivorRunning.stop();
        murdererRunning.stop();
        murdererAttack.stop();
        survivorDeath.stop();
        gameMusic.stop();
        candleSound.stop();
        ghostBreathing.stop();
        ghostBite.stop();
    }
    public com.badlogic.gdx.audio.Sound getSurvivorRunningSound() {
        return survivorRunning;
    }

    public com.badlogic.gdx.audio.Sound getMurdererRunningSound() {
        return murdererRunning;
    }

    public com.badlogic.gdx.audio.Sound getMurdererAttackSound() {
        return murdererAttack;
    }

    public com.badlogic.gdx.audio.Sound getSurvivorDeathSound() {
        return survivorDeath;
    }

    public com.badlogic.gdx.audio.Sound getCandleSound() {
        return candleSound;
    }

    public com.badlogic.gdx.audio.Sound getGhostBreathing() {
        return ghostBreathing;
    }

    public com.badlogic.gdx.audio.Sound getGhostBite() {
        return ghostBite;
    }
}
