// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.network;

import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBufUtil;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class CountUpdateMessage implements IMessage
{
    private int x;
    private int y;
    private int z;
    private int slot;
    private int count;
    private boolean failed;
    
    public CountUpdateMessage() {
    }
    
    public CountUpdateMessage(final BlockPos pos, final int slot, final int count) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
        this.slot = slot;
        this.count = count;
    }
    
    public void fromBytes(final ByteBuf buf) {
        try {
            this.x = buf.readInt();
            this.y = buf.readShort();
            this.z = buf.readInt();
            this.slot = buf.readByte();
            this.count = buf.readInt();
        }
        catch (final IndexOutOfBoundsException e) {
            this.failed = true;
            StorageDrawers.log.error("CountUpdateMessage: Unexpected end of packet.\nMessage: " + ByteBufUtil.hexDump(buf, 0, buf.writerIndex()), (Throwable)e);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeShort(this.y);
        buf.writeInt(this.z);
        buf.writeByte(this.slot);
        buf.writeInt(this.count);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IMessageHandler<CountUpdateMessage, IMessage>
    {
        public IMessage onMessage(final CountUpdateMessage message, final MessageContext ctx) {
            if (!message.failed && ctx.side == Side.CLIENT) {
                final World world = (World)Minecraft.func_71410_x().field_71441_e;
                if (world != null) {
                    final BlockPos pos = new BlockPos(message.x, message.y, message.z);
                    final TileEntity tileEntity = world.func_175625_s(pos);
                    if (tileEntity instanceof TileEntityDrawers) {
                        ((TileEntityDrawers)tileEntity).clientUpdateCount(message.slot, message.count);
                    }
                }
            }
            return null;
        }
    }
    
    public static class HandlerStub implements IMessageHandler<CountUpdateMessage, IMessage>
    {
        public IMessage onMessage(final CountUpdateMessage message, final MessageContext ctx) {
            FMLLog.log("storagedrawers", Level.WARN, "CountUpdateMessage stub handler called.", new Object[0]);
            return null;
        }
    }
}
