// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.entity.Entity;

public class ExtraBotanyNetwork extends NetworkWrapper
{
    public static ExtraBotanyNetwork instance;
    
    public ExtraBotanyNetwork() {
        super("extrabotany");
    }
    
    public void setup() {
        this.registerPacketClient(FluidUpdatePacket.class);
        this.registerPacketClient(SpecialParticlePacket.class);
        this.registerPacketServer(PacketLeftClick.class);
        this.registerPacketServer(PacketLeftClickCopy.class);
        this.registerPacketServer(PacketLeftClickJingwei.class);
        this.registerPacketServer(PacketLeftClickSpear.class);
        this.registerPacketServer(PacketLeftClickFractal.class);
        this.registerPacketClient(PacketCursor.class);
    }
    
    public static void sendPacket(final Entity player, final Packet<?> packet) {
        if (player instanceof EntityPlayerMP && ((EntityPlayerMP)player).field_71135_a != null) {
            ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)packet);
        }
    }
    
    public static void sendToAll(final AbstractPacket packet) {
        ExtraBotanyNetwork.instance.network.sendToAll((IMessage)packet);
    }
    
    public static void sendTo(final AbstractPacket packet, final EntityPlayerMP player) {
        ExtraBotanyNetwork.instance.network.sendTo((IMessage)packet, player);
    }
    
    public static void sendToAllAround(final AbstractPacket packet, final NetworkRegistry.TargetPoint point) {
        ExtraBotanyNetwork.instance.network.sendToAllAround((IMessage)packet, point);
    }
    
    public static void sendToDimension(final AbstractPacket packet, final int dimensionId) {
        ExtraBotanyNetwork.instance.network.sendToDimension((IMessage)packet, dimensionId);
    }
    
    public static void sendToServer(final AbstractPacket packet) {
        ExtraBotanyNetwork.instance.network.sendToServer((IMessage)packet);
    }
    
    public static void sendToClients(final WorldServer world, final BlockPos pos, final AbstractPacket packet) {
        final Chunk chunk = world.func_175726_f(pos);
        for (final EntityPlayer player : world.field_73010_i) {
            if (!(player instanceof EntityPlayerMP)) {
                continue;
            }
            final EntityPlayerMP playerMP = (EntityPlayerMP)player;
            if (!world.func_184164_w().func_72694_a(playerMP, chunk.field_76635_g, chunk.field_76647_h)) {
                continue;
            }
            sendTo(packet, playerMP);
        }
    }
    
    static {
        ExtraBotanyNetwork.instance = new ExtraBotanyNetwork();
    }
}
