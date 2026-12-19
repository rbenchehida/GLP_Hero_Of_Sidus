package engine.process.manager;

import log.LoggerUtility;
import org.apache.log4j.Logger;

import javax.sound.sampled.*;
import java.io.File;

public class SoundManager {
    private Clip musicClip;
    private static final Logger log = LoggerUtility.getLogger(SoundManager.class,"html");
    private static SoundManager instance;

    // --- NOUVELLES VARIABLES POUR LES OPTIONS ---
    private boolean musicEnabled = true;
    private boolean sfxEnabled = true;
    private int currentMusicIndex = -1;
    private float currentVolume = 0.5f;

    public static SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }

    String[] audioPath = {
            "src/audio/music/village.wav",
            "src/audio/sfx/recovery.wav",
            "src/audio/sfx/money.wav",
            "src/audio/sfx/accept.wav",
            "src/audio/sfx/impact.wav",
            "src/audio/sfx/levelup.wav",
            "src/audio/sfx/Damage.wav",
            "src/audio/sfx/Chest.wav",
            "src/audio/sfx/Shield.wav",
            "src/audio/sfx/Heal.wav",
            "src/audio/sfx/Fireball.wav"
    };

    // --- GETTERS & SETTERS DES OPTIONS ---
    public boolean isMusicEnabled() { return musicEnabled; }
    public boolean isSfxEnabled() { return sfxEnabled; }

    public void setMusicEnabled(boolean enabled) {
        this.musicEnabled = enabled;
        if (!enabled) {
            stopMusic();
        } else if (currentMusicIndex != -1) {
            // Relance la musique mémorisée si on réactive
            playMusic(currentMusicIndex, currentVolume);
        }
    }

    public void setSfxEnabled(boolean enabled) {
        this.sfxEnabled = enabled;
    }

    public void playMusic(int i, float volume) {
        this.currentMusicIndex = i;
        this.currentVolume = volume;

        // Bloque si la musique est désactivée dans les options
        if (!musicEnabled) return;

        try {
            if (musicClip != null && musicClip.isRunning()) {
                musicClip.stop();
                musicClip.close();
            }

            File audioFile = new File(audioPath[i]);
            if (!audioFile.exists()) {
                log.error("Fichier audio introuvable : " + audioPath[i]);
                return;
            }

            AudioInputStream ais = AudioSystem.getAudioInputStream(audioFile);
            musicClip = AudioSystem.getClip();
            musicClip.open(ais);

            FloatControl gainControl = (FloatControl) musicClip.getControl(FloatControl.Type.MASTER_GAIN);

            float dB = (float) (Math.log(volume) / Math.log(10.0) * 20.0);
            gainControl.setValue(dB);
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();

            log.info("Musique de fond chargée : " + audioPath[i]);

        } catch (Exception e) {
            log.error("Erreur lors de la lecture de la musique : " + e.getMessage());
        }
    }

    public void stopMusic() {
        if (musicClip != null) {
            musicClip.stop();
        }
    }

    public void playSFX(int i) {
        // Bloque si les effets sonores sont désactivés
        if (!sfxEnabled) return;

        try {
            File audioFile = new File(audioPath[i]);
            if (!audioFile.exists()) {
                log.warn("Fichier SFX introuvable : " + audioPath[i]);
                return;
            }

            AudioInputStream ais = AudioSystem.getAudioInputStream(audioFile);
            Clip sfxClip = AudioSystem.getClip();
            sfxClip.open(ais);
            sfxClip.start();

            sfxClip.addLineListener(new LineListener() {
                @Override
                public void update(LineEvent event) {
                    if (event.getType() == LineEvent.Type.STOP) {
                        sfxClip.close();
                    }
                }
            });

        } catch (Exception e) {
            log.error("Erreur lors de la lecture du SFX : " + e.getMessage());
        }
    }
}