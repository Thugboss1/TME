// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.block.Block;
import vazkii.botania.common.item.ItemBlackHoleTalisman;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BlackHoleTalismanExtractRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundTalisman = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() != ModItems.blackHoleTalisman || foundTalisman) {
                    return false;
                }
                foundTalisman = true;
            }
        }
        return foundTalisman;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack talisman = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                talisman = stack;
            }
        }
        final int count = ItemBlackHoleTalisman.getBlockCount(talisman);
        if (count > 0) {
            final Block block = ItemBlackHoleTalisman.getBlock(talisman);
            if (block != null) {
                final int meta = ItemBlackHoleTalisman.getBlockMeta(talisman);
                return new ItemStack(block, Math.min(64, count), meta);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 0;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
