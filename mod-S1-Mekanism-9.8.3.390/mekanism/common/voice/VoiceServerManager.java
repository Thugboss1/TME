// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.voice;

import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import mekanism.common.config.MekanismConfig;
import mekanism.common.Mekanism;
import java.util.HashSet;
import java.net.ServerSocket;
import java.util.Set;

public class VoiceServerManager
{
    private Set<VoiceConnection> connections;
    private ServerSocket serverSocket;
    private Thread listenThread;
    private boolean foundLocal;
    private boolean running;
    
    public VoiceServerManager() {
        this.connections = new HashSet<VoiceConnection>();
        this.foundLocal = false;
    }
    
    public void start() {
        Mekanism.logger.info("VoiceServer: Starting up server...");
        try {
            this.running = true;
            this.serverSocket = new ServerSocket(MekanismConfig.current().general.VOICE_PORT.val());
            (this.listenThread = new ListenThread()).start();
        }
        catch (final Exception ex) {}
    }
    
    public void stop() {
        try {
            Mekanism.logger.info("VoiceServer: Shutting down server...");
            try {
                this.listenThread.interrupt();
            }
            catch (final Exception ex) {}
            this.foundLocal = false;
            try {
                this.serverSocket.close();
                this.serverSocket = null;
            }
            catch (final Exception ex2) {}
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while shutting down server.", (Throwable)e);
        }
        this.running = false;
    }
    
    public void removeConnection(final VoiceConnection connection) {
        this.connections.remove(connection);
    }
    
    public boolean isFoundLocal() {
        return this.foundLocal;
    }
    
    public void setFoundLocal(final boolean found) {
        this.foundLocal = found;
    }
    
    public void sendToPlayers(final short byteCount, final byte[] audioData, final VoiceConnection connection) {
        if (connection.getPlayer() == null) {
            return;
        }
        final int channel = connection.getCurrentChannel();
        if (channel == 0) {
            return;
        }
        for (final VoiceConnection iterConn : this.connections) {
            if (iterConn.getPlayer() != null && iterConn != connection && iterConn.canListen(channel)) {
                iterConn.sendToPlayer(byteCount, audioData, connection);
            }
        }
    }
    
    private class ListenThread extends Thread
    {
        private ListenThread() {
            this.setDaemon(true);
            this.setName("VoiceServer Listen Thread");
        }
        
        @Override
        public void run() {
            while (VoiceServerManager.this.running) {
                try {
                    final Socket s = VoiceServerManager.this.serverSocket.accept();
                    final VoiceConnection connection = new VoiceConnection(s);
                    connection.start();
                    VoiceServerManager.this.connections.add(connection);
                    Mekanism.logger.info("VoiceServer: Accepted new connection.");
                }
                catch (final SocketException | NullPointerException ex) {}
                catch (final Exception e) {
                    Mekanism.logger.error("VoiceServer: Error while accepting connection.", (Throwable)e);
                }
            }
        }
    }
}
