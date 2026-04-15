// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.recipe;

import net.minecraft.item.ItemArmor;
import ic2.core.util.StackUtil;
import net.minecraft.inventory.InventoryCrafting;
import ic2.core.init.MainConfig;
import net.minecraft.item.crafting.IRecipe;
import ic2.core.init.Rezepte;
import net.minecraft.item.ItemStack;

public class ColourCarryingRecipe extends AdvRecipe
{
    public static void addAndRegister(final ItemStack result, final Object... args) {
        try {
            Rezepte.registerRecipe((IRecipe)new ColourCarryingRecipe(result, args));
        }
        catch (final RuntimeException e) {
            if (!MainConfig.ignoreInvalidRecipes) {
                throw e;
            }
        }
    }
    
    public ColourCarryingRecipe(final ItemStack result, final Object... args) {
        super(result, args);
    }
    
    @Override
    public ItemStack func_77572_b(final InventoryCrafting craftingInv) {
        final ItemStack initialResult = super.func_77572_b(craftingInv);
        if (!StackUtil.isEmpty(initialResult) && initialResult.func_77973_b() instanceof ItemArmor) {
            int colour = -1;
            for (int slot = 0; slot < craftingInv.func_70302_i_(); ++slot) {
                final ItemStack offer = craftingInv.func_70301_a(slot);
                if (!StackUtil.isEmpty(initialResult) && offer.func_77973_b() instanceof ItemArmor) {
                    colour = ((ItemArmor)offer.func_77973_b()).func_82814_b(offer);
                    break;
                }
            }
            if (colour != -1) {
                ((ItemArmor)initialResult.func_77973_b()).func_82813_b(initialResult, colour);
            }
        }
        return initialResult;
    }
}
