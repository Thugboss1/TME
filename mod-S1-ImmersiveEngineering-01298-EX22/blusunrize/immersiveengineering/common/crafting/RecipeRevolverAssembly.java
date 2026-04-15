// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import java.util.Iterator;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.InventoryCrafting;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RecipeRevolverAssembly extends RecipeShapedIngredient
{
    public RecipeRevolverAssembly(final ResourceLocation group, final ItemStack result, final Object... recipe) {
        super(group, result, wrapIngredients(recipe));
    }
    
    public RecipeRevolverAssembly(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
        super(group, result, primer);
    }
    
    private static Object[] wrapIngredients(final Object... recipe) {
        final Object[] out = new Object[recipe.length];
        for (int i = 0; i < recipe.length; ++i) {
            if (recipe[i] instanceof IngredientStack) {
                out[i] = new IngredientIngrStack((IngredientStack)recipe[i]);
            }
            else {
                out[i] = recipe[i];
            }
        }
        return out;
    }
    
    @Override
    public ItemStack func_77572_b(final InventoryCrafting matrix) {
        if (this.nbtCopyTargetSlot != null) {
            final ItemStack out = this.output.func_77946_l();
            final NBTTagCompound tag = new NBTTagCompound();
            for (final int targetSlot : this.nbtCopyTargetSlot) {
                final ItemStack s = matrix.func_70301_a(targetSlot);
                if (!s.func_190926_b() && s.func_77942_o()) {
                    final NBTTagCompound perks = ItemNBTHelper.getTagCompound(s, "perks");
                    for (final String key : perks.func_150296_c()) {
                        if (perks.func_150299_b(key) == 6) {
                            final ItemRevolver.RevolverPerk perk = ItemRevolver.RevolverPerk.get(key);
                            if (!tag.func_74764_b(key)) {
                                tag.func_74780_a(key, perks.func_74769_h(key));
                            }
                            else {
                                tag.func_74780_a(key, perk.concat(tag.func_74769_h(key), perks.func_74769_h(key)));
                            }
                        }
                    }
                }
            }
            if (!tag.func_82582_d()) {
                ItemNBTHelper.setTagCompound(out, "perks", tag);
            }
            return out;
        }
        return super.func_77572_b(matrix);
    }
}
