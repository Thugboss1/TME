// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumHand;
import mekanism.api.Coord4D;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.security.ISecurityItem;
import mekanism.common.security.ISecurityTile;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketSecurityMode implements IMessageHandler<SecurityModeMessage, IMessage>
{
    public IMessage onMessage(final SecurityModeMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (message.packetType == SecurityPacketType.BLOCK) {
                final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
                if (tileEntity instanceof ISecurityTile) {
                    final UUID owner = ((ISecurityTile)tileEntity).getSecurity().getOwnerUUID();
                    if (owner != null && player.func_110124_au().equals(owner)) {
                        ((ISecurityTile)tileEntity).getSecurity().setMode(message.value);
                        tileEntity.func_70296_d();
                    }
                }
            }
            else {
                final ItemStack stack = player.func_184586_b(message.currentHand);
                if (stack.func_77973_b() instanceof ISecurityItem) {
                    ((ISecurityItem)stack.func_77973_b()).setSecurity(stack, message.value);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public enum SecurityPacketType
    {
        BLOCK, 
        ITEM;
    }
    
    public static class SecurityModeMessage implements IMessage
    {
        public SecurityPacketType packetType;
        public Coord4D coord4D;
        public EnumHand currentHand;
        public ISecurityTile.SecurityMode value;
        
        public SecurityModeMessage() {
        }
        
        public SecurityModeMessage(final Coord4D coord, final ISecurityTile.SecurityMode control) {
            this.packetType = SecurityPacketType.BLOCK;
            this.coord4D = coord;
            this.value = control;
        }
        
        public SecurityModeMessage(final EnumHand hand, final ISecurityTile.SecurityMode control) {
            this.packetType = SecurityPacketType.ITEM;
            this.currentHand = hand;
            this.value = control;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            if (this.packetType == SecurityPacketType.BLOCK) {
                this.coord4D.write(dataStream);
            }
            else {
                dataStream.writeInt(this.currentHand.ordinal());
            }
            dataStream.writeInt(this.value.ordinal());
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = SecurityPacketType.values()[dataStream.readInt()];
            if (this.packetType == SecurityPacketType.BLOCK) {
                this.coord4D = Coord4D.read(dataStream);
            }
            else {
                this.currentHand = EnumHand.values()[dataStream.readInt()];
            }
            this.value = ISecurityTile.SecurityMode.values()[dataStream.readInt()];
        }
    }
}
