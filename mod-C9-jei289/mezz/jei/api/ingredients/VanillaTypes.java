// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import net.minecraft.enchantment.EnchantmentData;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IIngredientType;

public final class VanillaTypes
{
    public static final IIngredientType<ItemStack> ITEM;
    public static final IIngredientType<FluidStack> FLUID;
    @Deprecated
    public static final IIngredientType<EnchantmentData> ENCHANT;
    
    private VanillaTypes() {
    }
    
    static {
        ITEM = (() -> ItemStack.class);
        FLUID = (() -> FluidStack.class);
        ENCHANT = (() -> EnchantmentData.class);
    }
}
