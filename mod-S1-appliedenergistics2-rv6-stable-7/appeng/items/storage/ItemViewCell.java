// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.storage;

import appeng.util.Platform;
import appeng.items.contents.CellConfig;
import appeng.items.contents.CellUpgrades;
import appeng.api.config.Upgrades;
import appeng.api.config.FuzzyMode;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.data.IItemList;
import appeng.util.prioritylist.PrecisePriorityList;
import appeng.util.prioritylist.FuzzyPriorityList;
import appeng.util.item.AEItemStack;
import appeng.api.implementations.items.IUpgradeModule;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.util.prioritylist.MergedPriorityList;
import appeng.api.storage.data.IAEItemStack;
import appeng.util.prioritylist.IPartitionList;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellWorkbenchItem;
import appeng.items.AEBaseItem;

public class ItemViewCell extends AEBaseItem implements ICellWorkbenchItem
{
    public ItemViewCell() {
        this.func_77625_d(1);
    }
    
    public static IPartitionList<IAEItemStack> createFilter(final ItemStack[] list) {
        IPartitionList<IAEItemStack> myPartitionList = null;
        final MergedPriorityList<IAEItemStack> myMergedList = new MergedPriorityList<IAEItemStack>();
        for (final ItemStack currentViewCell : list) {
            if (currentViewCell != null) {
                if (currentViewCell.func_77973_b() instanceof ItemViewCell) {
                    final IItemList<IAEItemStack> priorityList = AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList();
                    final ICellWorkbenchItem vc = (ICellWorkbenchItem)currentViewCell.func_77973_b();
                    final IItemHandler upgrades = vc.getUpgradesInventory(currentViewCell);
                    final IItemHandler config = vc.getConfigInventory(currentViewCell);
                    final FuzzyMode fzMode = vc.getFuzzyMode(currentViewCell);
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
                            priorityList.add(AEItemStack.fromItemStack(is));
                        }
                    }
                    if (!priorityList.isEmpty()) {
                        if (hasFuzzy) {
                            myMergedList.addNewList(new FuzzyPriorityList<IAEItemStack>(priorityList, fzMode), !hasInverter);
                        }
                        else {
                            myMergedList.addNewList(new PrecisePriorityList<IAEItemStack>(priorityList), !hasInverter);
                        }
                        myPartitionList = myMergedList;
                    }
                }
            }
        }
        return myPartitionList;
    }
    
    @Override
    public boolean isEditable(final ItemStack is) {
        return true;
    }
    
    @Override
    public IItemHandler getUpgradesInventory(final ItemStack is) {
        return (IItemHandler)new CellUpgrades(is, 2);
    }
    
    @Override
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new CellConfig(is);
    }
    
    @Override
    public FuzzyMode getFuzzyMode(final ItemStack is) {
        final String fz = Platform.openNbtData(is).func_74779_i("FuzzyMode");
        try {
            return FuzzyMode.valueOf(fz);
        }
        catch (final Throwable t) {
            return FuzzyMode.IGNORE_ALL;
        }
    }
    
    @Override
    public void setFuzzyMode(final ItemStack is, final FuzzyMode fzMode) {
        Platform.openNbtData(is).func_74778_a("FuzzyMode", fzMode.name());
    }
}
