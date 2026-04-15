// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import java.util.Arrays;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.common.item.lens.ItemLens;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.ILens;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class LensDyeingRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private static final List<String> DYES;
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundLens = false;
        boolean foundDye = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ILens && !foundLens) {
                    foundLens = true;
                }
                else {
                    if (foundDye) {
                        return false;
                    }
                    final int color = this.getStackColor(stack);
                    if (color <= -1) {
                        return false;
                    }
                    foundDye = true;
                }
            }
        }
        return foundLens && foundDye;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack lens = ItemStack.field_190927_a;
        int color = -1;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ILens && lens.func_190926_b()) {
                    lens = stack;
                }
                else {
                    color = this.getStackColor(stack);
                }
            }
        }
        if (lens.func_77973_b() instanceof ILens) {
            lens.func_77973_b();
            final ItemStack lensCopy = lens.func_77946_l();
            ItemLens.setLensColor(lensCopy, color);
            return lensCopy;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    int getStackColor(final ItemStack stack) {
        final int[] oreIDs;
        final int[] ids = oreIDs = OreDictionary.getOreIDs(stack);
        for (final int i : oreIDs) {
            final int index = LensDyeingRecipe.DYES.indexOf(OreDictionary.getOreName(i));
            if (index >= 0) {
                return index;
            }
        }
        return -1;
    }
    
    static {
        DYES = Arrays.asList("dyeWhite", "dyeOrange", "dyeMagenta", "dyeLightBlue", "dyeYellow", "dyeLime", "dyePink", "dyeGray", "dyeLightGray", "dyeCyan", "dyePurple", "dyeBlue", "dyeBrown", "dyeGreen", "dyeRed", "dyeBlack", "manaPearl");
    }
}
