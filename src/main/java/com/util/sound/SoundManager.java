package com.util.sound;

import javax.sound.sampled.*;

import com.model.SceneManager.GameMode;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * <h1>SoundManager</h1>
 * <p>
 * The <code>SoundManager</code> class is responsible for managing the music and
 * sound effects in the game.
 * It allows loading, playing, and stopping music and sound effects associated
 * with various game scenes and modes.
 * </p>
 * <p>
 * The class supports looping music and one-shot sound effects, which are
 * triggered during gameplay.
 * Music is played based on the game mode or scene the player is in, while sound
 * effects can be played on-demand.
 * </p>
 * 
 * <h2>Responsibilities:</h2>
 * <ul>
 * <li>Load and store music and sound effect clips.</li>
 * <li>Play background music based on game scenes or modes.</li>
 * <li>Control the looping behavior of music and stop any currently playing
 * music.</li>
 * <li>Play sound effects without interrupting the background music.</li>
 * <li>Provide utility methods to query the availability of sounds and the
 * number of loaded sounds.</li>
 * </ul>
 * 
 * <h2>Usage:</h2>
 * <p>
 * The <code>SoundManager</code> is initialized when the game starts, and it
 * will automatically load all necessary sound files.
 * The sounds are mapped to different scenes (e.g., title screen, chapters,
 * etc.) and game modes (e.g., story mode, survival mode).
 * </p>
 * <p>
 * To play music, use the <code>playMusicForScene()</code> method, passing the
 * corresponding scene or game mode.
 * To play a sound effect, use the <code>playSoundEffect()</code> method.
 * </p>
 * 
 * <h2>Music and Sound Effect Management:</h2>
 * <ul>
 * <li><code>playMusicForScene(GameMode mode, boolean loop)</code>: Plays music
 * for a specific game mode and supports looping.</li>
 * <li><code>playSoundEffect(SceneMusic name)</code>: Plays a sound effect
 * without interrupting the current music.</li>
 * <li><code>play(SceneMusic name, boolean loop)</code>: Plays the currently
 * playing music.</li>
 * <li><code>stop()</code>: Stops the currently playing music.</li>
 * <li><code>hasSound(SceneMusic name)</code>: Checks if a specific sound is
 * available.</li>
 * <li><code>getSoundCount()</code>: Returns the total number of sounds loaded
 * into the manager.</li>
 * </ul>
 * 
 * @author Ouahid HOUAT
 * @version 2.3
 */
public class SoundManager {

    /**
     * Enum representing the different scene music tracks.
     * Each enum value corresponds to a specific scene or chapter in the game.
     */
    public static enum SceneMusic {

        TITLE_SCREEN,
        CHAPTER_0,
        CHAPTER_1,
        CHAPTER_2,
        CHAPTER_3,
        CHAPTER_4,
        CHAPTER_5;
    }

    // Map to store sound clips by scene music type.
    private static final Map<SceneMusic, Clip> soundClips = new HashMap<>();
    private static Clip currentMusic;

    // Static block to load sounds at initialization.
    static {
        addSound(SceneMusic.TITLE_SCREEN, "assets/audio/ost/1-01. Main Menu Theme.wav");
        addSound(SceneMusic.CHAPTER_0, "assets/audio/ost/1-02. Chapter 0 - Searching The Truth.wav");
        addSound(SceneMusic.CHAPTER_1, "assets/audio/ost/1-03. Chapter 1 - A New Chapter Begins!.wav");
        addSound(SceneMusic.CHAPTER_2, "assets/audio/ost/1-04. Chapter 2 - Overture to Adventures.wav");
        addSound(SceneMusic.CHAPTER_3, "assets/audio/ost/1-05. Chapter 3 - The game is afoot!.wav");
        addSound(SceneMusic.CHAPTER_4, "assets/audio/ost/1-06. Chapter 4 - Final Chapter.wav");

        // addSound(null, "assets/audio/ost/2-01. Examination - Moderato.wav");
        // addSound(null, "assets/audio/ost/2-02. Examination - Allegro.wav");
        // addSound(null, "assets/audio/ost/2-03. Deep Examination - Moderato.wav");
        // addSound(null, "assets/audio/ost/2-04. Deep Examination - Allegro.wav");
        // addSound(null, "assets/audio/ost/2-05. Prelude to Reflexion.wav");
        // addSound(null, "assets/audio/ost/2-06. A New Era of Examination Begins.wav");

        // addSound(null, "assets/audio/ost/3-01. The Fragrance Of Dark Coffee.wav");

        // addSound(null, "assets/audio/ost/5-01. Theme (Unused).wav");
        // addSound(null, "assets/audio/ost/5-02. Unused Theme.wav");

        // Add more sounds as needed.
    }

    /**
     * Adds a sound to the list of available sounds.
     * 
     * @param name     The unique key for the sound.
     * @param filePath The path to the sound file.
     */
    private static void addSound(SceneMusic name, String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("File not found: " + file.getAbsolutePath());
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            soundClips.put(name, clip);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error loading sound '" + name + "': " + e.getMessage());
        }
    }

    private static void playMusicForScene(SceneMusic scene) {
        switch (scene) {
            case TITLE_SCREEN:
                play(SceneMusic.TITLE_SCREEN, true);
                break;
            case CHAPTER_0:
                play(SceneMusic.CHAPTER_0, true);
                break;
            case CHAPTER_1:
                play(SceneMusic.CHAPTER_1, true);
                break;
            case CHAPTER_2:
                play(SceneMusic.CHAPTER_2, true);
                break;
            case CHAPTER_3:
                play(SceneMusic.CHAPTER_3, true);
                break;
            case CHAPTER_4:
                play(SceneMusic.CHAPTER_4, true);
                break;

            default:
                break;
        }
    }

    public static void playMusicForGameMode(GameMode mode) {
        SceneMusic scene = null;
        switch (mode) {
            case MAIN_SCREEN:
                scene = SceneMusic.TITLE_SCREEN;
                break;
            case STORY_MODE:
                scene = SceneMusic.CHAPTER_0;
                break;
            case CHALLENGE_MODE:
                scene = SceneMusic.TITLE_SCREEN;
                break;
            case SURVIVAL_MODE:
                scene = SceneMusic.TITLE_SCREEN;
                break;
            case MULTIPLAYER_MODE:
                scene = SceneMusic.TITLE_SCREEN;
                break;
        }
        if (scene != null) {
            playMusicForScene(scene);
        }

    }

    public static void playMusicForChapter(int chapterId) {
        SceneMusic scene = null;
        switch (chapterId) {
            case 0:
                scene = SceneMusic.CHAPTER_0;
                break;
            case 1:
                scene = SceneMusic.CHAPTER_1;
                break;
            case 2:
                scene = SceneMusic.CHAPTER_2;
                break;
            case 3:
                scene = SceneMusic.CHAPTER_3;
                break;
            case 4:
                scene = SceneMusic.CHAPTER_4;
                break;
        }
        if (scene != null) {
            playMusicForScene(scene);
        }

    }

    /**
     * Plays the music for a given scene, with an option to loop it.
     * 
     * @param name The music scene to play.
     * @param loop If true, the music will loop continuously.
     */
    private static void play(SceneMusic name, boolean loop) {
        if (currentMusic != null && currentMusic.isRunning() && currentMusic == soundClips.get(name)) {
            return;
        }
        stop();

        currentMusic = soundClips.get(name);

        if (currentMusic != null) {
            currentMusic.setFramePosition(0);
            if (loop) {
                currentMusic.loop(Clip.LOOP_CONTINUOUSLY);
            }
            currentMusic.start();
        } else {
            System.err.println("No music found for the key: " + name);
        }
    }

    /**
     * Stops the current music if it's playing.
     */
    public static void stop() {
        if (currentMusic != null && currentMusic.isRunning()) {
            currentMusic.stop();
        }
    }

    /**
     * Vérifie si une musique est actuellement en cours de lecture.
     * 
     * @return true si une musique est en train de jouer, sinon false.
     */
    public static boolean isMusicPlaying() {
        return currentMusic != null && currentMusic.isRunning();
    }

    /**
     * Plays a sound effect without interrupting the current music.
     * 
     * @param name The key for the sound effect to play.
     */
    public static void playSoundEffect(SceneMusic name) {
        try (Clip clip = soundClips.get(name)) {
            if (clip != null) {
                if (clip.isRunning()) {
                    clip.stop();
                }
                clip.setFramePosition(0);
                clip.start();
            } else {
                System.err.println("No sound found for the key: " + name);
            }
        }
    }

    /**
     * Définit le volume de la musique en cours de lecture.
     * 
     * @param volume Le niveau de volume, entre 0.0 (silencieux) et 1.0 (volume
     *               maximum).
     */
    public static void setMusicVolume(float volume) {
        if (currentMusic != null) {
            try {
                FloatControl gainControl = (FloatControl) currentMusic.getControl(FloatControl.Type.MASTER_GAIN);
                float min = gainControl.getMinimum();
                float max = gainControl.getMaximum();
                float gain = min + (max - min) * volume;
                gainControl.setValue(gain);
            } catch (IllegalArgumentException e) {
                System.err.println("Le contrôle du volume n'est pas disponible : " + e.getMessage());
            }
        }
    }

    /**
     * Checks if a sound is available in the sound library.
     * 
     * @param name The key for the sound to check.
     * @return True if the sound exists, false otherwise.
     */
    public static boolean hasSound(SceneMusic name) {
        return soundClips.containsKey(name);
    }

    /**
     * Returns the total number of sounds currently loaded into the game.
     * 
     * @return The number of loaded sounds.
     */
    public static int getSoundCount() {
        return soundClips.size();
    }
}
