// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOreDivinerStop implements IMessage
{
    protected BlockPos origin;
    
    public PacketOreDivinerStop() {
        this.origin = null;
    }
    
    public PacketOreDivinerStop(final BlockPos origin) {
        this.origin = origin;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.origin = BlockPos.func_177969_a(buf.readLong());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.origin.func_177986_g());
    }
    
    public static class Handler implements IMessageHandler<PacketOreDivinerStop, IMessage>
    {
        public IMessage onMessage(final PacketOreDivinerStop message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketOreDivinerStop message, final MessageContext ctx) {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            final TileEntity tile = world.func_175625_s(message.origin);
            if (tile != null && tile instanceof TileOreDiviner) {
                ((TileOreDiviner)tile).setTarget(null);
            }
        }
    }
}
