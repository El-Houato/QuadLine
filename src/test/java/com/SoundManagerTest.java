import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.util.sound.SoundManager;
import com.util.sound.SoundManager.SceneMusic;
import static org.junit.Assert.assertTrue;

public class SoundManagerTest {

    @BeforeEach
    void muteSound() {
        // Désactiver le son en mettant le volume à zéro
        SoundManager.setMusicVolume(-80.0f); // -80 dB = volume au minimum
    }

    @AfterEach
    void stopAll() {
        SoundManager.stop();
    }

    @Test
    void testGetSoundCount() {
        assertEquals(6, SoundManager.getSoundCount());
    }

    @Test
    void testHasSound() {
        assertEquals(true, SoundManager.hasSound(SceneMusic.TITLE_SCREEN));
        assertEquals(true, SoundManager.hasSound(SceneMusic.STORYMODE));
        assertEquals(true, SoundManager.hasSound(SceneMusic.CHAPTER_1));
        assertEquals(true, SoundManager.hasSound(SceneMusic.CHAPTER_2));
        assertEquals(true, SoundManager.hasSound(SceneMusic.CHAPTER_3));
        assertEquals(true, SoundManager.hasSound(SceneMusic.CHAPTER_4));
        assertEquals(false, SoundManager.hasSound(SceneMusic.CHAPTER_5));

    }

    @Test
    void testPlay() {

        SoundManager.play(SceneMusic.TITLE_SCREEN, false);
        assertTrue(SoundManager.hasSound(SceneMusic.TITLE_SCREEN));

    }

    @Test
    void testPlayMusicForScene() {
        SoundManager.playMusicForScene(SceneMusic.STORYMODE);
        assertTrue(SoundManager.hasSound(SceneMusic.STORYMODE));
    }

    @Test
    void testPlayMusicForScene2() {
        SoundManager.playMusicForScene(SceneMusic.CHAPTER_2);
        assertTrue(SoundManager.hasSound(SceneMusic.CHAPTER_2));
    }

    @Test
    void testPlaySoundEffect() {
        SoundManager.playSoundEffect(SceneMusic.TITLE_SCREEN);
        assertTrue(SoundManager.hasSound(SceneMusic.TITLE_SCREEN));
    }

    @Test
    void testStop() {
        SoundManager.play(SceneMusic.TITLE_SCREEN, false);
        SoundManager.stop();
        assertFalse(SoundManager.isMusicPlaying());
    }
}
