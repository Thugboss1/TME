// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.storage;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import appeng.api.storage.IMEInventoryHandler;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.data.IAEStack;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import appeng.api.config.FuzzyMode;
import appeng.items.contents.CellConfig;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import appeng.api.storage.ICellWorkbenchItem;
import appeng.items.AEBaseItem;

public class ItemCreativeStorageCell extends AEBaseItem implements ICellWorkbenchItem
{
    public ItemCreativeStorageCell() {
        this.func_77625_d(1);
    }
    
    @Override
    public boolean isEditable(final ItemStack is) {
        return true;
    }
    
    @Override
    public IItemHandler getUpgradesInventory(final ItemStack is) {
        return null;
    }
    
    @Override
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new CellConfig(is);
    }
    
    @Override
    public FuzzyMode getFuzzyMode(final ItemStack is) {
        return FuzzyMode.IGNORE_ALL;
    }
    
    @Override
    public void setFuzzyMode(final ItemStack is, final FuzzyMode fzMode) {
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final IMEInventoryHandler<?> inventory = AEApi.instance().registries().cell().getCellInventory(stack, null, (IStorageChannel<IAEStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        if (inventory instanceof ICellInventoryHandler) {
            final CellConfig cc = new CellConfig(stack);
            for (final ItemStack is : cc) {
                if (!is.func_190926_b()) {
                    lines.add(is.func_82833_r());
                }
            }
        }
    }
}
