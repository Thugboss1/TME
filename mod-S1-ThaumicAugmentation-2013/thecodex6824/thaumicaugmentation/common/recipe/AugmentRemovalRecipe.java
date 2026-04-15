// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.util.NonNullList;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class AugmentRemovalRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack augmentable = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.hasCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)) {
                    return false;
                }
                if (!augmentable.func_190926_b()) {
                    return false;
                }
                augmentable = stack;
            }
        }
        return !augmentable.func_190926_b() && ((IAugmentableItem)augmentable.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)).getNextAvailableSlot() != 0;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack augmentable = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!stack.hasCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)) {
                    return ItemStack.field_190927_a;
                }
                if (!augmentable.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                augmentable = stack;
            }
        }
        final IAugmentableItem cap = (IAugmentableItem)augmentable.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        final ItemStack removed = cap.getAugment((cap.getNextAvailableSlot() == -1) ? (cap.getTotalAugmentSlots() - 1) : (cap.getNextAvailableSlot() - 1));
        return removed.func_77946_l();
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < ret.size(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (i < 9 && !stack.func_190926_b() && stack.hasCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)) {
                final ItemStack copy = stack.func_77946_l();
                final IAugmentableItem cap = (IAugmentableItem)copy.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                cap.removeAugment((cap.getNextAvailableSlot() == -1) ? (cap.getTotalAugmentSlots() - 1) : (cap.getNextAvailableSlot() - 1));
                ret.set(i, (Object)copy);
                break;
            }
        }
        return ret;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
