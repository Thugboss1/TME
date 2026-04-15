// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class SpellClothRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundCloth = false;
        boolean foundEnchanted = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77948_v() && !foundEnchanted && stack.func_77973_b() != ModItems.spellCloth) {
                    foundEnchanted = true;
                }
                else {
                    if (stack.func_77973_b() != ModItems.spellCloth || foundCloth) {
                        return false;
                    }
                    foundCloth = true;
                }
            }
        }
        return foundCloth && foundEnchanted;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack stackToDisenchant = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77948_v() && stack.func_77973_b() != ModItems.spellCloth) {
                stackToDisenchant = stack.func_77946_l();
                stackToDisenchant.func_190920_e(1);
                break;
            }
        }
        if (stackToDisenchant.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        stackToDisenchant.func_77978_p().func_82580_o("ench");
        return stackToDisenchant;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
