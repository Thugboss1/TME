// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.network;

import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ConveyorButtonInteractMessage implements IMessage
{
    private BlockPos pos;
    private int buttonId;
    private EnumFacing facing;
    private NBTTagCompound compound;
    
    public ConveyorButtonInteractMessage(final BlockPos pos, final int buttonId, final EnumFacing facing, final NBTTagCompound compound) {
        this.pos = pos;
        this.buttonId = buttonId;
        this.facing = facing;
        this.compound = compound;
    }
    
    public ConveyorButtonInteractMessage() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        this.pos = buffer.func_179259_c();
        this.buttonId = buffer.readInt();
        this.facing = (EnumFacing)buffer.func_179257_a((Class)EnumFacing.class);
        try {
            this.compound = buffer.func_150793_b();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        buffer.func_179255_a(this.pos);
        buffer.writeInt(this.buttonId);
        buffer.func_179249_a((Enum)this.facing);
        buffer.func_150786_a(this.compound);
    }
    
    public static class Handler implements IMessageHandler<ConveyorButtonInteractMessage, IMessage>
    {
        public IMessage onMessage(final ConveyorButtonInteractMessage message, final MessageContext ctx) {
            ctx.getServerHandler().field_147369_b.func_184102_h().func_152344_a(() -> {
                final BlockPos pos = message.pos;
                final TileEntity entity = ctx.getServerHandler().field_147369_b.func_71121_q().func_175625_s(pos);
                if (entity instanceof TileEntityConveyor && ((TileEntityConveyor)entity).hasUpgrade(message.facing)) {
                    ((TileEntityConveyor)entity).getUpgradeMap().get(message.facing).handleButtonInteraction(message.buttonId, message.compound);
                }
                return;
            });
            return null;
        }
    }
}
