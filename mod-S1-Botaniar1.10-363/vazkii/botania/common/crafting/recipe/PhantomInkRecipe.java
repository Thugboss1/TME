// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IPhantomInkable;
import vazkii.botania.common.item.ModItems;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class PhantomInkRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundInk = false;
        boolean foundItem = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == ModItems.phantomInk && !foundInk) {
                    foundInk = true;
                }
                else {
                    if (foundItem) {
                        return false;
                    }
                    if (!(stack.func_77973_b() instanceof IPhantomInkable) || !stack.func_77973_b().getContainerItem(stack).func_190926_b()) {
                        return false;
                    }
                    foundItem = true;
                }
            }
        }
        return foundInk && foundItem;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack item = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IPhantomInkable && item.func_190926_b()) {
                item = stack;
            }
        }
        final IPhantomInkable inkable = (IPhantomInkable)item.func_77973_b();
        final ItemStack copy = item.func_77946_l();
        inkable.setPhantomInk(copy, !inkable.hasPhantomInk(item));
        return copy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
