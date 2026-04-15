// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IAncientWillContainer;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class AncientWillRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundWill = false;
        boolean foundItem = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == ModItems.ancientWill && !foundWill) {
                    foundWill = true;
                }
                else if (!foundItem) {
                    if (!(stack.func_77973_b() instanceof IAncientWillContainer)) {
                        return false;
                    }
                    foundItem = true;
                }
            }
        }
        return foundWill && foundItem;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack item = ItemStack.field_190927_a;
        int will = -1;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IAncientWillContainer && item.func_190926_b()) {
                    item = stack;
                }
                else {
                    will = stack.func_77952_i();
                }
            }
        }
        final IAncientWillContainer container = (IAncientWillContainer)item.func_77973_b();
        if (container.hasAncientWill(item, will)) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copy = item.func_77946_l();
        container.addAncientWill(copy, will);
        return copy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width > 1 || height > 1;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
