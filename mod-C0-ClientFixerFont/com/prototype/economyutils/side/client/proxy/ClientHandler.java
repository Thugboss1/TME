// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.side.client.proxy;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.prototype.economyutils.common.network.packet.PacketResponse;
import com.prototype.economyutils.EconomyUtils;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ClientHandler
{
    private final String[] classes;
    private final int timeout;
    private int ticks;
    private int index;
    
    private ClientHandler(final String[] classes, final int timeout) {
        this.classes = classes;
        this.timeout = timeout;
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            if (Minecraft.func_71410_x().field_71439_g != null && this.index < this.classes.length) {
                if (this.ticks++ >= this.timeout) {
                    this.ticks = 0;
                    if (clazz$random(this.classes[this.index])) {
                        MinecraftForge.EVENT_BUS.unregister((Object)this);
                        return;
                    }
                    ++this.index;
                }
            }
            else {
                MinecraftForge.EVENT_BUS.unregister((Object)this);
            }
        }
    }
    
    public static void post(final String[] classes, final int timeout) {
        MinecraftForge.EVENT_BUS.register((Object)new ClientHandler(classes, timeout));
    }
    
    public static boolean clazz$random(final String clazz) {
        try {
            Class.forName(clazz);
            EconomyUtils.getNetworkManager().getChannel().sendToServer((IMessage)new PacketResponse(clazz));
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
