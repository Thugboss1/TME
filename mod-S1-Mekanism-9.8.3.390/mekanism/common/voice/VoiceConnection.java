// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.voice;

import mekanism.common.item.ItemWalkieTalkie;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.ArrayList;
import mekanism.common.Mekanism;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.UUID;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import net.minecraft.server.MinecraftServer;

public class VoiceConnection extends Thread
{
    private MinecraftServer server;
    private DataOutputStream output;
    private DataInputStream input;
    private boolean open;
    private Socket socket;
    private UUID uuid;
    
    public VoiceConnection(final Socket s) {
        this.server = FMLCommonHandler.instance().getMinecraftServerInstance();
        this.open = true;
        this.socket = s;
    }
    
    @Override
    public void run() {
        try {
            this.input = new DataInputStream(new BufferedInputStream(this.socket.getInputStream()));
            this.output = new DataOutputStream(new BufferedOutputStream(this.socket.getOutputStream()));
            synchronized (Mekanism.voiceManager) {
                int retryCount = 0;
                while (this.uuid == null && retryCount <= 100) {
                    try {
                        final List<EntityPlayerMP> l = Collections.synchronizedList(new ArrayList<EntityPlayerMP>(this.server.func_184103_al().func_181057_v()));
                        for (final EntityPlayerMP playerMP : l) {
                            final String playerIP = playerMP.func_71114_r();
                            if (!this.server.func_71262_S() && playerIP.equals("local") && !Mekanism.voiceManager.isFoundLocal()) {
                                Mekanism.voiceManager.setFoundLocal(true);
                                this.uuid = playerMP.func_110124_au();
                                break;
                            }
                            if (playerIP.equals(this.socket.getInetAddress().getHostAddress())) {
                                this.uuid = playerMP.func_110124_au();
                                break;
                            }
                        }
                        ++retryCount;
                        Thread.sleep(50L);
                    }
                    catch (final Exception ex) {}
                }
                if (this.uuid == null) {
                    Mekanism.logger.error("VoiceServer: Unable to trace connection's IP address.");
                    this.kill();
                    return;
                }
                Mekanism.logger.info("VoiceServer: Traced IP in " + retryCount + " attempts.");
            }
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while starting server-based connection.", (Throwable)e);
            this.open = false;
        }
        new Thread(() -> {
            while (this.open) {
                try {
                    final short byteCount = this.input.readShort();
                    final byte[] audioData = new byte[byteCount];
                    this.input.readFully(audioData);
                    if (byteCount > 0) {
                        Mekanism.voiceManager.sendToPlayers(byteCount, audioData, this);
                    }
                    else {
                        continue;
                    }
                }
                catch (final Exception e2) {
                    this.open = false;
                }
            }
            if (!this.open) {
                this.kill();
            }
        }).start();
    }
    
    private void kill() {
        try {
            if (this.input != null) {
                this.input.close();
            }
            if (this.output != null) {
                this.output.close();
            }
            if (this.socket != null) {
                this.socket.close();
            }
            Mekanism.voiceManager.removeConnection(this);
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while stopping server-based connection.", (Throwable)e);
        }
    }
    
    public void sendToPlayer(final short byteCount, final byte[] audioData, final VoiceConnection connection) {
        if (!this.open) {
            this.kill();
        }
        try {
            this.output.writeShort(byteCount);
            this.output.write(audioData);
            this.output.flush();
        }
        catch (final Exception e) {
            Mekanism.logger.error("VoiceServer: Error while sending data to player.", (Throwable)e);
        }
    }
    
    public boolean canListen(final int channel) {
        return this.getPlayer().field_71071_by.field_70462_a.stream().anyMatch(itemStack -> this.canListen(channel, itemStack)) || this.getPlayer().field_71071_by.field_184439_c.stream().anyMatch(itemStack -> this.canListen(channel, itemStack));
    }
    
    private boolean canListen(final int channel, final ItemStack itemStack) {
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemWalkieTalkie) {
            final ItemWalkieTalkie walkieTalkie = (ItemWalkieTalkie)itemStack.func_77973_b();
            return walkieTalkie.getOn(itemStack) && walkieTalkie.getChannel(itemStack) == channel;
        }
        return false;
    }
    
    public int getCurrentChannel() {
        final ItemStack itemStack = this.getPlayer().field_71071_by.func_70448_g();
        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemWalkieTalkie) {
            final ItemWalkieTalkie walkieTalkie = (ItemWalkieTalkie)itemStack.func_77973_b();
            if (walkieTalkie.getOn(itemStack)) {
                return walkieTalkie.getChannel(itemStack);
            }
        }
        return 0;
    }
    
    public EntityPlayerMP getPlayer() {
        return this.server.func_184103_al().func_177451_a(this.uuid);
    }
}
