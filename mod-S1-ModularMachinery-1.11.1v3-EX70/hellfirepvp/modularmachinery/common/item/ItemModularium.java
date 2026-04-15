// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import hellfirepvp.modularmachinery.common.data.Config;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.item.Item;

public class ItemModularium extends Item implements ItemDynamicColor
{
    public ItemModularium() {
        this.func_77625_d(64);
        this.func_77637_a(CommonProxy.creativeTabModularMachinery);
    }
    
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        return Config.machineColor;
    }
}
