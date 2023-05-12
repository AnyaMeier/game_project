package sound;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

public class Sound {

   private com.badlogic.gdx.audio.Sound menuMusic;
   private long id;
   private float volume = 0.5f;

   private boolean isPlaying = false;

   public Sound() {
       this.menuMusic = Gdx.audio.newSound(Gdx.files.internal("Music/dark-trap-beat.mp3"));
   }

    public void playMenuMusic() {
        if (!isPlaying) {
            this.id = menuMusic.loop();
            menuMusic.setVolume(id, volume);
            isPlaying = true;
        }
    }

    public void setVolume(float volume) {
        this.volume = volume;
        menuMusic.setVolume(id, volume);
    }
}
