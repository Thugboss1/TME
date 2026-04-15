// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;
import vazkii.botania.api.item.ICosmeticAttachable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class CosmeticRemoveRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundAttachable = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ICosmeticAttachable) || stack.func_77973_b() instanceof ICosmeticBauble || ((ICosmeticAttachable)stack.func_77973_b()).getCosmeticItem(stack).func_190926_b()) {
                    return false;
                }
                foundAttachable = true;
            }
        }
        return foundAttachable;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack attachableItem = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                attachableItem = stack;
            }
        }
        final ICosmeticAttachable attachable = (ICosmeticAttachable)attachableItem.func_77973_b();
        if (attachable.getCosmeticItem(attachableItem).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copy = attachableItem.func_77946_l();
        attachable.setCosmeticItem(copy, ItemStack.field_190927_a);
        return copy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 0;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
