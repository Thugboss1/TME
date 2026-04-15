// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import javax.annotation.Nonnull;
import java.util.UUID;
import mekanism.api.Range4D;
import mekanism.api.Coord4D;
import net.minecraft.util.math.BlockPos;
import mekanism.common.base.ITileNetwork;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketFreeRunnerData;
import mekanism.common.network.PacketSecurityUpdate;
import mekanism.common.network.PacketEntityMove;
import mekanism.common.network.PacketDropperUse;
import mekanism.common.network.PacketFlamethrowerData;
import mekanism.common.network.PacketContainerEditMode;
import mekanism.common.network.PacketBoxBlacklist;
import mekanism.common.network.PacketConfigSync;
import mekanism.common.network.PacketScubaTankData;
import mekanism.common.network.PacketKey;
import mekanism.common.network.PacketJetpackData;
import mekanism.common.network.PacketDigitalMinerGui;
import mekanism.common.network.PacketSimpleGui;
import mekanism.common.network.PacketConfigurationUpdate;
import mekanism.common.network.PacketEditFilter;
import mekanism.common.network.PacketNewFilter;
import mekanism.common.network.PacketLogisticalSorterGui;
import mekanism.common.network.PacketRedstoneControl;
import mekanism.common.network.PacketRemoveUpgrade;
import mekanism.common.network.PacketPortableTeleporter;
import mekanism.common.network.PacketSecurityMode;
import mekanism.common.network.PacketOredictionificatorGui;
import mekanism.common.network.PacketDataRequest;
import mekanism.common.network.PacketPortalFX;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.network.PacketItemStack;
import mekanism.common.network.PacketTransmitterUpdate;
import net.minecraftforge.fml.relauncher.Side;
import mekanism.common.network.PacketRobit;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.util.Arrays;
import net.minecraft.util.NonNullList;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler
{
    public SimpleNetworkWrapper netHandler;
    
    public PacketHandler() {
        this.netHandler = NetworkRegistry.INSTANCE.newSimpleChannel("MEK");
    }
    
    public static void encode(final Object[] dataValues, final ByteBuf output) {
        for (final Object data : dataValues) {
            if (data instanceof Byte) {
                output.writeByte((int)(byte)data);
            }
            else if (data instanceof Integer) {
                output.writeInt((int)data);
            }
            else if (data instanceof Short) {
                output.writeShort((int)(short)data);
            }
            else if (data instanceof Long) {
                output.writeLong((long)data);
            }
            else if (data instanceof Boolean) {
                output.writeBoolean((boolean)data);
            }
            else if (data instanceof Double) {
                output.writeDouble((double)data);
            }
            else if (data instanceof Float) {
                output.writeFloat((float)data);
            }
            else if (data instanceof String) {
                writeString(output, (String)data);
            }
            else if (data instanceof EnumFacing) {
                output.writeInt(((EnumFacing)data).ordinal());
            }
            else if (data instanceof ItemStack) {
                writeStack(output, (ItemStack)data);
            }
            else if (data instanceof NBTTagCompound) {
                writeNBT(output, (NBTTagCompound)data);
            }
            else if (data instanceof int[]) {
                for (final int i : (int[])data) {
                    output.writeInt(i);
                }
            }
            else if (data instanceof byte[]) {
                for (final byte b : (byte[])data) {
                    output.writeByte((int)b);
                }
            }
            else if (data instanceof ArrayList) {
                encode(((ArrayList)data).toArray(), output);
            }
            else {
                if (!(data instanceof NonNullList)) {
                    throw new RuntimeException("Un-encodable data passed to encode(): " + data + ", full data: " + Arrays.toString(dataValues));
                }
                encode(((NonNullList)data).toArray(), output);
            }
        }
    }
    
    public static void writeString(final ByteBuf output, final String s) {
        ByteBufUtils.writeUTF8String(output, s);
    }
    
    public static String readString(final ByteBuf input) {
        return ByteBufUtils.readUTF8String(input);
    }
    
    public static void writeStack(final ByteBuf output, final ItemStack stack) {
        ByteBufUtils.writeItemStack(output, stack);
    }
    
    public static ItemStack readStack(final ByteBuf input) {
        return ByteBufUtils.readItemStack(input);
    }
    
    public static void writeNBT(final ByteBuf output, final NBTTagCompound nbtTags) {
        ByteBufUtils.writeTag(output, nbtTags);
    }
    
    public static NBTTagCompound readNBT(final ByteBuf input) {
        return ByteBufUtils.readTag(input);
    }
    
    public static void log(final String log) {
        if (MekanismConfig.current().general.logPackets.val()) {
            Mekanism.logger.info(log);
        }
    }
    
    public static EntityPlayer getPlayer(final MessageContext context) {
        return Mekanism.proxy.getPlayer(context);
    }
    
    public static void handlePacket(final Runnable runnable, final EntityPlayer player) {
        Mekanism.proxy.handlePacket(runnable, player);
    }
    
    public void initialize() {
        this.netHandler.registerMessage((Class)PacketRobit.class, (Class)PacketRobit.RobitMessage.class, 0, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketTransmitterUpdate.class, (Class)PacketTransmitterUpdate.TransmitterUpdateMessage.class, 1, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketItemStack.class, (Class)PacketItemStack.ItemStackMessage.class, 4, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketTileEntity.class, (Class)PacketTileEntity.TileEntityMessage.class, 5, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketTileEntity.class, (Class)PacketTileEntity.TileEntityMessage.class, 5, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketPortalFX.class, (Class)PacketPortalFX.PortalFXMessage.class, 6, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketDataRequest.class, (Class)PacketDataRequest.DataRequestMessage.class, 7, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketOredictionificatorGui.class, (Class)PacketOredictionificatorGui.OredictionificatorGuiMessage.class, 8, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketOredictionificatorGui.class, (Class)PacketOredictionificatorGui.OredictionificatorGuiMessage.class, 8, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketSecurityMode.class, (Class)PacketSecurityMode.SecurityModeMessage.class, 9, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketPortableTeleporter.class, (Class)PacketPortableTeleporter.PortableTeleporterMessage.class, 10, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketPortableTeleporter.class, (Class)PacketPortableTeleporter.PortableTeleporterMessage.class, 10, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketRemoveUpgrade.class, (Class)PacketRemoveUpgrade.RemoveUpgradeMessage.class, 11, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketRedstoneControl.class, (Class)PacketRedstoneControl.RedstoneControlMessage.class, 12, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketLogisticalSorterGui.class, (Class)PacketLogisticalSorterGui.LogisticalSorterGuiMessage.class, 14, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketLogisticalSorterGui.class, (Class)PacketLogisticalSorterGui.LogisticalSorterGuiMessage.class, 14, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketNewFilter.class, (Class)PacketNewFilter.NewFilterMessage.class, 15, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketEditFilter.class, (Class)PacketEditFilter.EditFilterMessage.class, 16, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketConfigurationUpdate.class, (Class)PacketConfigurationUpdate.ConfigurationUpdateMessage.class, 17, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketSimpleGui.class, (Class)PacketSimpleGui.SimpleGuiMessage.class, 18, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketSimpleGui.class, (Class)PacketSimpleGui.SimpleGuiMessage.class, 18, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketDigitalMinerGui.class, (Class)PacketDigitalMinerGui.DigitalMinerGuiMessage.class, 19, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketDigitalMinerGui.class, (Class)PacketDigitalMinerGui.DigitalMinerGuiMessage.class, 19, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketJetpackData.class, (Class)PacketJetpackData.JetpackDataMessage.class, 20, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketJetpackData.class, (Class)PacketJetpackData.JetpackDataMessage.class, 20, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketKey.class, (Class)PacketKey.KeyMessage.class, 21, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketScubaTankData.class, (Class)PacketScubaTankData.ScubaTankDataMessage.class, 22, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketScubaTankData.class, (Class)PacketScubaTankData.ScubaTankDataMessage.class, 22, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketConfigSync.class, (Class)PacketConfigSync.ConfigSyncMessage.class, 23, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketBoxBlacklist.class, (Class)PacketBoxBlacklist.BoxBlacklistMessage.class, 24, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketContainerEditMode.class, (Class)PacketContainerEditMode.ContainerEditModeMessage.class, 26, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketFlamethrowerData.class, (Class)PacketFlamethrowerData.FlamethrowerDataMessage.class, 27, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketFlamethrowerData.class, (Class)PacketFlamethrowerData.FlamethrowerDataMessage.class, 27, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketDropperUse.class, (Class)PacketDropperUse.DropperUseMessage.class, 28, Side.SERVER);
        this.netHandler.registerMessage((Class)PacketEntityMove.class, (Class)PacketEntityMove.EntityMoveMessage.class, 29, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketSecurityUpdate.class, (Class)PacketSecurityUpdate.SecurityUpdateMessage.class, 30, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketFreeRunnerData.class, (Class)PacketFreeRunnerData.FreeRunnerDataMessage.class, 31, Side.CLIENT);
        this.netHandler.registerMessage((Class)PacketFreeRunnerData.class, (Class)PacketFreeRunnerData.FreeRunnerDataMessage.class, 31, Side.SERVER);
    }
    
    public void sendTo(final IMessage message, final EntityPlayerMP player) {
        this.netHandler.sendTo(message, player);
    }
    
    public void sendToAll(final IMessage message) {
        this.netHandler.sendToAll(message);
    }
    
    public void sendToAllAround(final IMessage message, final NetworkRegistry.TargetPoint point) {
        this.netHandler.sendToAllAround(message, point);
    }
    
    public void sendToDimension(final IMessage message, final int dimensionId) {
        this.netHandler.sendToDimension(message, dimensionId);
    }
    
    public void sendToServer(final IMessage message) {
        this.netHandler.sendToServer(message);
    }
    
    public void sendToCuboid(final IMessage message, final AxisAlignedBB cuboid, final int dimId) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server != null && cuboid != null) {
            for (final EntityPlayerMP player : server.func_184103_al().func_181057_v()) {
                if (player.field_71093_bK == dimId && cuboid.func_72318_a(new Vec3d(player.field_70165_t, player.field_70163_u, player.field_70161_v))) {
                    this.sendTo(message, player);
                }
            }
        }
    }
    
    public <TILE extends TileEntity & ITileNetwork> void sendUpdatePacket(final TILE tile) {
        this.sendToAllTracking((IMessage)new PacketTileEntity.TileEntityMessage((TILE)tile), tile);
    }
    
    public void sendToAllTracking(final IMessage message, final TileEntity tile) {
        final BlockPos pos = tile.func_174877_v();
        this.sendToAllTracking(message, tile.func_145831_w().field_73011_w.getDimension(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public void sendToAllTracking(final IMessage message, final Coord4D point) {
        this.sendToAllTracking(message, point.dimensionId, point.x, point.y, point.z);
    }
    
    public void sendToAllTracking(final IMessage message, final int dimension, final double x, final double y, final double z) {
        this.sendToAllTracking(message, new NetworkRegistry.TargetPoint(dimension, x, y, z, 1.0));
    }
    
    public void sendToAllTracking(final IMessage message, final NetworkRegistry.TargetPoint point) {
        this.netHandler.sendToAllTracking(message, point);
    }
    
    public void sendToReceivers(final IMessage message, final Range4D range) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server != null) {
            for (final EntityPlayerMP player : server.func_184103_al().func_181057_v()) {
                if (range.hasPlayerInRange(player)) {
                    this.sendTo(message, player);
                }
            }
        }
    }
    
    @Nonnull
    public static UUID readUUID(final ByteBuf dataStream) {
        return new UUID(dataStream.readLong(), dataStream.readLong());
    }
    
    public static void writeUUID(final ByteBuf dataStream, final UUID uuid) {
        dataStream.writeLong(uuid.getMostSignificantBits());
        dataStream.writeLong(uuid.getLeastSignificantBits());
    }
}
