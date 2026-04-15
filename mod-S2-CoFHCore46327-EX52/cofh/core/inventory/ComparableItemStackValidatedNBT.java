// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.inventory;

import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;

public class ComparableItemStackValidatedNBT extends ComparableItemStackNBT
{
    private final OreValidator validator;
    
    public ComparableItemStackValidatedNBT(final ItemStack stack) {
        super(stack);
        this.validator = ComparableItemStackValidatedNBT.DEFAULT_VALIDATOR;
        this.oreID = this.getOreID(stack);
        this.oreName = ItemHelper.oreProxy.getOreName(this.oreID);
    }
    
    public ComparableItemStackValidatedNBT(final ItemStack stack, @Nonnull final OreValidator validator) {
        super(stack);
        this.validator = validator;
        this.oreID = this.getOreID(stack);
        this.oreName = ItemHelper.oreProxy.getOreName(this.oreID);
    }
    
    public int getOreID(final ItemStack stack) {
        final List<Integer> ids = ItemHelper.oreProxy.getAllOreIDs(stack);
        if (!ids.isEmpty()) {
            for (final Integer id : ids) {
                if (id != -1 && this.validator.validate(ItemHelper.oreProxy.getOreName(id))) {
                    return id;
                }
            }
        }
        return -1;
    }
    
    public int getOreID(final String oreName) {
        if (!this.validator.validate(oreName)) {
            return -1;
        }
        return ItemHelper.oreProxy.getOreID(oreName);
    }
}
