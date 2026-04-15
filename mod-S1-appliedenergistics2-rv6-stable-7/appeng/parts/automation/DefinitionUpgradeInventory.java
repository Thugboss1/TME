// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import appeng.api.config.Upgrades;
import appeng.util.inv.IAEAppEngInventory;
import appeng.api.definitions.IItemDefinition;

public final class DefinitionUpgradeInventory extends UpgradeInventory
{
    private final IItemDefinition definition;
    
    public DefinitionUpgradeInventory(final IItemDefinition definition, final IAEAppEngInventory parent, final int s) {
        super(parent, s);
        this.definition = definition;
    }
    
    @Override
    public int getMaxInstalled(final Upgrades upgrades) {
        int max = 0;
        for (final ItemStack stack : upgrades.getSupported().keySet()) {
            if (this.definition.isSameAs(stack)) {
                max = upgrades.getSupported().get(stack);
                break;
            }
        }
        return max;
    }
}
