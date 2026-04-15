// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.integration.ingredient.HybridFluid;

public abstract class ComponentOutputRestrictor
{
    public static class RestrictionTank extends ComponentOutputRestrictor
    {
        public final HybridFluid inserted;
        public final ProcessingComponent<?> exactComponent;
        
        public RestrictionTank(final HybridFluid inserted, final ProcessingComponent<?> exactComponent) {
            this.inserted = inserted;
            this.exactComponent = exactComponent;
        }
    }
    
    public static class RestrictionInventory extends ComponentOutputRestrictor
    {
        public final ItemStack inserted;
        public final ProcessingComponent<?> exactComponent;
        
        public RestrictionInventory(final ItemStack inserted, final ProcessingComponent<?> exactComponent) {
            this.inserted = inserted;
            this.exactComponent = exactComponent;
        }
    }
}
