// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import com.buuz135.industrial.tile.api.IAcceptsFortuneAddon;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class FortuneAddonItem extends CustomAddon
{
    public FortuneAddonItem() {
        super("fortune_addon");
        this.func_77625_d(1);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "gpg", "gmg", "gpg", 'g', Items.field_151166_bC, 'p', ItemRegistry.plastic, 'm', ItemRegistry.pinkSlimeIngot);
    }
    
    public boolean canBeAddedTo(@NotNull final SidedTileEntity machine) {
        return machine instanceof IAcceptsFortuneAddon;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return !stack.func_77948_v();
    }
    
    public int func_77619_b() {
        return 2;
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !stack.func_77948_v() && Enchantment.func_185258_b(enchantment) == 35;
    }
    
    public int getLevel(final ItemStack stack) {
        if (stack.func_77948_v()) {
            return EnchantmentHelper.func_77506_a(Enchantment.func_185262_c(35), stack);
        }
        return 0;
    }
}
