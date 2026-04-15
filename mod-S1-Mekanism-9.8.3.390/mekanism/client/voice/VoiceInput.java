// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.voice;

import mekanism.client.MekanismKeyHandler;
import javax.sound.sampled.AudioInputStream;
import mekanism.common.Mekanism;
import javax.sound.sampled.Line;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.TargetDataLine;
import javax.sound.sampled.DataLine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class VoiceInput extends Thread
{
    private VoiceClient voiceClient;
    private DataLine.Info microphone;
    private TargetDataLine targetLine;
    
    public VoiceInput(final VoiceClient client) {
        this.voiceClient = client;
        this.microphone = new DataLine.Info(TargetDataLine.class, this.voiceClient.getAudioFormat(), 2200);
        this.setDaemon(true);
        this.setName("VoiceServer Client Input Thread");
    }
    
    @Override
    public void run() {
        try {
            if (!AudioSystem.isLineSupported(this.microphone)) {
                Mekanism.logger.info("No audio system available.");
                return;
            }
            (this.targetLine = (TargetDataLine)AudioSystem.getLine(this.microphone)).open(this.voiceClient.getAudioFormat(), 2200);
            this.targetLine.start();
            final AudioInputStream audioInput = new AudioInputStream(this.targetLine);
            boolean doFlush = false;
            while (this.voiceClient.isRunning()) {
                if (MekanismKeyHandler.voiceKey.func_151468_f()) {
                    this.targetLine.flush();
                    while (this.voiceClient.isRunning() && MekanismKeyHandler.voiceKey.func_151468_f()) {
                        try {
                            final int availableBytes = audioInput.available();
                            final byte[] audioData = new byte[Math.min(availableBytes, 2200)];
                            final int bytesRead = audioInput.read(audioData, 0, audioData.length);
                            if (bytesRead <= 0) {
                                continue;
                            }
                            this.voiceClient.getOutputStream().writeShort(audioData.length);
                            this.voiceClient.getOutputStream().write(audioData);
                        }
                        catch (final Exception ex) {}
                    }
                    try {
                        Thread.sleep(200L);
                    }
                    catch (final Exception ex2) {}
                    doFlush = true;
                }
                else if (doFlush) {
                    try {
                        this.voiceClient.getOutputStream().flush();
                    }
                    catch (final Exception ex3) {}
                    doFlush = false;
                }
                try {
                    Thread.sleep(20L);
                }
                catch (final Exception ex4) {}
            }
            audioInput.close();
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while running client input thread.", (Throwable)e);
        }
    }
    
    public void close() {
        if (this.targetLine != null) {
            this.targetLine.flush();
            this.targetLine.close();
        }
    }
}
