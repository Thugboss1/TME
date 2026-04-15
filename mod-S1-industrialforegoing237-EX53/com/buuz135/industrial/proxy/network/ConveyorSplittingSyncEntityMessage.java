// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.network;

import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorSplittingUpgrade;
import com.buuz135.industrial.api.conveyor.ConveyorUpgrade;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ConveyorSplittingSyncEntityMessage implements IMessage
{
    private BlockPos pos;
    private int entityID;
    private EnumFacing facingCurrent;
    
    public ConveyorSplittingSyncEntityMessage(final BlockPos pos, final int entityID, final EnumFacing facingCurrent) {
        this.pos = pos;
        this.entityID = entityID;
        this.facingCurrent = facingCurrent;
    }
    
    public ConveyorSplittingSyncEntityMessage() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        this.pos = buffer.func_179259_c();
        this.entityID = buffer.readInt();
        this.facingCurrent = (EnumFacing)buffer.func_179257_a((Class)EnumFacing.class);
    }
    
    public void toBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        buffer.func_179255_a(this.pos);
        buffer.writeInt(this.entityID);
        buffer.func_179249_a((Enum)this.facingCurrent);
    }
    
    public static class Handler implements IMessageHandler<ConveyorSplittingSyncEntityMessage, IMessage>
    {
        public IMessage onMessage(final ConveyorSplittingSyncEntityMessage message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final TileEntity entity = Minecraft.func_71410_x().field_71439_g.field_70170_p.func_175625_s(message.pos);
                if (entity instanceof TileEntityConveyor && ((TileEntityConveyor)entity).hasUpgrade(message.facingCurrent)) {
                    final ConveyorUpgrade upgrade = ((TileEntityConveyor)entity).getUpgradeMap().get(message.facingCurrent);
                    if (upgrade instanceof ConveyorSplittingUpgrade) {
                        ((ConveyorSplittingUpgrade)upgrade).handlingEntities.add(message.entityID);
                    }
                    ((TileEntityConveyor)entity).getEntityFilter().add(message.entityID);
                }
                return;
            });
            return null;
        }
    }
}
