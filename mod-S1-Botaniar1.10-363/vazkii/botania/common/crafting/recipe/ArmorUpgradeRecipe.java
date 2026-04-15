// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import vazkii.botania.common.Botania;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemArmor;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ArmorUpgradeRecipe extends ShapedOreRecipe
{
    public ArmorUpgradeRecipe(final ItemStack output, final Object... inputs) {
        super((ResourceLocation)null, output, inputs);
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        final ItemStack out = this.output.func_77946_l();
        int i = 0;
        while (i < var1.func_70302_i_()) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemArmor && stack.func_77942_o()) {
                EnchantmentHelper.func_82782_a(EnchantmentHelper.func_82781_a(stack), out);
                if (Botania.thaumcraftLoaded) {
                    HelmRevealingRecipe.copyTCData(stack, out);
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        return out;
    }
}
