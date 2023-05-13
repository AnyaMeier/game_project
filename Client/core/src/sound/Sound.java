package sound;

import com.badlogic.gdx.Gdx;

public class Sound {
    private static Sound instance;
    private com.badlogic.gdx.audio.Sound menuMusic;
    private com.badlogic.gdx.audio.Sound survivorRunning;
    private com.badlogic.gdx.audio.Sound murdererRunning;
    private com.badlogic.gdx.audio.Sound murdererAttack;
    private com.badlogic.gdx.audio.Sound survivorDeath;


    private long menuMusicId;
    private float volume = 1f;
    private boolean menuMusicIsPlaying = false;

    private Sound() {
        this.menuMusic = Gdx.audio.newSound(Gdx.files.internal("Music/dark-trap-beat.mp3"));
        this.survivorRunning = Gdx.audio.newSound(Gdx.files.internal("Sound/running-1.mp3"));
        this.survivorDeath = Gdx.audio.newSound(Gdx.files.internal("Sound/bonk.mp3"));
        this.murdererRunning = Gdx.audio.newSound(Gdx.files.internal("Sound/Footsteps-on-metal.mp3"));
        this.murdererAttack =  Gdx.audio.newSound(Gdx.files.internal("Sound/whoosh.mp3"));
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

    public void setVolume(float volume) {
        this.volume = volume * 2;
        menuMusic.setVolume(menuMusicId, 0.5f * this.volume);
    }

    public float getVolumePercentage() {
        return volume;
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
}
