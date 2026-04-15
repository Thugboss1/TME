// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import cofh.CoFHCore;
import cofh.core.gui.container.IAugmentableContainer;
import cofh.api.core.IFilterable;
import cofh.api.core.ISecurable;
import cofh.api.tileentity.ITransferControl;
import cofh.api.tileentity.IRedstoneControl;
import net.minecraft.entity.player.EntityPlayer;

public class PacketCore extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketCore.class);
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        try {
            final int type = this.getByte();
            switch (PacketTypes.values()[type]) {
                case RS_POWER_UPDATE: {
                    final BlockPos pos = this.getCoords();
                    if (player.field_70170_p.func_175667_e(pos)) {
                        final TileEntity tile = player.field_70170_p.func_175625_s(pos);
                        if (tile instanceof IRedstoneControl) {
                            final IRedstoneControl rs = (IRedstoneControl)tile;
                            rs.setPowered(this.getBool());
                        }
                    }
                    return;
                }
                case RS_CONFIG_UPDATE: {
                    final BlockPos pos = this.getCoords();
                    if (player.field_70170_p.func_175667_e(pos)) {
                        final TileEntity tile = player.field_70170_p.func_175625_s(pos);
                        if (tile instanceof IRedstoneControl) {
                            final IRedstoneControl rs = (IRedstoneControl)tile;
                            rs.setControl(IRedstoneControl.ControlMode.values()[this.getByte()]);
                        }
                    }
                    return;
                }
                case TRANSFER_UPDATE: {
                    final BlockPos pos = this.getCoords();
                    if (player.field_70170_p.func_175667_e(pos)) {
                        final TileEntity tile = player.field_70170_p.func_175625_s(pos);
                        if (tile instanceof ITransferControl) {
                            final ITransferControl transfer = (ITransferControl)tile;
                            transfer.setTransferIn(this.getBool());
                            transfer.setTransferOut(this.getBool());
                        }
                    }
                    return;
                }
                case SECURITY_UPDATE: {
                    if (player.field_71070_bA instanceof ISecurable) {
                        ((ISecurable)player.field_71070_bA).setAccess(ISecurable.AccessMode.values()[this.getByte()]);
                    }
                    return;
                }
                case FILTER_UPDATE: {
                    if (player.field_71070_bA instanceof IFilterable && isServer) {
                        ((IFilterable)player.field_71070_bA).setFlag(this.getInt(), this.getBool());
                    }
                    return;
                }
                case TAB_AUGMENT: {
                    if (player.field_71070_bA instanceof IAugmentableContainer) {
                        ((IAugmentableContainer)player.field_71070_bA).setAugmentLock(this.getBool());
                    }
                    return;
                }
                case CONFIG_SYNC: {
                    return;
                }
                default: {
                    CoFHCore.LOG.error("Unknown Packet! Internal: cofhcore; " + type);
                    break;
                }
            }
        }
        catch (final Exception e) {
            CoFHCore.LOG.error("Packet payload failure! Please check your config files!", (Throwable)e);
        }
    }
    
    public static void sendRSPowerUpdatePacketToClients(final IRedstoneControl rs, final World world, final BlockPos pos) {
        sendRSPowerUpdatePacketToClients(rs, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    private static void sendRSPowerUpdatePacketToClients(final IRedstoneControl rs, final World world, final int x, final int y, final int z) {
        PacketHandler.sendToAllAround(getPacket(PacketTypes.RS_POWER_UPDATE).addCoords(x, y, z).addBool(rs.isPowered()), world, x, y, z);
    }
    
    public static void sendRSConfigUpdatePacketToServer(final IRedstoneControl rs, final BlockPos pos) {
        sendRSConfigUpdatePacketToServer(rs, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    private static void sendRSConfigUpdatePacketToServer(final IRedstoneControl rs, final int x, final int y, final int z) {
        PacketHandler.sendToServer(getPacket(PacketTypes.RS_CONFIG_UPDATE).addCoords(x, y, z).addByte(rs.getControl().ordinal()));
    }
    
    public static void sendTransferUpdatePacketToServer(final ITransferControl transfer, final BlockPos pos) {
        sendTransferUpdatePacketToServer(transfer, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    private static void sendTransferUpdatePacketToServer(final ITransferControl transfer, final int x, final int y, final int z) {
        PacketHandler.sendToServer(getPacket(PacketTypes.TRANSFER_UPDATE).addCoords(x, y, z).addBool(transfer.getTransferIn()).addBool(transfer.getTransferOut()));
    }
    
    public static void sendSecurityPacketToServer(final ISecurable securable) {
        PacketHandler.sendToServer(getPacket(PacketTypes.SECURITY_UPDATE).addByte(securable.getAccess().ordinal()));
    }
    
    public static void sendFilterPacketToServer(final int flag, final boolean value) {
        PacketHandler.sendToServer(getPacket(PacketTypes.FILTER_UPDATE).addInt(flag).addBool(value));
    }
    
    public static void sendTabAugmentPacketToServer(final boolean lock) {
        PacketHandler.sendToServer(getPacket(PacketTypes.TAB_AUGMENT).addBool(lock));
    }
    
    public static void sendConfigSyncPacketToClient(final EntityPlayer player) {
    }
    
    public static PacketBase getPacket(final PacketTypes type) {
        return new PacketCore().addByte(type.ordinal());
    }
    
    public enum PacketTypes
    {
        RS_POWER_UPDATE, 
        RS_CONFIG_UPDATE, 
        TRANSFER_UPDATE, 
        SECURITY_UPDATE, 
        FILTER_UPDATE, 
        TAB_AUGMENT, 
        CONFIG_SYNC;
    }
}
