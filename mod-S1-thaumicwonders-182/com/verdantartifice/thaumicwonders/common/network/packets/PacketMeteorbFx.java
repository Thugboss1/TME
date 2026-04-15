// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import thaumcraft.client.fx.FXDispatcher;
import java.awt.Color;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketMeteorbFx implements IMessage
{
    protected BlockPos source;
    protected int color;
    
    public PacketMeteorbFx() {
        this.source = null;
        this.color = 0;
    }
    
    public PacketMeteorbFx(final BlockPos source, final int color) {
        this.source = source;
        this.color = color;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.source = BlockPos.func_177969_a(buf.readLong());
        this.color = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.source.func_177986_g());
        buf.writeInt(this.color);
    }
    
    public static class Handler implements IMessageHandler<PacketMeteorbFx, IMessage>
    {
        public IMessage onMessage(final PacketMeteorbFx message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketMeteorbFx message, final MessageContext ctx) {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            final BlockPos targetPos = new BlockPos(message.source.func_177958_n(), world.func_72940_L(), message.source.func_177952_p());
            final Color color = new Color(message.color);
            final float r = color.getRed() / 255.0f;
            final float g = color.getGreen() / 255.0f;
            final float b = color.getBlue() / 255.0f;
            FXDispatcher.INSTANCE.arcBolt(message.source.func_177958_n() + 0.5, message.source.func_177956_o() + 0.5, message.source.func_177952_p() + 0.5, targetPos.func_177958_n() + 0.5, targetPos.func_177956_o() - 0.5, targetPos.func_177952_p() + 0.5, r, g, b, 0.6f);
        }
    }
}
