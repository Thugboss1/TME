// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import java.util.Iterator;
import appeng.api.config.Upgrades;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;

public class StackUpgradeInventory extends UpgradeInventory
{
    private final ItemStack stack;
    
    public StackUpgradeInventory(final ItemStack stack, final IAEAppEngInventory inventory, final int s) {
        super(inventory, s);
        this.stack = stack;
    }
    
    @Override
    public int getMaxInstalled(final Upgrades upgrades) {
        int max = 0;
        for (final ItemStack is : upgrades.getSupported().keySet()) {
            if (ItemStack.func_179545_c(this.stack, is)) {
                max = upgrades.getSupported().get(is);
                break;
            }
        }
        return max;
    }
}
