// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import appeng.api.config.Upgrades;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.block.Block;

public class BlockUpgradeInventory extends UpgradeInventory
{
    private final Block block;
    
    public BlockUpgradeInventory(final Block block, final IAEAppEngInventory parent, final int s) {
        super(parent, s);
        this.block = block;
    }
    
    @Override
    public int getMaxInstalled(final Upgrades upgrades) {
        int max = 0;
        for (final ItemStack is : upgrades.getSupported().keySet()) {
            final Item encodedItem = is.func_77973_b();
            if (encodedItem instanceof ItemBlock && Block.func_149634_a(encodedItem) == this.block) {
                max = upgrades.getSupported().get(is);
                break;
            }
        }
        return max;
    }
}
