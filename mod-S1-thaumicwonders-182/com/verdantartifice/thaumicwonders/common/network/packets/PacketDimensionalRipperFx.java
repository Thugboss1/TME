// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import java.awt.Color;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.blocks.IBlockFacing;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketDimensionalRipperFx implements IMessage
{
    protected BlockPos source;
    protected BlockPos target;
    
    public PacketDimensionalRipperFx() {
        this.source = null;
        this.target = null;
    }
    
    public PacketDimensionalRipperFx(final BlockPos source, final BlockPos target) {
        this.source = source;
        this.target = target;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.source = BlockPos.func_177969_a(buf.readLong());
        this.target = BlockPos.func_177969_a(buf.readLong());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.source.func_177986_g());
        buf.writeLong(this.target.func_177986_g());
    }
    
    public static class Handler implements IMessageHandler<PacketDimensionalRipperFx, IMessage>
    {
        public IMessage onMessage(final PacketDimensionalRipperFx message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketDimensionalRipperFx message, final MessageContext ctx) {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            final IBlockState state = world.func_180495_p(message.source);
            if (state.func_177230_c() instanceof IBlockFacing) {
                final EnumFacing blockFacing = (EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING);
                FXDispatcher.INSTANCE.beamBore(message.source.func_177958_n() + 0.5 + blockFacing.func_82601_c() / 2.0, message.source.func_177956_o() + 0.5 + blockFacing.func_96559_d() / 2.0, message.source.func_177952_p() + 0.5 + blockFacing.func_82599_e() / 2.0, message.target.func_177958_n() + 0.5, message.target.func_177956_o() + 0.5, message.target.func_177952_p() + 0.5, 1, Color.RED.getRGB(), false, 1.0f, (Object)null, 1);
            }
        }
    }
}
