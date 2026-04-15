// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.sound;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.crash.CrashReport;
import javax.sound.sampled.Control;
import javax.sound.sampled.FloatControl;
import java.util.Iterator;
import javax.sound.sampled.AudioInputStream;
import java.io.File;
import javax.sound.sampled.AudioSystem;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.List;
import javax.sound.sampled.Clip;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class SoundHandler
{
    private static final Logger LOGGER;
    private static Map<String, Clip> sounds;
    private static boolean init;
    private static volatile boolean volumeHandling;
    private static List<String> unsupportedFormatAudios;
    
    public static void init() {
        if (FMLCommonHandler.instance().getSide() != Side.CLIENT) {
            SoundHandler.LOGGER.error("[KONKRETE] Tried to initialize SoundHandler server-side!");
            new Throwable().printStackTrace();
            return;
        }
        if (!SoundHandler.init) {
            new Thread(() -> {
                float lastMaster = 0.0f;
                while (SoundHandler.volumeHandling) {
                    try {
                        final float currentMaster = Minecraft.func_71410_x().field_71474_y.func_186711_a(SoundCategory.MASTER);
                        if (lastMaster != currentMaster) {
                            updateVolume();
                        }
                        lastMaster = currentMaster;
                        Thread.sleep(100L);
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                return;
            }).start();
            SoundHandler.init = true;
        }
    }
    
    public static void registerSound(final String key, final String path) {
        if (SoundHandler.unsupportedFormatAudios.contains(key)) {
            return;
        }
        if (FMLCommonHandler.instance().getSide() != Side.CLIENT) {
            SoundHandler.LOGGER.error("[KONKRETE] Tried to register sound server-side!");
            new Throwable().printStackTrace();
            return;
        }
        if (!SoundHandler.sounds.containsKey(key)) {
            AudioInputStream in = null;
            try {
                final Clip c = AudioSystem.getClip();
                in = AudioSystem.getAudioInputStream(new File(path));
                c.open(in);
                in.close();
                SoundHandler.sounds.put(key, c);
                setVolume(key, getMinecraftMasterVolume());
            }
            catch (final IllegalArgumentException e) {
                SoundHandler.LOGGER.error("[KONKRETE] Unable to register sound! Format not supported or invalid!");
                printErrorLog(e, key, 0, "registering audio");
                SoundHandler.unsupportedFormatAudios.add(key);
                if (in != null) {
                    try {
                        in.close();
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
                SoundHandler.sounds.remove(key);
            }
            catch (final Exception e3) {
                e3.printStackTrace();
                if (in != null) {
                    try {
                        in.close();
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
                SoundHandler.sounds.remove(key);
            }
        }
    }
    
    public static void unregisterSound(final String key) {
        if (SoundHandler.sounds.containsKey(key)) {
            SoundHandler.sounds.get(key).stop();
            SoundHandler.sounds.get(key).close();
            SoundHandler.sounds.remove(key);
        }
    }
    
    public static void playSound(final String key) {
        if (SoundHandler.sounds.containsKey(key)) {
            SoundHandler.sounds.get(key).start();
        }
    }
    
    public static void stopSound(final String key) {
        if (SoundHandler.sounds.containsKey(key)) {
            SoundHandler.sounds.get(key).stop();
        }
    }
    
    public static void resetSound(final String key) {
        if (SoundHandler.sounds.containsKey(key)) {
            SoundHandler.sounds.get(key).setMicrosecondPosition(0L);
        }
    }
    
    public static boolean soundExists(final String key) {
        return SoundHandler.sounds.containsKey(key);
    }
    
    public static void setLooped(final String key, final boolean looped) {
        if (SoundHandler.sounds.containsKey(key)) {
            final Clip c = SoundHandler.sounds.get(key);
            if (looped) {
                c.setLoopPoints(0, -1);
                c.loop(-1);
            }
            else {
                c.loop(0);
            }
        }
    }
    
    public static boolean isPlaying(final String key) {
        return SoundHandler.sounds.containsKey(key) && SoundHandler.sounds.get(key).isRunning();
    }
    
    private static void updateVolume() {
        for (final String s : SoundHandler.sounds.keySet()) {
            setVolume(s, getMinecraftMasterVolume());
        }
    }
    
    private static void setVolume(final String key, final int percentage) {
        if (!SoundHandler.volumeHandling) {
            return;
        }
        try {
            if (SoundHandler.sounds.containsKey(key)) {
                final Clip clip = SoundHandler.sounds.get(key);
                if (clip.isOpen()) {
                    if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                        final FloatControl f = (FloatControl)SoundHandler.sounds.get(key).getControl(FloatControl.Type.MASTER_GAIN);
                        final int gain = (int)((int)f.getMinimum() + (f.getMaximum() - f.getMinimum()) / 100.0f * percentage);
                        f.setValue((float)gain);
                    }
                    else {
                        SoundHandler.volumeHandling = false;
                        SoundHandler.LOGGER.error("[KONKRETE] Unable to set sound volume! MASTER_GAIN control not supported! Disabling volume handling!");
                        printErrorLog(new Throwable(), key, percentage, "setting volume");
                    }
                }
                else {
                    SoundHandler.LOGGER.error("[KONKRETE] Unable to set sound volume! Clip not open: " + key);
                }
            }
        }
        catch (final Exception e) {
            SoundHandler.volumeHandling = false;
            SoundHandler.LOGGER.error("[KONKRETE] Unable to set sound volume! Disabling volume handling!");
            printErrorLog(e, key, percentage, "setting volume");
        }
    }
    
    private static void printErrorLog(final Throwable throwable, final String audioKey, final int audioVolume, final String action) {
        final CrashReport c = CrashReport.func_85055_a(throwable, "Exception in Konkrete while " + action);
        final CrashReportCategory cat = c.func_85058_a("Audio Information");
        cat.func_189529_a("Key", () -> audioKey);
        cat.func_189529_a("Volume", () -> "" + audioVolume);
        SoundHandler.LOGGER.error(c.func_71502_e());
    }
    
    private static int getMinecraftMasterVolume() {
        return (int)(Minecraft.func_71410_x().field_71474_y.func_186711_a(SoundCategory.MASTER) * 100.0f);
    }
    
    static {
        LOGGER = LogManager.getLogger();
        SoundHandler.sounds = new HashMap<String, Clip>();
        SoundHandler.init = false;
        SoundHandler.volumeHandling = true;
        SoundHandler.unsupportedFormatAudios = new ArrayList<String>();
    }
}
