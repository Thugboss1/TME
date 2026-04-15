// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.client;

import assets.minecraft.optifine.proxy.HandshakeMsg;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import assets.minecraft.optifine.proxy.MapMsg;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import assets.minecraft.optifine.proxy.OutBoundMsg;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import assets.minecraft.optifine.proxy.Bounds;
import assets.minecraft.optifine.proxy.ProxyNetworkHandler;

public class NetworkHandler extends ProxyNetworkHandler
{
    private Bounds bounds;
    
    public NetworkHandler() {
        this.bounds = null;
    }
    
    @Override
    public void initialize() {
        super.initialize();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent event) {
        if (this.bounds != null) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            if (!minecraft.func_147113_T()) {
                final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                if (player != null) {
                    if (!this.bounds.inside(player.field_70165_t, player.field_70161_v)) {
                        this.channel.sendToServer((IMessage)new OutBoundMsg(player.field_70165_t, player.field_70161_v));
                    }
                }
                else {
                    this.bounds = null;
                }
            }
        }
    }
    
    @Override
    public void receiveMapMsg(final MapMsg msg, final MessageContext ctx) {
        this.bounds = msg.bounds;
    }
    
    @Override
    public void receiveOutBoundMsg(final OutBoundMsg message, final MessageContext ctx) {
    }
    
    @Override
    public void receiveHandshakeMsg(final HandshakeMsg msg, final MessageContext ctx) {
        new SysTimer(msg.stamp + 1000L) {
            @Override
            public void run() {
                NetworkHandler.this.getChannel().sendToServer((IMessage)msg);
            }
        }.start();
    }
}
