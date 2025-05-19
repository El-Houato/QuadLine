package com.util.sound;



import com.GameEngine.GameState;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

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
 * <li><code>playMusicForScene(MusicScene mode, boolean loop)</code>: Plays
 * music
 * for a specific game mode and supports looping.</li>
 * <li><code>playSoundEffect(MusicScene name)</code>: Plays a sound effect
 * without interrupting the current music.</li>
 * <li><code>play(MusicScene name, boolean loop)</code>: Plays the currently
 * playing music.</li>
 * <li><code>stop()</code>: Stops the currently playing music.</li>
 * <li><code>hasSound(MusicScene name)</code>: Checks if a specific sound is
 * available.</li>
 * <li><code>getSoundCount()</code>: Returns the total number of sounds loaded
 * into the manager.</li>
 * </ul>
 * 
 * @author Ouahid HOUAT
 * @version 5.0
 */
public class SoundManager {

    // Map to store sound clips by scene music type.
    private static final Map<MusicScene, Clip> soundClips = new HashMap<>();
    private static final Map<SoundEffect, Clip> soundEffects = new HashMap<>();
    private static Clip currentMusic;
    private static float musicVolume = 1.0f;
    private static float soundEffectVolume = 1.0f;

    public enum MusicScene {
        // Define music scene keys here.
        TITLE_SCREEN,
        STORY_MODE,
        SURVIVAL_MODE,
        CHALLENGE_MODE,
        CHAPTER_1,
        CHAPTER_2,
        CHAPTER_3,
        CHAPTER_4,
        EXAMINATION_MODERATO,
        EXAMINATION_ALLEGRO,
        DEEP_EXAMINATION_MODERATO,
        DEEP_EXAMINATION_ALLEGRO,
        PRELUDE_TO_REFLEXION,
        A_NEW_ERA_OF_EXAMINATION_BEGINS,
        THE_FRAGRANCE_OF_DARK_COFFEE,
        A_NEW_ERA_OF_RESEARCH,
        // les musics des themes
        STEAMPUNK,
        PIXEL_ART,
        CARNIVAL,
        CHRISTMAS,
        HALLOWEEN,
        VALENTINE
    }

    public enum SoundEffect {
        // Define sound effect keys here.
        GAME_START_SOUND_EFFECT,
        ITEM_STORED_SOUND_EFFECT,
        ROTATION_SOUND_EFFECT,
        TRANSLATION_SOUND_EFFECT,
        OPEN_SETTINGS_SOUND_EFFECT,
        CLOSE_SETTINGS_SOUND_EFFECT,
        WIN_SOUND_EFFECT,
        LOSE_SOUND_EFFECT,
        CLICK_SOUND_EFFECT,

        // Add more sound effects as needed.
    }

    // Static block to load sounds at initialization.
    static {
        addSound(MusicScene.TITLE_SCREEN, "assets/audio/ost/1-01. Comfy Night.wav");
        addSound(MusicScene.STORY_MODE, "assets/audio/ost/1-02. Searching The Truth.wav");
        addSound(MusicScene.CHAPTER_1, "assets/audio/ost/1-03. Chapter 1 - A New Chapter Begins!.wav");
        addSound(MusicScene.CHAPTER_2, "assets/audio/ost/1-04. Chapter 2 - Overture to Adventures.wav");
        addSound(MusicScene.CHAPTER_3, "assets/audio/ost/1-05. Chapter 3 - The game is afoot!.wav");
        addSound(MusicScene.CHAPTER_4, "assets/audio/ost/1-06. Chapter 4 - Final Chapter.wav");

        addSound(MusicScene.EXAMINATION_MODERATO, "assets/audio/ost/2-01. Examination - Moderato.wav");
        addSound(MusicScene.EXAMINATION_ALLEGRO, "assets/audio/ost/2-02. Examination - Allegro.wav");
        addSound(MusicScene.DEEP_EXAMINATION_MODERATO, "assets/audio/ost/2-03. Deep Examination - Moderato.wav");
        addSound(MusicScene.DEEP_EXAMINATION_ALLEGRO, "assets/audio/ost/2-04. Deep Examination - Allegro.wav");
        addSound(MusicScene.PRELUDE_TO_REFLEXION, "assets/audio/ost/2-05. Prelude to Reflexion.wav");
        addSound(MusicScene.A_NEW_ERA_OF_EXAMINATION_BEGINS,
                "assets/audio/ost/2-06. A New Era of Examination Begins.wav");

        addSound(MusicScene.THE_FRAGRANCE_OF_DARK_COFFEE, "assets/audio/ost/3-01. The Fragrance Of Dark Coffee.wav");
        addSound(MusicScene.A_NEW_ERA_OF_RESEARCH, "assets/audio/ost/3-02. A New Era of Reasearch.wav");

        // addSound(null, "assets/audio/ost/5-01. Theme (Unused).wav");
        // addSound(null, "assets/audio/ost/5-02. Unused Theme.wav");

        addSound(SoundEffect.CLICK_SOUND_EFFECT, "assets/audio/sfx/Click.wav");
        addSound(SoundEffect.GAME_START_SOUND_EFFECT, "assets/audio/sfx/GameStart.wav");
        addSound(SoundEffect.ITEM_STORED_SOUND_EFFECT, "assets/audio/sfx/ItemStoredInGarage.wav");
        addSound(SoundEffect.OPEN_SETTINGS_SOUND_EFFECT, "assets/audio/sfx/Settings.wav");
        addSound(SoundEffect.CLOSE_SETTINGS_SOUND_EFFECT, "assets/audio/sfx/ExitSettings.wav");
        addSound(SoundEffect.ROTATION_SOUND_EFFECT, "assets/audio/sfx/RotationTile.wav");
        addSound(SoundEffect.TRANSLATION_SOUND_EFFECT, "assets/audio/sfx/TranslationTile.wav");
        addSound(SoundEffect.WIN_SOUND_EFFECT, "assets/audio/sfx/Win.wav");
        // addSound(SoundEffect.LOSE_SOUND_EFFECT, "assets/audio/ost/Lose.wav");

        // Add more sounds as needed.
    }

    /**
     * Adds a sound to the list of available sounds.
     * 
     * @param name     The unique key for the sound.
     * @param filePath The path to the sound file.
     */
    private static void addSound(MusicScene name, String filePath) {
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

    private static void addSound(SoundEffect name, String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                System.err.println("File not found: " + file.getAbsolutePath());
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            soundEffects.put(name, clip);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error loading sound '" + name + "': " + e.getMessage());
        }
    }

    public static void playMusic(MusicScene scene) {

        if (scene == null) {
            return;
        }

        switch (scene) {
            case TITLE_SCREEN:
                play(MusicScene.TITLE_SCREEN, true);
                break;
            case STORY_MODE:
                play(MusicScene.STORY_MODE, true);
                break;
            case SURVIVAL_MODE:
                play(MusicScene.TITLE_SCREEN, true);
                break;
            case CHALLENGE_MODE:
                play(MusicScene.TITLE_SCREEN, true);
                break;
            case CHAPTER_1:
                play(MusicScene.CHAPTER_1, true);
                break;
            case CHAPTER_2:
                play(MusicScene.CHAPTER_2, true);
                break;
            case CHAPTER_3:
                play(MusicScene.CHAPTER_3, true);
                break;
            case CHAPTER_4:
                play(MusicScene.CHAPTER_4, true);
                break;

            case EXAMINATION_MODERATO:
                play(MusicScene.EXAMINATION_MODERATO, true);
                break;
            case EXAMINATION_ALLEGRO:
                play(MusicScene.EXAMINATION_ALLEGRO, true);
                break;
            case DEEP_EXAMINATION_MODERATO:
                play(MusicScene.DEEP_EXAMINATION_MODERATO, true);
                break;
            case DEEP_EXAMINATION_ALLEGRO:
                play(MusicScene.DEEP_EXAMINATION_ALLEGRO, true);
                break;
            case PRELUDE_TO_REFLEXION:
                play(MusicScene.PRELUDE_TO_REFLEXION, true);
                break;
            case A_NEW_ERA_OF_EXAMINATION_BEGINS:
                play(MusicScene.A_NEW_ERA_OF_EXAMINATION_BEGINS, true);
                break;
            case A_NEW_ERA_OF_RESEARCH:
                play(MusicScene.A_NEW_ERA_OF_RESEARCH, true);
                break;
            case THE_FRAGRANCE_OF_DARK_COFFEE:
                play(MusicScene.THE_FRAGRANCE_OF_DARK_COFFEE, true);
                break;

            default:
                // System.out.println("Il manque un cas pour gérer la musique : " + scene);
                break;
        }
    }

    /**
     * Converts a GameState to the corresponding MusicScene.
     * 
     * @param gameState The current game state.
     * @return The corresponding MusicScene, or null if no mapping exists.
     */
    public static MusicScene GameStateToMusicScene(GameState gameState) {
        switch (gameState) {
            case TITLE_SCREEN:
                return MusicScene.TITLE_SCREEN;
            case SURVIVAL_MODE:
                return MusicScene.SURVIVAL_MODE;
            case CHALLENGE_MODE:
                return MusicScene.CHALLENGE_MODE;
            case STORY_MODE:
                return MusicScene.STORY_MODE;
            case CHAPTER_1:
                return MusicScene.CHAPTER_1;
            case CHAPTER_2:
                return MusicScene.CHAPTER_2;
            case CHAPTER_3:
                return MusicScene.CHAPTER_3;
            case CHAPTER_4:
                return MusicScene.CHAPTER_4;
            default:
                return null;
        }
    }

    /**
     * Plays the music for a given scene, with an option to loop it.
     * 
     * @param name The music scene to play.
     * @param loop If true, the music will loop continuously.
     */
    public static void play(MusicScene name, boolean loop) {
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
            setMusicVolume(musicVolume);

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
     * Resumes the currently paused music if available.
     */
    public static void resume() {
        if (currentMusic == null) {
            System.err.println("No music to resume.");
            return;
        }

        if (!currentMusic.isRunning()) {
            currentMusic.loop(Clip.LOOP_CONTINUOUSLY); // Toujours en boucle
            currentMusic.start();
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
    public static void playSoundEffect(SoundEffect name) {
        Clip clip = soundEffects.get(name);
        if (clip != null) {
            applyVolume(clip, soundEffectVolume);
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        } else {
            System.err.println("No sound found for the key: " + name);
        }
    }

    /**
     * Définit le volume de la musique en cours de lecture.
     * 
     * @param volume Le niveau de volume, entre 0.0 (silencieux) et 1.0 (volume
     *               maximum).
     */
    public static void setMusicVolume(float volume) {
        musicVolume = volume;
        if (currentMusic != null) {
            FloatControl gainControl = (FloatControl) currentMusic.getControl(FloatControl.Type.MASTER_GAIN);
            float min = gainControl.getMinimum(); // Par exemple, -80 dB
            float max = gainControl.getMaximum(); // Généralement 0 dB ou plus

            float dB = (volume == 0f) ? min : (float) (20 * Math.log10(volume));
            // Clamp dB dans [min, max]
            dB = Math.max(min, Math.min(max, dB));
            gainControl.setValue(dB);
        }
    }

    /**
     * Définit le volume des effets sonores.
     * 
     * @param volume Le niveau de volume, entre 0.0 et 1.0.
     */
    public static void setSoundEffectVolume(float volume) {
        soundEffectVolume = volume;
        // Appliquer le volume à tous les clips d'effets (sauf la musique de fond)
        for (Clip clip : soundClips.values()) {
            if (clip != currentMusic) {
                applyVolume(clip, volume);
            }
        }
    }

    private static void applyVolume(Clip clip, float volume) {
        try {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float min = gainControl.getMinimum();
            float max = gainControl.getMaximum();

            float dB = (volume == 0f) ? min : (float) (20 * Math.log10(volume));
            dB = Math.max(min, Math.min(max, dB));
            gainControl.setValue(dB);
        } catch (IllegalArgumentException e) {
            System.err.println("Le contrôle du volume n'est pas disponible : " + e.getMessage());
        }
    }

    /**
     * Checks if a sound is available in the sound library.
     * 
     * @param name The key for the sound to check.
     * @return True if the sound exists, false otherwise.
     */
    public static boolean hasSound(MusicScene name) {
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

    public static float getMusicVolume() {
        return musicVolume;
    }

    public static float getSoundEffectVolume() {
        return soundEffectVolume;
    }

    public static void playMusic() {
        // List of musics allowed for this method
        MusicScene[] allowed = {
                MusicScene.STORY_MODE,
                MusicScene.CHAPTER_1,
                MusicScene.CHAPTER_2,
                MusicScene.CHAPTER_3,
                MusicScene.CHAPTER_4,
                MusicScene.EXAMINATION_MODERATO,
                MusicScene.EXAMINATION_ALLEGRO,
                MusicScene.DEEP_EXAMINATION_MODERATO,
                MusicScene.DEEP_EXAMINATION_ALLEGRO,
                MusicScene.PRELUDE_TO_REFLEXION,
                MusicScene.A_NEW_ERA_OF_EXAMINATION_BEGINS,
                MusicScene.THE_FRAGRANCE_OF_DARK_COFFEE,
                MusicScene.A_NEW_ERA_OF_RESEARCH
        };

        List<MusicScene> available = new ArrayList<>();
        for (MusicScene scene : allowed) {
            if (soundClips.containsKey(scene)) {
                available.add(scene);
            }
        }

        if (available.isEmpty()) {
            System.err.println("No music available to play.");
            return;
        }

        int randomIndex = (int) (Math.random() * available.size());
        MusicScene randomScene = available.get(randomIndex);
        playMusic(randomScene);
    }
}
