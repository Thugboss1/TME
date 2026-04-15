// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.Item;
import appeng.api.features.IPlayerRegistry;
import appeng.api.networking.security.ISecurityRegistry;
import appeng.helpers.PlayerSecurityWrapper;
import appeng.api.implementations.items.IBiometricCard;
import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import java.util.Map;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.util.Platform;
import net.minecraftforge.fml.common.eventhandler.Event;
import appeng.api.events.LocatableEventAnnounce;
import net.minecraftforge.common.MinecraftForge;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.me.GridAccessException;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkSecurityChange;
import appeng.util.item.AEItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import appeng.util.helpers.ItemHandlerUtil;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.api.networking.GridFlags;
import appeng.api.storage.IMEInventoryHandler;
import appeng.util.ConfigManager;
import appeng.api.util.AEColor;
import appeng.api.storage.data.IAEItemStack;
import appeng.me.helpers.MEMonitorHandler;
import appeng.me.storage.SecurityStationInventory;
import appeng.api.util.IConfigManager;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.implementations.tiles.IColorableTile;
import appeng.api.networking.security.ISecurityProvider;
import appeng.util.IConfigManagerHost;
import appeng.api.features.ILocatable;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.storage.ITerminalHost;
import appeng.tile.grid.AENetworkTile;

public class TileSecurityStation extends AENetworkTile implements ITerminalHost, IAEAppEngInventory, ILocatable, IConfigManagerHost, ISecurityProvider, IColorableTile
{
    private static int difference;
    private final AppEngInternalInventory configSlot;
    private final IConfigManager cm;
    private final SecurityStationInventory inventory;
    private final MEMonitorHandler<IAEItemStack> securityMonitor;
    private long securityKey;
    private AEColor paintedColor;
    private boolean isActive;
    
    public TileSecurityStation() {
        this.configSlot = new AppEngInternalInventory(this, 1);
        this.cm = new ConfigManager(this);
        this.inventory = new SecurityStationInventory(this);
        this.securityMonitor = new MEMonitorHandler<IAEItemStack>(this.inventory);
        this.paintedColor = AEColor.TRANSPARENT;
        this.isActive = false;
        this.getProxy().setFlags(GridFlags.REQUIRE_CHANNEL);
        this.getProxy().setIdlePowerUsage(2.0);
        ++TileSecurityStation.difference;
        this.securityKey = System.currentTimeMillis() * 10L + TileSecurityStation.difference;
        if (TileSecurityStation.difference > 10) {
            TileSecurityStation.difference = 0;
        }
        this.cm.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.cm.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        this.cm.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        if (!ItemHandlerUtil.isEmpty((IItemHandler)this.getConfigSlot())) {
            drops.add(this.getConfigSlot().getStackInSlot(0));
        }
        for (final IAEItemStack ais : this.inventory.getStoredItems()) {
            drops.add(ais.createItemStack());
        }
    }
    
    IMEInventoryHandler<IAEItemStack> getSecurityInventory() {
        return this.inventory;
    }
    
    @Override
    protected boolean readFromStream(final ByteBuf data) throws IOException {
        final boolean c = super.readFromStream(data);
        final boolean wasActive = this.isActive;
        this.isActive = data.readBoolean();
        final AEColor oldPaintedColor = this.paintedColor;
        this.paintedColor = AEColor.values()[data.readByte()];
        return oldPaintedColor != this.paintedColor || wasActive != this.isActive || c;
    }
    
    @Override
    protected void writeToStream(final ByteBuf data) throws IOException {
        super.writeToStream(data);
        data.writeBoolean(this.getProxy().isActive());
        data.writeByte(this.paintedColor.ordinal());
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.cm.writeToNBT(data);
        data.func_74774_a("paintedColor", (byte)this.paintedColor.ordinal());
        data.func_74772_a("securityKey", this.securityKey);
        this.getConfigSlot().writeToNBT(data, "config");
        final NBTTagCompound storedItems = new NBTTagCompound();
        int offset = 0;
        for (final IAEItemStack ais : this.inventory.getStoredItems()) {
            final NBTTagCompound it = new NBTTagCompound();
            ais.createItemStack().func_77955_b(it);
            storedItems.func_74782_a(String.valueOf(offset), (NBTBase)it);
            ++offset;
        }
        data.func_74782_a("storedItems", (NBTBase)storedItems);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.cm.readFromNBT(data);
        if (data.func_74764_b("paintedColor")) {
            this.paintedColor = AEColor.values()[data.func_74771_c("paintedColor")];
        }
        this.securityKey = data.func_74763_f("securityKey");
        this.getConfigSlot().readFromNBT(data, "config");
        final NBTTagCompound storedItems = data.func_74775_l("storedItems");
        for (final Object key : storedItems.func_150296_c()) {
            final NBTBase obj = storedItems.func_74781_a((String)key);
            if (obj instanceof NBTTagCompound) {
                this.inventory.getStoredItems().add(AEItemStack.fromItemStack(new ItemStack((NBTTagCompound)obj)));
            }
        }
    }
    
    public void inventoryChanged() {
        try {
            this.saveChanges();
            this.getProxy().getGrid().postEvent(new MENetworkSecurityChange());
        }
        catch (final GridAccessException ex) {}
    }
    
    @MENetworkEventSubscribe
    public void bootUpdate(final MENetworkChannelsChanged changed) {
        this.markForUpdate();
    }
    
    @MENetworkEventSubscribe
    public void powerUpdate(final MENetworkPowerStatusChange changed) {
        this.markForUpdate();
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.SMART;
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.UNREGISTER));
        this.isActive = false;
    }
    
    @Override
    public void onReady() {
        super.onReady();
        if (Platform.isServer()) {
            this.isActive = true;
            MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.REGISTER));
        }
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        MinecraftForge.EVENT_BUS.post((Event)new LocatableEventAnnounce(this, LocatableEventAnnounce.LocatableEvent.UNREGISTER));
        this.isActive = false;
    }
    
    @Override
    public DimensionalCoord getLocation() {
        return new DimensionalCoord(this);
    }
    
    public boolean isActive() {
        return this.isActive;
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            return (IMEMonitor<T>)this.securityMonitor;
        }
        return null;
    }
    
    @Override
    public long getLocatableSerial() {
        return this.securityKey;
    }
    
    public boolean isPowered() {
        return this.getProxy().isActive();
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    @Override
    public long getSecurityKey() {
        return this.securityKey;
    }
    
    @Override
    public void readPermissions(final Map<Integer, EnumSet<SecurityPermissions>> playerPerms) {
        final IPlayerRegistry pr = AEApi.instance().registries().players();
        for (final IAEItemStack ais : this.inventory.getStoredItems()) {
            final ItemStack is = ais.createItemStack();
            final Item i = is.func_77973_b();
            if (i instanceof IBiometricCard) {
                final IBiometricCard bc = (IBiometricCard)i;
                bc.registerPermissions(new PlayerSecurityWrapper(playerPerms), pr, is);
            }
        }
        playerPerms.put(this.getProxy().getNode().getPlayerID(), EnumSet.allOf(SecurityPermissions.class));
    }
    
    @Override
    public boolean isSecurityEnabled() {
        return this.isActive && this.getProxy().isActive();
    }
    
    @Override
    public int getOwner() {
        return this.getProxy().getNode().getPlayerID();
    }
    
    @Override
    public AEColor getColor() {
        return this.paintedColor;
    }
    
    @Override
    public boolean recolourBlock(final EnumFacing side, final AEColor newPaintedColor, final EntityPlayer who) {
        if (this.paintedColor == newPaintedColor) {
            return false;
        }
        this.paintedColor = newPaintedColor;
        this.saveChanges();
        this.markForUpdate();
        return true;
    }
    
    public AppEngInternalInventory getConfigSlot() {
        return this.configSlot;
    }
    
    static {
        TileSecurityStation.difference = 0;
    }
}
