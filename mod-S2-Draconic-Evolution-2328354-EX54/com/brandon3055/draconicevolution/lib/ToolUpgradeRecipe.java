// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraft.enchantment.EnchantmentHelper;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import cofh.redstoneflux.api.IEnergyContainerItem;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.fusioncrafting.SimpleFusionRecipe;

public class ToolUpgradeRecipe extends SimpleFusionRecipe
{
    public ToolUpgradeRecipe(final ItemStack result, final ItemStack catalyst, final int energyCost, final int craftingTier, final Object... ingredients) {
        super(result, catalyst, energyCost, craftingTier, ingredients);
    }
    
    @Override
    public ItemStack getRecipeOutput(@Nonnull final ItemStack catalyst) {
        final ItemStack stack = super.getRecipeOutput(catalyst);
        if (catalyst.func_77973_b() instanceof IEnergyContainerItem && catalyst.func_77973_b() instanceof IEnergyContainerItem) {
            ItemNBTHelper.setInteger(stack, "Energy", ((IEnergyContainerItem)catalyst.func_77973_b()).getEnergyStored(catalyst));
        }
        if (catalyst.func_77973_b() instanceof IUpgradableItem && catalyst.func_77973_b() instanceof IUpgradableItem) {
            UpgradeHelper.setUpgrades(stack, UpgradeHelper.getUpgrades(catalyst));
        }
        EnchantmentHelper.func_82782_a(EnchantmentHelper.func_82781_a(catalyst), stack);
        return stack;
    }
    
    @Override
    public String toString() {
        return String.format("ToolUpgradeRecipe: {Result: %s, Catalyst: %s}", this.result, this.catalyst);
    }
}
