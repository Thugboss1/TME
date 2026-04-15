// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.util.NonNullList;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class MorphicToolUnbindingRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean itemFound = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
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
                if (!stack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
                    return ItemStack.field_190927_a;
                }
                if (!item.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                item = stack;
            }
        }
        final IMorphicTool tool = (IMorphicTool)item.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (!tool.getFunctionalStack().func_190926_b()) {
            return tool.getFunctionalStack().func_77946_l();
        }
        return tool.getDisplayStack().func_77946_l();
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        ItemStack item = ItemStack.field_190927_a;
        int itemIndex = 0;
        final NonNullList<ItemStack> result = (NonNullList<ItemStack>)NonNullList.func_191197_a(Math.min(inv.func_70302_i_(), 9), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.hasCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)) {
                    return (NonNullList<ItemStack>)NonNullList.func_191196_a();
                }
                if (!item.func_190926_b()) {
                    return (NonNullList<ItemStack>)NonNullList.func_191196_a();
                }
                item = stack;
                itemIndex = i;
            }
        }
        final IMorphicTool tool = (IMorphicTool)item.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (!tool.getFunctionalStack().func_190926_b()) {
            result.set(itemIndex, (Object)((IMorphicTool)item.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).getDisplayStack().func_77946_l());
        }
        return result;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
