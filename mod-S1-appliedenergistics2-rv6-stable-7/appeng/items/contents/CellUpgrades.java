// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.contents;

import appeng.util.Platform;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.parts.automation.StackUpgradeInventory;

public final class CellUpgrades extends StackUpgradeInventory
{
    private final ItemStack is;
    
    public CellUpgrades(final ItemStack is, final int upgrades) {
        super(is, null, upgrades);
        this.is = is;
        this.readFromNBT(Platform.openNbtData(is), "upgrades");
    }
    
    @Override
    protected void onContentsChanged(final int slot) {
        this.writeToNBT(Platform.openNbtData(this.is), "upgrades");
    }
}
