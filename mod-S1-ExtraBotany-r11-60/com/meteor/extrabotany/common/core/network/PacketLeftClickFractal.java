// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.common.item.relic.ItemFirstFractal;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;

public class PacketLeftClickFractal extends AbstractPacketThreadsafe
{
    @Override
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
    }
    
    @Override
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        final EntityPlayerMP player = netHandler.field_147369_b;
        player.field_71133_b.func_152344_a(() -> ((ItemFirstFractal)ModItems.firstfractal).trySpawnPhantomSword((EntityPlayer)player, null));
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
}
