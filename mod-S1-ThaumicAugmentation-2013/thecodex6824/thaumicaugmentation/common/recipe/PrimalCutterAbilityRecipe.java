// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.ItemPrimalCutter;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class PrimalCutterAbilityRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean hasCutter = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemPrimalCutter)) {
                    return false;
                }
                if (hasCutter) {
                    return false;
                }
                hasCutter = true;
            }
        }
        return hasCutter;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack cutter = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemPrimalCutter)) {
                    return ItemStack.field_190927_a;
                }
                if (!cutter.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                cutter = stack;
            }
        }
        if (!cutter.func_190926_b()) {
            final ItemStack output = cutter.func_77946_l();
            if (!output.func_77942_o()) {
                output.func_77982_d(new NBTTagCompound());
            }
            output.func_77978_p().func_74757_a("drawingDisabled", !output.func_77978_p().func_74767_n("drawingDisabled"));
            return output;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
