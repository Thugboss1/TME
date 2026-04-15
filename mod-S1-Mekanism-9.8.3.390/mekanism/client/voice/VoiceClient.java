// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.voice;

import java.net.ConnectException;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import mekanism.common.config.MekanismConfig;
import mekanism.common.Mekanism;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.sound.sampled.AudioFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class VoiceClient extends Thread
{
    private AudioFormat format;
    private VoiceOutput outputThread;
    private VoiceInput inputThread;
    private DataOutputStream output;
    private DataInputStream input;
    private boolean running;
    private Socket socket;
    private String ip;
    
    public VoiceClient(final String s) {
        this.format = new AudioFormat(16000.0f, 16, 1, true, true);
        this.ip = s;
    }
    
    @Override
    public void run() {
        Mekanism.logger.info("VoiceServer: Starting client connection...");
        try {
            this.socket = new Socket(this.ip, MekanismConfig.current().general.VOICE_PORT.val());
            this.running = true;
            this.input = new DataInputStream(new BufferedInputStream(this.socket.getInputStream()));
            this.output = new DataOutputStream(new BufferedOutputStream(this.socket.getOutputStream()));
            (this.outputThread = new VoiceOutput(this)).start();
            (this.inputThread = new VoiceInput(this)).start();
            Mekanism.logger.info("VoiceServer: Successfully connected to server.");
        }
        catch (final ConnectException e) {
            Mekanism.logger.error("VoiceServer: Server's VoiceServer is disabled.");
        }
        catch (final Exception e2) {
            Mekanism.logger.error("VoiceServer: Error while starting client connection.", (Throwable)e2);
        }
    }
    
    public void disconnect() {
        Mekanism.logger.info("VoiceServer: Stopping client connection...");
        try {
            if (this.inputThread != null) {
                this.inputThread.interrupt();
                this.inputThread.close();
            }
            if (this.outputThread != null) {
                this.outputThread.interrupt();
                this.outputThread.close();
            }
            if (this.output != null) {
                this.output.close();
            }
            if (this.input != null) {
                this.input.close();
            }
            if (this.socket != null) {
                this.socket.close();
            }
            this.interrupt();
            this.running = false;
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while stopping client connection.", (Throwable)e);
        }
    }
    
    public boolean isRunning() {
        return this.running;
    }
    
    public DataOutputStream getOutputStream() {
        return this.output;
    }
    
    public DataInputStream getInputStream() {
        return this.input;
    }
    
    public AudioFormat getAudioFormat() {
        return this.format;
    }
}
