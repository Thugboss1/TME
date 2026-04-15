// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import forestry.api.core.Tabs;
import net.minecraft.item.ItemStack;
import forestry.api.core.IToolScoop;

public class ItemScoop extends ItemForestryTool implements IToolScoop
{
    public ItemScoop() {
        super(ItemStack.field_190927_a);
        this.setEfficiencyOnProperMaterial(2.0f);
        this.func_77656_e(10);
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77625_d(1);
    }
}
