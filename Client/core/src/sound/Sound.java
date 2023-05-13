package sound;

import com.badlogic.gdx.Gdx;

public class Sound {
    private static Sound instance;
    private com.badlogic.gdx.audio.Sound menuMusic;
    private com.badlogic.gdx.audio.Sound survivorRunning;

    private long id;
    private float volume = 0.5f;

    private boolean menuMusicIsPlaying = false;

    private Sound() {
        this.menuMusic = Gdx.audio.newSound(Gdx.files.internal("Music/dark-trap-beat.mp3"));
        this.survivorRunning =  Gdx.audio.newSound(Gdx.files.internal("Sound/running-1.mp3"));
    }

    public static Sound getInstance() {
        if (instance == null) {
            instance = new Sound();
        }
        return instance;
    }


    public void playMenuMusic() {
        if (!menuMusicIsPlaying) {
            this.id = menuMusic.loop();
            menuMusic.setVolume(id, volume * 0);
            menuMusicIsPlaying = true;
        }
    }


    public void setVolume(float volume) {
        this.volume = volume * 0;
        menuMusic.setVolume(id, this.volume);
    }

    public com.badlogic.gdx.audio.Sound getSurvivorRunning() {
        return survivorRunning;
    }
}
