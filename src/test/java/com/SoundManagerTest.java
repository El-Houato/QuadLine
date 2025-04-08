package test.java.com;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.util.sound.SoundManager;
import com.util.sound.SoundManager.MusicScene;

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
    void testHasSound() {
        assertEquals(true, SoundManager.hasSound(MusicScene.TITLE_SCREEN));
        assertEquals(true, SoundManager.hasSound(MusicScene.STORY_MODE));
        assertEquals(true, SoundManager.hasSound(MusicScene.CHAPTER_1));
        assertEquals(true, SoundManager.hasSound(MusicScene.CHAPTER_2));
        assertEquals(true, SoundManager.hasSound(MusicScene.CHAPTER_3));
        assertEquals(true, SoundManager.hasSound(MusicScene.CHAPTER_4));

    }

    @Test
    void testPlay() {

        SoundManager.play(MusicScene.TITLE_SCREEN, false);
        assertTrue(SoundManager.hasSound(MusicScene.TITLE_SCREEN));

    }

    @Test
    void testPlayMusic() {
        SoundManager.playMusic(MusicScene.STORY_MODE);
        assertTrue(SoundManager.hasSound(MusicScene.STORY_MODE));
    }

    @Test
    void testPlayMusicF() {
        SoundManager.playMusic(MusicScene.CHAPTER_2);
        assertTrue(SoundManager.hasSound(MusicScene.CHAPTER_2));
    }

    @Test
    void testStop() {
        SoundManager.play(MusicScene.TITLE_SCREEN, false);
        SoundManager.stop();
        assertFalse(SoundManager.isMusicPlaying());
    }
}
