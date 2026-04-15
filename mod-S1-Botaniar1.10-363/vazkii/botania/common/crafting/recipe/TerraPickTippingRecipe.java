// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.equipment.tool.terrasteel.ItemTerraPick;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class TerraPickTippingRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting var1, @Nonnull final World var2) {
        boolean foundTerraPick = false;
        boolean foundElementiumPick = false;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof ItemTerraPick && !ItemTerraPick.isTipped(stack)) {
                    foundTerraPick = true;
                }
                else {
                    if (stack.func_77973_b() != ModItems.elementiumPick) {
                        return false;
                    }
                    foundElementiumPick = true;
                }
            }
        }
        return foundTerraPick && foundElementiumPick;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
        ItemStack terraPick = ItemStack.field_190927_a;
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stack = var1.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemTerraPick) {
                terraPick = stack;
            }
        }
        if (terraPick.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack terraPickCopy = terraPick.func_77946_l();
        ItemTerraPick.setTipped(terraPickCopy);
        return terraPickCopy;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
