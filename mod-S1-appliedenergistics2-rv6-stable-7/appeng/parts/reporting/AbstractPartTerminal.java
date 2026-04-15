// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.util.inv.InvOperation;
import net.minecraftforge.items.IItemHandler;
import appeng.me.GridAccessException;
import appeng.api.storage.IMEMonitor;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.IStorageChannel;
import appeng.core.sync.GuiBridge;
import appeng.util.Platform;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import appeng.api.config.SortDir;
import appeng.api.config.ViewItems;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import appeng.util.ConfigManager;
import net.minecraft.item.ItemStack;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.util.IConfigManager;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.implementations.tiles.IViewCellStorage;
import appeng.util.IConfigManagerHost;
import appeng.api.storage.ITerminalHost;

public abstract class AbstractPartTerminal extends AbstractPartDisplay implements ITerminalHost, IConfigManagerHost, IViewCellStorage, IAEAppEngInventory
{
    private final IConfigManager cm;
    private final AppEngInternalInventory viewCell;
    
    public AbstractPartTerminal(final ItemStack is) {
        super(is);
        this.cm = new ConfigManager(this);
        this.viewCell = new AppEngInternalInventory(this, 5);
        this.cm.registerSetting(Settings.SORT_BY, SortOrder.NAME);
        this.cm.registerSetting(Settings.VIEW_MODE, ViewItems.ALL);
        this.cm.registerSetting(Settings.SORT_DIRECTION, SortDir.ASCENDING);
    }
    
    @Override
    public void getDrops(final List<ItemStack> drops, final boolean wrenched) {
        super.getDrops(drops, wrenched);
        for (final ItemStack is : this.viewCell) {
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    @Override
    public IConfigManager getConfigManager() {
        return this.cm;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        super.readFromNBT(data);
        this.cm.readFromNBT(data);
        this.viewCell.readFromNBT(data, "viewCell");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        super.writeToNBT(data);
        this.cm.writeToNBT(data);
        this.viewCell.writeToNBT(data, "viewCell");
    }
    
    @Override
    public boolean onPartActivate(final EntityPlayer player, final EnumHand hand, final Vec3d pos) {
        if (!super.onPartActivate(player, hand, pos) && Platform.isServer()) {
            Platform.openGUI(player, this.getHost().getTile(), this.getSide(), this.getGui(player));
        }
        return true;
    }
    
    public GuiBridge getGui(final EntityPlayer player) {
        return GuiBridge.GUI_ME;
    }
    
    @Override
    public <T extends IAEStack<T>> IMEMonitor<T> getInventory(final IStorageChannel<T> channel) {
        try {
            return this.getProxy().getStorage().getInventory(channel);
        }
        catch (final GridAccessException ex) {
            return null;
        }
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
    
    @Override
    public IItemHandler getViewCellStorage() {
        return (IItemHandler)this.viewCell;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        this.getHost().markForSave();
    }
}
