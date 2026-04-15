// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv.filter;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import appeng.api.definitions.IItemDefinition;

public class AEItemDefinitionFilter implements IAEItemFilter
{
    private final IItemDefinition definition;
    
    public AEItemDefinitionFilter(final IItemDefinition definition) {
        this.definition = definition;
    }
    
    @Override
    public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
        return true;
    }
    
    @Override
    public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
        return this.definition.isSameAs(stack);
    }
}
