// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.voice;

import mekanism.common.Mekanism;
import java.io.EOFException;
import javax.sound.sampled.Line;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.DataLine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class VoiceOutput extends Thread
{
    private VoiceClient voiceClient;
    private DataLine.Info speaker;
    private SourceDataLine sourceLine;
    
    public VoiceOutput(final VoiceClient client) {
        this.voiceClient = client;
        this.speaker = new DataLine.Info(SourceDataLine.class, this.voiceClient.getAudioFormat(), 2200);
        this.setDaemon(true);
        this.setName("VoiceServer Client Output Thread");
    }
    
    @Override
    public void run() {
        try {
            (this.sourceLine = (SourceDataLine)AudioSystem.getLine(this.speaker)).open(this.voiceClient.getAudioFormat(), 2200);
            this.sourceLine.start();
            final byte[] audioData = new byte[4096];
            while (this.voiceClient.isRunning()) {
                try {
                    if (this.voiceClient.getInputStream().available() > 0) {
                        int length;
                        for (int byteCount = this.voiceClient.getInputStream().readUnsignedShort(); byteCount > 0 && this.voiceClient.isRunning(); byteCount -= length) {
                            length = audioData.length;
                            if (length > byteCount) {
                                length = byteCount;
                            }
                            length = this.voiceClient.getInputStream().read(audioData, 0, length);
                            if (length < 0) {
                                throw new EOFException();
                            }
                            this.sourceLine.write(audioData, 0, length);
                        }
                    }
                    else {
                        Thread.sleep(20L);
                    }
                    continue;
                }
                catch (final EOFException eof) {
                    Mekanism.logger.error("VoiceServer: Unexpected input EOF Exception occurred.");
                }
                catch (final InterruptedException e) {}
                catch (final Exception e2) {
                    Mekanism.logger.error((Object)e2);
                    continue;
                }
                break;
            }
        }
        catch (final Exception e3) {
            Mekanism.logger.error("VoiceServer: Error while running client output thread.", (Throwable)e3);
        }
    }
    
    public void close() {
        this.sourceLine.flush();
        this.sourceLine.close();
    }
}
