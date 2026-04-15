// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticAttachable;
import vazkii.botania.api.item.ICosmeticBauble;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class CosmeticAttachRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundCosmetic = false;
        boolean foundAttachable = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ICosmeticBauble && !foundCosmetic) {
                    foundCosmetic = true;
                }
                else if (!foundAttachable) {
                    if (!(stack.func_77973_b() instanceof ICosmeticAttachable) || stack.func_77973_b() instanceof ICosmeticBauble || !((ICosmeticAttachable)stack.func_77973_b()).getCosmeticItem(stack).func_190926_b()) {
                        return false;
                    }
                    foundAttachable = true;
                }
            }
        }
        return foundCosmetic && foundAttachable;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack cosmeticItem = ItemStack.field_190927_a;
        ItemStack attachableItem = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ICosmeticBauble && cosmeticItem.func_190926_b()) {
                    cosmeticItem = stack;
                }
                else {
                    attachableItem = stack;
                }
            }
        }
        if (!(attachableItem.func_77973_b() instanceof ICosmeticAttachable)) {
            return ItemStack.field_190927_a;
        }
        final ICosmeticAttachable attachable = (ICosmeticAttachable)attachableItem.func_77973_b();
        if (!attachable.getCosmeticItem(attachableItem).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copy = attachableItem.func_77946_l();
        attachable.setCosmeticItem(copy, cosmeticItem);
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
