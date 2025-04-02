// import static org.junit.Assert.assertEquals;
// import static org.junit.Assert.assertFalse;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

// import com.GameEngine.GameState;
// import com.util.sound.SoundManager;
// import static org.junit.Assert.assertTrue;

// public class SoundManagerTest {

//     @BeforeEach
//     void muteSound() {
//         // Désactiver le son en mettant le volume à zéro
//         SoundManager.setMusicVolume(-80.0f); // -80 dB = volume au minimum
//     }

//     @AfterEach
//     void stopAll() {
//         SoundManager.stop();
//     }

//     @Test
//     void testGetSoundCount() {
//         assertEquals(6, SoundManager.getSoundCount());
//     }

//     @Test
//     void testHasSound() {
//         assertEquals(true, SoundManager.hasSound(GameState.TITLE_SCREEN));
//         assertEquals(true, SoundManager.hasSound(GameState.STORY_MODE));
//         assertEquals(true, SoundManager.hasSound(GameState.CHAPTER_1));
//         assertEquals(true, SoundManager.hasSound(GameState.CHAPTER_2));
//         assertEquals(true, SoundManager.hasSound(GameState.CHAPTER_3));
//         assertEquals(true, SoundManager.hasSound(GameState.CHAPTER_4));
//         assertEquals(false, SoundManager.hasSound(GameState.CHAPTER_5));

//     }

//     @Test
//     void testPlay() {

//         SoundManager.play(GameState.TITLE_SCREEN, false);
//         assertTrue(SoundManager.hasSound(GameState.TITLE_SCREEN));

//     }

//     @Test
//     void testPlayMusic() {
//         SoundManager.playMusic(GameState.STORY_MODE);
//         assertTrue(SoundManager.hasSound(GameState.STORY_MODE));
//     }

//     @Test
//     void testPlayMusicF() {
//         SoundManager.playMusic(GameState.CHAPTER_2);
//         assertTrue(SoundManager.hasSound(GameState.CHAPTER_2));
//     }

//     @Test
//     void testPlaySoundEffect() {
//         SoundManager.playSoundEffect(GameState.TITLE_SCREEN);
//         assertTrue(SoundManager.hasSound(GameState.TITLE_SCREEN));
//     }

//     @Test
//     void testStop() {
//         SoundManager.play(GameState.TITLE_SCREEN, false);
//         SoundManager.stop();
//         assertFalse(SoundManager.isMusicPlaying());
//     }
// }
