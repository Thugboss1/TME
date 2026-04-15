// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.api.util.IConfigManager;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.util.helpers.ItemHandlerUtil;
import appeng.util.inv.InvOperation;
import appeng.api.config.Upgrades;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellWorkbenchItem;
import appeng.api.config.CopyMode;
import appeng.api.config.Settings;
import net.minecraftforge.items.IItemHandler;
import appeng.util.ConfigManager;
import appeng.tile.inventory.AppEngInternalAEInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.util.IConfigManagerHost;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.implementations.IUpgradeableHost;
import appeng.tile.AEBaseTile;

public class TileCellWorkbench extends AEBaseTile implements IUpgradeableHost, IAEAppEngInventory, IConfigManagerHost
{
    private final AppEngInternalInventory cell;
    private final AppEngInternalAEInventory config;
    private final ConfigManager manager;
    private IItemHandler cacheUpgrades;
    private IItemHandler cacheConfig;
    private boolean locked;
    
    public TileCellWorkbench() {
        this.cell = new AppEngInternalInventory(this, 1);
        this.config = new AppEngInternalAEInventory(this, 63);
        this.manager = new ConfigManager(this);
        this.cacheUpgrades = null;
        this.cacheConfig = null;
        this.locked = false;
        this.manager.registerSetting(Settings.COPY_MODE, CopyMode.CLEAR_ON_REMOVE);
        this.cell.setEnableClientEvents(true);
    }
    
    public IItemHandler getCellUpgradeInventory() {
        if (this.cacheUpgrades != null) {
            return this.cacheUpgrades;
        }
        final ICellWorkbenchItem cell = this.getCell();
        if (cell == null) {
            return null;
        }
        final ItemStack is = this.cell.getStackInSlot(0);
        if (is.func_190926_b()) {
            return null;
        }
        final IItemHandler inv = cell.getUpgradesInventory(is);
        if (inv == null) {
            return null;
        }
        return this.cacheUpgrades = inv;
    }
    
    public ICellWorkbenchItem getCell() {
        if (this.cell.getStackInSlot(0).func_190926_b()) {
            return null;
        }
        if (this.cell.getStackInSlot(0).func_77973_b() instanceof ICellWorkbenchItem) {
            return (ICellWorkbenchItem)this.cell.getStackInSlot(0).func_77973_b();
        }
        return null;
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        this.cell.writeToNBT(data, "cell");
        this.config.writeToNBT(data, "config");
        this.manager.writeToNBT(data);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.cell.readFromNBT(data, "cell");
        this.config.readFromNBT(data, "config");
        this.manager.readFromNBT(data);
    }
    
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("config")) {
            return (IItemHandler)this.config;
        }
        if (name.equals("cell")) {
            return (IItemHandler)this.cell;
        }
        return null;
    }
    
    @Override
    public int getInstalledUpgrades(final Upgrades u) {
        return 0;
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
        if (inv == this.cell && !this.locked) {
            this.locked = true;
            this.cacheUpgrades = null;
            this.cacheConfig = null;
            final IItemHandler configInventory = this.getCellConfigInventory();
            if (configInventory != null) {
                boolean cellHasConfig = false;
                for (int x = 0; x < configInventory.getSlots(); ++x) {
                    if (!configInventory.getStackInSlot(x).func_190926_b()) {
                        cellHasConfig = true;
                        break;
                    }
                }
                if (cellHasConfig) {
                    for (int x = 0; x < this.config.getSlots(); ++x) {
                        this.config.setStackInSlot(x, configInventory.getStackInSlot(x));
                    }
                }
                else {
                    ItemHandlerUtil.copy((IItemHandler)this.config, configInventory, false);
                }
            }
            else if (this.manager.getSetting(Settings.COPY_MODE) == CopyMode.CLEAR_ON_REMOVE) {
                for (int x2 = 0; x2 < this.config.getSlots(); ++x2) {
                    this.config.setStackInSlot(x2, ItemStack.field_190927_a);
                }
                this.saveChanges();
            }
            this.locked = false;
        }
        else if (inv == this.config && !this.locked) {
            this.locked = true;
            final IItemHandler c = this.getCellConfigInventory();
            if (c != null) {
                ItemHandlerUtil.copy((IItemHandler)this.config, c, false);
                ItemHandlerUtil.copy(c, (IItemHandler)this.config, false);
            }
            this.locked = false;
        }
    }
    
    private IItemHandler getCellConfigInventory() {
        if (this.cacheConfig == null) {
            final ICellWorkbenchItem cell = this.getCell();
            if (cell == null) {
                return null;
            }
            final ItemStack is = this.cell.getStackInSlot(0);
            if (is.func_190926_b()) {
                return null;
            }
            final IItemHandler inv = cell.getConfigInventory(is);
            if (inv == null) {
                return null;
            }
            this.cacheConfig = inv;
        }
        return this.cacheConfig;
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        super.getDrops(w, pos, drops);
        if (this.cell.getStackInSlot(0) != null) {
            drops.add(this.cell.getStackInSlot(0));
        }
    }
    
    public IConfigManager getConfigManager() {
        return this.manager;
    }
    
    @Override
    public void updateSetting(final IConfigManager manager, final Enum settingName, final Enum newValue) {
    }
}
