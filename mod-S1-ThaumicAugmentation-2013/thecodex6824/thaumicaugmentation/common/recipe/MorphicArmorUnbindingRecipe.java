// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class MorphicArmorUnbindingRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean itemFound = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                final ItemStack disp = MorphicArmorHelper.getMorphicArmor(stack);
                if (disp.func_190926_b()) {
                    return false;
                }
                if (itemFound) {
                    return false;
                }
                itemFound = true;
            }
        }
        return itemFound;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack item = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!MorphicArmorHelper.hasMorphicArmor(stack)) {
                    return ItemStack.field_190927_a;
                }
                if (!item.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                item = stack;
            }
        }
        final ItemStack ret = item.func_77946_l();
        MorphicArmorHelper.setMorphicArmor(ret, ItemStack.field_190927_a);
        return ret;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        ItemStack item = ItemStack.field_190927_a;
        int itemIndex = 0;
        final NonNullList<ItemStack> result = (NonNullList<ItemStack>)NonNullList.func_191197_a(Math.min(inv.func_70302_i_(), 9), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!MorphicArmorHelper.hasMorphicArmor(stack)) {
                    return (NonNullList<ItemStack>)NonNullList.func_191196_a();
                }
                if (!item.func_190926_b()) {
                    return (NonNullList<ItemStack>)NonNullList.func_191196_a();
                }
                item = stack;
                itemIndex = i;
            }
        }
        result.set(itemIndex, (Object)MorphicArmorHelper.getMorphicArmor(item));
        return result;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
