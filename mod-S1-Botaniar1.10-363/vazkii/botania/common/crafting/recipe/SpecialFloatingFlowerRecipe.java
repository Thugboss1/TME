// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.Item;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class SpecialFloatingFlowerRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public final String type;
    
    public SpecialFloatingFlowerRecipe(final String type) {
        this.type = type;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundFloatingFlower = false;
        boolean foundSpecialFlower = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == Item.func_150898_a(ModBlocks.floatingFlower)) {
                    foundFloatingFlower = true;
                }
                else {
                    if (stack.func_77973_b() != Item.func_150898_a(ModBlocks.specialFlower) || !ItemBlockSpecialFlower.getType(stack).equals(this.type)) {
                        return false;
                    }
                    foundSpecialFlower = true;
                }
            }
        }
        return foundFloatingFlower && foundSpecialFlower;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack specialFlower = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() == Item.func_150898_a(ModBlocks.specialFlower) && ItemBlockSpecialFlower.getType(stack).equals(this.type)) {
                specialFlower = stack;
            }
        }
        if (specialFlower.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return ItemBlockSpecialFlower.ofType(new ItemStack(ModBlocks.floatingSpecialFlower), this.type);
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
