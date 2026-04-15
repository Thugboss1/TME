// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import appeng.api.util.DimensionalCoord;
import java.util.Iterator;
import appeng.api.networking.IMachineSet;
import appeng.api.networking.IGridHost;
import appeng.tile.networking.TileWireless;
import appeng.api.util.IConfigManager;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.security.IActionSource;
import appeng.api.config.Actionable;
import appeng.api.config.AccessRestriction;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.IGridNode;
import appeng.api.features.ILocatable;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.networking.IGridCache;
import appeng.api.AEApi;
import net.minecraft.world.World;
import appeng.api.implementations.tiles.IWirelessAccessPoint;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.IGrid;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.features.IWirelessTermHandler;
import net.minecraft.item.ItemStack;
import appeng.container.interfaces.IInventorySlotAware;
import appeng.api.networking.security.IActionHost;
import appeng.api.implementations.guiobjects.IPortableCell;

public class WirelessTerminalGuiObject implements IPortableCell, IActionHost, IInventorySlotAware
{
    private final ItemStack effectiveItem;
    private final IWirelessTermHandler wth;
    private final String encryptionKey;
    private final EntityPlayer myPlayer;
    private IGrid targetGrid;
    private IStorageGrid sg;
    private IMEMonitor<IAEItemStack> itemStorage;
    private IWirelessAccessPoint myWap;
    private double sqRange;
    private double myRange;
    private final int inventorySlot;
    
    public WirelessTerminalGuiObject(final IWirelessTermHandler wh, final ItemStack is, final EntityPlayer ep, final World w, final int x, final int y, final int z) {
        this.sqRange = Double.MAX_VALUE;
        this.myRange = Double.MAX_VALUE;
        this.encryptionKey = wh.getEncryptionKey(is);
        this.effectiveItem = is;
        this.myPlayer = ep;
        this.wth = wh;
        this.inventorySlot = x;
        ILocatable obj = null;
        try {
            final long encKey = Long.parseLong(this.encryptionKey);
            obj = AEApi.instance().registries().locatable().getLocatableBy(encKey);
        }
        catch (final NumberFormatException ex) {}
        if (obj instanceof IActionHost) {
            final IGridNode n = ((IActionHost)obj).getActionableNode();
            if (n != null) {
                this.targetGrid = n.getGrid();
                if (this.targetGrid != null) {
                    this.sg = this.targetGrid.getCache(IStorageGrid.class);
                    if (this.sg != null) {
                        this.itemStorage = this.sg.getInventory((IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
                    }
                }
            }
        }
    }
    
    public double getRange() {
        return this.myRange;
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        return this.sg.getInventory(channel);
    }
    
    @Override
    public void addListener(final IMEMonitorHandlerReceiver<IAEItemStack> l, final Object verificationToken) {
        if (this.itemStorage != null) {
            this.itemStorage.addListener(l, verificationToken);
        }
    }
    
    @Override
    public void removeListener(final IMEMonitorHandlerReceiver<IAEItemStack> l) {
        if (this.itemStorage != null) {
            this.itemStorage.removeListener(l);
        }
    }
    
    @Override
    public IItemList<IAEItemStack> getAvailableItems(final IItemList<IAEItemStack> out) {
        if (this.itemStorage != null) {
            return this.itemStorage.getAvailableItems(out);
        }
        return out;
    }
    
    @Override
    public IItemList<IAEItemStack> getStorageList() {
        if (this.itemStorage != null) {
            return this.itemStorage.getStorageList();
        }
        return null;
    }
    
    @Override
    public AccessRestriction getAccess() {
        if (this.itemStorage != null) {
            return this.itemStorage.getAccess();
        }
        return AccessRestriction.NO_ACCESS;
    }
    
    @Override
    public boolean isPrioritized(final IAEItemStack input) {
        return this.itemStorage != null && this.itemStorage.isPrioritized(input);
    }
    
    @Override
    public boolean canAccept(final IAEItemStack input) {
        return this.itemStorage != null && this.itemStorage.canAccept(input);
    }
    
    @Override
    public int getPriority() {
        if (this.itemStorage != null) {
            return this.itemStorage.getPriority();
        }
        return 0;
    }
    
    @Override
    public int getSlot() {
        if (this.itemStorage != null) {
            return this.itemStorage.getSlot();
        }
        return 0;
    }
    
    @Override
    public boolean validForPass(final int i) {
        return this.itemStorage.validForPass(i);
    }
    
    @Override
    public IAEItemStack injectItems(final IAEItemStack input, final Actionable type, final IActionSource src) {
        if (this.itemStorage != null) {
            return this.itemStorage.injectItems(input, type, src);
        }
        return input;
    }
    
    @Override
    public IAEItemStack extractItems(final IAEItemStack request, final Actionable mode, final IActionSource src) {
        if (this.itemStorage != null) {
            return this.itemStorage.extractItems(request, mode, src);
        }
        return null;
    }
    
    @Override
    public IStorageChannel getChannel() {
        if (this.itemStorage != null) {
            return this.itemStorage.getChannel();
        }
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier usePowerMultiplier) {
        if (this.wth == null || this.effectiveItem == null) {
            return 0.0;
        }
        if (mode == Actionable.SIMULATE) {
            return this.wth.hasPower(this.myPlayer, amt, this.effectiveItem) ? amt : 0.0;
        }
        return this.wth.usePower(this.myPlayer, amt, this.effectiveItem) ? amt : 0.0;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.effectiveItem;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.wth.getConfigManager(this.effectiveItem);
    }
    
    @Override
    public IGridNode getActionableNode() {
        this.rangeCheck();
        if (this.myWap != null) {
            return this.myWap.getActionableNode();
        }
        return null;
    }
    
    public boolean rangeCheck() {
        final double n2 = Double.MAX_VALUE;
        this.myRange = n2;
        this.sqRange = n2;
        if (this.targetGrid == null || this.itemStorage == null) {
            return false;
        }
        if (this.myWap != null) {
            return this.myWap.getGrid() == this.targetGrid && this.testWap(this.myWap);
        }
        final IMachineSet tw = this.targetGrid.getMachines(TileWireless.class);
        this.myWap = null;
        for (final IGridNode n : tw) {
            final IWirelessAccessPoint wap = (IWirelessAccessPoint)n.getMachine();
            if (this.testWap(wap)) {
                this.myWap = wap;
            }
        }
        return this.myWap != null;
    }
    
    private boolean testWap(final IWirelessAccessPoint wap) {
        double rangeLimit = wap.getRange();
        rangeLimit *= rangeLimit;
        final DimensionalCoord dc = wap.getLocation();
        if (dc.getWorld() == this.myPlayer.field_70170_p) {
            final double offX = dc.x - this.myPlayer.field_70165_t;
            final double offY = dc.y - this.myPlayer.field_70163_u;
            final double offZ = dc.z - this.myPlayer.field_70161_v;
            final double r = offX * offX + offY * offY + offZ * offZ;
            if (r < rangeLimit && this.sqRange > r && wap.isActive()) {
                this.sqRange = r;
                this.myRange = Math.sqrt(r);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int getInventorySlot() {
        return this.inventorySlot;
    }
}
