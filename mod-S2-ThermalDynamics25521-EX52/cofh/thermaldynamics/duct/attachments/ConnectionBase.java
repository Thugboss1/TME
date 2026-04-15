// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments;

import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.thermaldynamics.duct.attachments.filter.IFilterFluid;
import cofh.thermaldynamics.duct.attachments.filter.IFilterItems;
import cofh.thermaldynamics.duct.attachments.cover.CoverHoleRender;
import java.util.Iterator;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import cofh.thermaldynamics.ThermalDynamics;
import cofh.core.util.helpers.ServerHelper;
import cofh.thermaldynamics.gui.container.ContainerDuctConnection;
import cofh.thermaldynamics.gui.client.GuiDuctConnection;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketTileInfo;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.LinkedList;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.core.util.helpers.BlockHelper;
import codechicken.lib.vec.Cuboid6;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import cofh.api.core.IPortableData;
import cofh.thermaldynamics.duct.attachments.filter.IFilterAttachment;
import cofh.api.tileentity.IRedstoneControl;
import cofh.thermaldynamics.duct.Attachment;

public abstract class ConnectionBase extends Attachment implements IStuffable, IRedstoneControl, IFilterAttachment, IPortableData
{
    public boolean stuffed;
    public int type;
    public boolean isValidInput;
    public boolean isPowered;
    public IRedstoneControl.ControlMode rsMode;
    public FilterLogic filter;
    int prevFlag;
    
    public ConnectionBase(final TileGrid tile, final byte side) {
        super(tile, side);
        this.stuffed = false;
        this.type = 0;
        this.isPowered = false;
        this.rsMode = IRedstoneControl.ControlMode.HIGH;
        this.prevFlag = -1;
    }
    
    public ConnectionBase(final TileGrid tile, final byte side, final int type) {
        this(tile, side);
        this.type = type;
        this.filter = this.createFilterLogic();
    }
    
    public abstract void cacheTile(final TileEntity p0);
    
    public abstract void clearCache();
    
    public abstract boolean isValidTile(final TileEntity p0);
    
    public abstract FilterLogic createFilterLogic();
    
    public abstract boolean isServo();
    
    public abstract boolean isFilter();
    
    @SideOnly(Side.CLIENT)
    public String getInfo() {
        return null;
    }
    
    @Override
    public boolean isNode() {
        return true;
    }
    
    @Nonnull
    @Override
    public BlockDuct.ConnectionType getNeighborType() {
        return BlockDuct.ConnectionType.DUCT;
    }
    
    @Override
    public Cuboid6 getCuboid() {
        return TileGrid.subSelection[this.side].copy();
    }
    
    @Override
    public void checkSignal() {
        final boolean wasPowered = this.isPowered;
        this.isPowered = (this.rsMode.isDisabled() || this.rsMode.getState() == this.getPowerState());
        if (wasPowered != this.isPowered) {
            BlockHelper.callBlockUpdate(this.baseTile.func_145831_w(), this.baseTile.func_174877_v());
        }
    }
    
    @Override
    public void onNeighborChange() {
        super.onNeighborChange();
        final TileEntity adjacentTileEntity = BlockHelper.getAdjacentTileEntity((TileEntity)this.baseTile, (int)this.side);
        this.clearCache();
        final boolean wasValidInput = this.isValidInput;
        this.isValidInput = this.isValidTile(adjacentTileEntity);
        if (this.isValidInput) {
            this.cacheTile(adjacentTileEntity);
        }
        final boolean wasPowered = this.isPowered;
        this.isPowered = (this.rsMode.isDisabled() || this.rsMode.getState() == this.getPowerState());
        if (wasPowered != this.isPowered || this.isValidInput != wasValidInput) {
            BlockHelper.callBlockUpdate(this.baseTile.func_145831_w(), this.baseTile.func_174877_v());
        }
    }
    
    public boolean canAlterRS() {
        return false;
    }
    
    public boolean getPowerState() {
        return this.baseTile.isPowered();
    }
    
    @Override
    public boolean respondsToSignalum() {
        return true;
    }
    
    @Override
    public List<ItemStack> getDrops() {
        final LinkedList<ItemStack> drops = new LinkedList<ItemStack>();
        drops.add(this.getPickBlock());
        return drops;
    }
    
    public FilterLogic getFilter() {
        if (this.filter == null) {
            this.filter = this.createFilterLogic();
        }
        return this.filter;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.type = tag.func_74771_c("type") % 5;
        (this.filter = this.createFilterLogic()).readFromNBT(tag);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74774_a("type", (byte)this.type);
        if (this.filter != null) {
            this.filter.writeToNBT(tag);
        }
    }
    
    @Override
    public void addDescriptionToPacket(final PacketBase packet) {
        packet.addBool(this.stuffed);
        packet.addByte(this.type);
    }
    
    @Override
    public void getDescriptionFromPacket(final PacketBase packet) {
        this.stuffed = packet.getBool();
        this.type = packet.getByte();
    }
    
    @Override
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer player) {
        super.handleInfoPacket(payload, isServer, player);
        final byte a = payload.getByte();
        this.handleInfoPacketType(a, payload, isServer, player);
    }
    
    public PacketTileInfo getNewPacket(final byte type) {
        final PacketTileInfo packet = this.getNewPacket();
        packet.addByte(type);
        return packet;
    }
    
    public void handleInfoPacketType(final byte a, final PacketBase payload, final boolean isServer, final EntityPlayer player) {
        if (a == 1) {
            if (this.canAlterRS()) {
                this.setControl(IRedstoneControl.ControlMode.values()[payload.getByte()]);
            }
        }
        else if (a == 2) {
            final byte aByte = payload.getByte();
            this.filter.setFlag(aByte >> 1, (aByte & 0x1) == 0x1);
            this.filter.recalc = true;
        }
        else if (a == 3) {
            final byte b = payload.getByte();
            final int c = payload.getShort();
            this.filter.setLevel(b, c);
            this.filter.recalc = true;
        }
    }
    
    public void sendFilterConfigPacketFlag(final int flagType, final boolean flag) {
        final PacketTileInfo packet = this.getNewPacket((byte)2);
        packet.addByte(flagType << 1 | (flag ? 1 : 0));
        PacketHandler.sendToServer((PacketBase)packet);
    }
    
    public void sendFilterConfigPacketLevel(final int levelType, final int level) {
        final PacketTileInfo packet = this.getNewPacket((byte)3);
        packet.addByte(levelType);
        packet.addShort(level);
        PacketHandler.sendToServer((PacketBase)packet);
    }
    
    @Override
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDuctConnection(inventory, this);
    }
    
    @Override
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDuctConnection(inventory, this);
    }
    
    @Override
    public boolean openGui(final EntityPlayer player) {
        if (ServerHelper.isServerWorld(this.baseTile.world())) {
            player.openGui((Object)ThermalDynamics.instance, 10 + this.side, this.baseTile.func_145831_w(), this.baseTile.x(), this.baseTile.y(), this.baseTile.z());
        }
        return true;
    }
    
    @Override
    public void receiveGuiNetworkData(final int i, final int j) {
        super.receiveGuiNetworkData(i, j);
        if (i == 0) {
            this.filter.handleFlagByte(j);
        }
        else {
            this.filter.setLevel(i - 1, j, false);
        }
    }
    
    @Override
    public void sendGuiNetworkData(final Container container, final List<IContainerListener> players, final boolean newListener) {
        super.sendGuiNetworkData(container, players, newListener);
        final int flagByte = this.filter.getFlagByte();
        if (flagByte != this.prevFlag || newListener) {
            for (final IContainerListener player : players) {
                player.func_71112_a(container, 0, flagByte);
            }
        }
        this.prevFlag = flagByte;
        if (this.filter.levelsChanged || newListener) {
            for (int i = 0; i < FilterLogic.defaultLevels.length; ++i) {
                for (final IContainerListener player2 : players) {
                    player2.func_71112_a(container, 1 + i, this.filter.getLevel(i));
                }
            }
            this.filter.levelsChanged = false;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public CoverHoleRender.CoverTransformer getHollowMask() {
        return CoverHoleRender.hollowDuctTile;
    }
    
    public IFilterItems getItemFilter() {
        return this.filter;
    }
    
    public IFilterFluid getFluidFilter() {
        return this.filter;
    }
    
    public String getDataType() {
        return "ConnectionBase";
    }
    
    public void readPortableData(final EntityPlayer player, final NBTTagCompound tag) {
        if (this.canAlterRS() && tag.func_74764_b("RSControl")) {
            this.setControl(RedstoneControlHelper.getControlFromNBT(tag));
        }
        this.filter.readFromNBT(tag);
        this.onNeighborChange();
    }
    
    public void writePortableData(final EntityPlayer player, final NBTTagCompound tag) {
        if (this.canAlterRS()) {
            RedstoneControlHelper.setItemStackTagRS(tag, (IRedstoneControl)this);
        }
        this.filter.writeToNBT(tag);
    }
    
    @Override
    public void stuffItem(final ItemStack item) {
    }
    
    @Override
    public boolean canStuff() {
        return false;
    }
    
    @Override
    public boolean isStuffed() {
        return false;
    }
    
    public void setPowered(final boolean isPowered) {
        this.isPowered = isPowered;
    }
    
    public boolean isPowered() {
        return this.isPowered;
    }
    
    public boolean setControl(final IRedstoneControl.ControlMode control) {
        if (!this.canAlterRS()) {
            return false;
        }
        this.rsMode = control;
        if (ServerHelper.isClientWorld(this.baseTile.world())) {
            final PacketTileInfo packet = this.getNewPacket((byte)1);
            packet.addByte(this.rsMode.ordinal());
            PacketHandler.sendToServer((PacketBase)packet);
        }
        else {
            this.onNeighborChange();
        }
        return true;
    }
    
    public IRedstoneControl.ControlMode getControl() {
        return this.rsMode;
    }
    
    public static class NETWORK_ID
    {
        public static final byte GUI = 0;
        public static final byte RSCONTROL = 1;
        public static final byte FILTERFLAG = 2;
        public static final byte FILTERLEVEL = 3;
    }
}
