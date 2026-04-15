// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common;

import java.util.Collection;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import java.util.Iterator;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemPotion;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.potion.PotionType;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.ShapelessRecipes;

public class ShapelessPotionRecipe extends ShapelessRecipes
{
    private NonNullList<PotionType> types;
    
    public ShapelessPotionRecipe(final NonNullList<Ingredient> ings, @Nonnull final ItemStack output) {
        super("", output, (NonNullList)ings);
        this.types = (NonNullList<PotionType>)NonNullList.func_191196_a();
        for (final Ingredient ing : this.field_77579_b) {
            final ItemStack stack = ing.func_193365_a()[0];
            if (stack.func_77973_b() instanceof ItemPotion) {
                this.types.add((Object)PotionUtils.func_185191_c(stack));
            }
        }
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World worldIn) {
        final NonNullList<PotionType> typeCheck = (NonNullList<PotionType>)NonNullList.func_191196_a();
        typeCheck.addAll((Collection)this.types);
        for (int i = 0; i < inv.func_174923_h(); ++i) {
            for (int j = 0; j < inv.func_174922_i(); ++j) {
                final ItemStack itemstack = inv.func_70463_b(j, i);
                if (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemPotion) {
                    if (typeCheck.isEmpty()) {
                        return false;
                    }
                    for (final Ingredient ing : this.field_77579_b) {
                        final ItemStack stack = ing.func_193365_a()[0];
                        if (PotionUtils.func_185191_c(stack) == PotionUtils.func_185191_c(itemstack)) {
                            typeCheck.remove((Object)PotionUtils.func_185191_c(stack));
                        }
                    }
                }
            }
        }
        return typeCheck.isEmpty() && super.func_77569_a(inv, worldIn);
    }
}
