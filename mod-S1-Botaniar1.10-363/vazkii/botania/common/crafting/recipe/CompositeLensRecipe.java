// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.lens.ItemLens;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.api.mana.ICompositableLens;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class CompositeLensRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundLens = false;
        boolean foundSecondLens = false;
        boolean foundSlimeball = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ICompositableLens && !foundSecondLens) {
                    if (foundLens) {
                        foundSecondLens = true;
                    }
                    else {
                        foundLens = true;
                    }
                }
                else {
                    if (stack.func_77973_b() != Items.field_151123_aH) {
                        return false;
                    }
                    foundSlimeball = true;
                }
            }
        }
        return foundSecondLens && foundSlimeball;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack lens = ItemStack.field_190927_a;
        ItemStack secondLens = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ICompositableLens) {
                if (lens.func_190926_b()) {
                    lens = stack;
                }
                else {
                    secondLens = stack;
                }
            }
        }
        if (!(lens.func_77973_b() instanceof ICompositableLens)) {
            return ItemStack.field_190927_a;
        }
        final ICompositableLens lensItem = (ICompositableLens)lens.func_77973_b();
        if (secondLens.func_190926_b() || !lensItem.canCombineLenses(lens, secondLens) || !lensItem.getCompositeLens(lens).func_190926_b() || !lensItem.getCompositeLens(secondLens).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack lensCopy = lens.func_77946_l();
        ((ItemLens)ModItems.lens).setCompositeLens(lensCopy, secondLens);
        return lensCopy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 3;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
