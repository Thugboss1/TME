// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.core.items.ICraftingPlan;
import forestry.core.items.ItemForestry;

public class ItemWaxCast extends ItemForestry implements ICraftingPlan
{
    public ItemWaxCast() {
        super(Tabs.tabApiculture);
        this.func_77625_d(1);
        this.func_77656_e(16);
        this.setNoRepair();
    }
    
    @Override
    public ItemStack planUsed(final ItemStack plan, final ItemStack result) {
        plan.func_77964_b(plan.func_77952_i() + result.func_190916_E());
        if (plan.func_77952_i() >= plan.func_77958_k()) {
            return ItemStack.field_190927_a;
        }
        return plan;
    }
}
