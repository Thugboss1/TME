// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.storage;

import appeng.util.Platform;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.config.Upgrades;
import net.minecraft.item.ItemStack;
import appeng.api.config.FuzzyMode;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.ICellInventory;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.util.prioritylist.IPartitionList;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.api.config.IncludeExclude;
import appeng.api.implementations.items.IUpgradeModule;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;

public class BasicCellInventoryHandler<T extends IAEStack<T>> extends MEInventoryHandler<T> implements ICellInventoryHandler<T>
{
    public BasicCellInventoryHandler(final IMEInventory c, final IStorageChannel<T> channel) {
        super(c, channel);
        final ICellInventory ci = this.getCellInv();
        if (ci != null) {
            final IItemList<T> priorityList = channel.createList();
            final IItemHandler upgrades = ci.getUpgradesInventory();
            final IItemHandler config = ci.getConfigInventory();
            final FuzzyMode fzMode = ci.getFuzzyMode();
            boolean hasInverter = false;
            boolean hasFuzzy = false;
            for (int x = 0; x < upgrades.getSlots(); ++x) {
                final ItemStack is = upgrades.getStackInSlot(x);
                if (!is.func_190926_b() && is.func_77973_b() instanceof IUpgradeModule) {
                    final Upgrades u = ((IUpgradeModule)is.func_77973_b()).getType(is);
                    if (u != null) {
                        switch (u) {
                            case FUZZY: {
                                hasFuzzy = true;
                                break;
                            }
                            case INVERTER: {
                                hasInverter = true;
                                break;
                            }
                        }
                    }
                }
            }
            for (int x = 0; x < config.getSlots(); ++x) {
                final ItemStack is = config.getStackInSlot(x);
                if (!is.func_190926_b()) {
                    final T configItem = channel.createStack(is);
                    if (configItem != null) {
                        priorityList.add(configItem);
                    }
                }
            }
            this.setWhitelist(hasInverter ? IncludeExclude.BLACKLIST : IncludeExclude.WHITELIST);
            if (!priorityList.isEmpty()) {
                if (hasFuzzy) {
                    this.setPartitionList(new FuzzyPriorityList<T>(priorityList, fzMode));
                }
                else {
                    this.setPartitionList(new PrecisePriorityList<T>(priorityList));
                }
            }
        }
    }
    
    @Override
    public ICellInventory getCellInv() {
        Object o = this.getInternal();
        if (o instanceof MEPassThrough) {
            o = ((MEPassThrough)o).getInternal();
        }
        return (ICellInventory)((o instanceof ICellInventory) ? o : null);
    }
    
    @Override
    public boolean isPreformatted() {
        return !this.getPartitionList().isEmpty();
    }
    
    @Override
    public boolean isFuzzy() {
        return this.getPartitionList() instanceof FuzzyPriorityList;
    }
    
    @Override
    public IncludeExclude getIncludeExcludeMode() {
        return this.getWhitelist();
    }
    
    NBTTagCompound openNbtData() {
        return Platform.openNbtData(this.getCellInv().getItemStack());
    }
}
