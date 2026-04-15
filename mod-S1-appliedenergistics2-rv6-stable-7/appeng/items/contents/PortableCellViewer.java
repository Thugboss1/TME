// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.contents;

import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import appeng.util.Platform;
import appeng.api.util.IConfigManager;
import appeng.api.storage.IMEMonitor;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.Actionable;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.implementations.items.IAEItemPowerStorage;
import net.minecraft.item.ItemStack;
import appeng.container.interfaces.IInventorySlotAware;
import appeng.api.implementations.guiobjects.IPortableCell;
import appeng.api.storage.data.IAEItemStack;
import appeng.me.helpers.MEMonitorHandler;

public class PortableCellViewer extends MEMonitorHandler<IAEItemStack> implements IPortableCell, IInventorySlotAware
{
    private final ItemStack target;
    private final IAEItemPowerStorage ips;
    private final int inventorySlot;
    
    public PortableCellViewer(final ItemStack is, final int slot) {
        super(AEApi.instance().registries().cell().getCellInventory(is, null, (IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class)));
        this.ips = (IAEItemPowerStorage)is.func_77973_b();
        this.target = is;
        this.inventorySlot = slot;
    }
    
    @Override
    public int getInventorySlot() {
        return this.inventorySlot;
    }
    
    @Override
    public ItemStack getItemStack() {
        return this.target;
    }
    
    @Override
    public double extractAEPower(double amt, final Actionable mode, final PowerMultiplier usePowerMultiplier) {
        amt = usePowerMultiplier.multiply(amt);
        if (mode == Actionable.SIMULATE) {
            return usePowerMultiplier.divide(Math.min(amt, this.ips.getAECurrentPower(this.target)));
        }
        return usePowerMultiplier.divide(this.ips.extractAEPower(this.target, amt, Actionable.MODULATE));
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        if (channel == AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)) {
            return (IMEMonitor<T>)this;
        }
        return null;
    }
    
    @Override
    public IConfigManager getConfigManager() {
        final ConfigManager out = new ConfigManager((manager, settingName, newValue) -> {
            final NBTTagCompound data = Platform.openNbtData(this.target);
            manager.writeToNBT(data);
            return;
        });
        out.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        out.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        out.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
        out.readFromNBT(Platform.openNbtData(this.target).func_74737_b());
        return out;
    }
}
