// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import vazkii.botania.api.mana.IManaItem;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ManaUpgradeRecipe extends ShapedOreRecipe
{
    public ManaUpgradeRecipe(final ItemStack output, final Object... inputs) {
        super((ResourceLocation)null, output, inputs);
    }
    
    public static ItemStack output(final ItemStack output, final InventoryCrafting var1) {
        final ItemStack out = output.func_77946_l();
        if (!(out.func_77973_b() instanceof IManaItem)) {
            return out;
        }
        final IManaItem outItem = (IManaItem)out.func_77973_b();
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IManaItem) {
                final IManaItem item = (IManaItem)stack.func_77973_b();
                outItem.addMana(out, item.getMana(stack));
            }
        }
        return out;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        return output(this.output, var1);
    }
}
