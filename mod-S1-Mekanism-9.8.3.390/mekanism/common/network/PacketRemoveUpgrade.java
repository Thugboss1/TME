// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Upgrade;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.common.base.IUpgradeTile;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketRemoveUpgrade implements IMessageHandler<RemoveUpgradeMessage, IMessage>
{
    public IMessage onMessage(final RemoveUpgradeMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
            if (tileEntity instanceof IUpgradeTile && tileEntity instanceof TileEntityBasicBlock) {
                final IUpgradeTile upgradeTile = (IUpgradeTile)tileEntity;
                final Upgrade upgrade = Upgrade.values()[message.upgradeType];
                if (upgradeTile.getComponent().getUpgrades(upgrade) > 0 && player.field_71071_by.func_70441_a(upgrade.getStack())) {
                    upgradeTile.getComponent().removeUpgrade(upgrade);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public static class RemoveUpgradeMessage implements IMessage
    {
        public Coord4D coord4D;
        public int upgradeType;
        
        public RemoveUpgradeMessage() {
        }
        
        public RemoveUpgradeMessage(final Coord4D coord, final int type) {
            this.coord4D = coord;
            this.upgradeType = type;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            dataStream.writeInt(this.upgradeType);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.upgradeType = dataStream.readInt();
        }
    }
}
