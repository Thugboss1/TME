// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class AugmentAdditionRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        ItemStack augmentable = ItemStack.field_190927_a;
        ItemStack augment = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.hasCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)) {
                    if (!augment.func_190926_b()) {
                        return false;
                    }
                    augment = stack;
                }
                else {
                    if (!stack.hasCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)) {
                        return false;
                    }
                    if (!augmentable.func_190926_b()) {
                        return false;
                    }
                    augmentable = stack;
                }
            }
        }
        if (!augmentable.func_190926_b() && !augment.func_190926_b()) {
            final IAugmentableItem augmentableCap = (IAugmentableItem)augmentable.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
            final IAugment augmentCap = (IAugment)augment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null);
            final int nextSlot = augmentableCap.getNextAvailableSlot();
            return !augmentable.func_190926_b() && !augment.func_190926_b() && nextSlot != -1 && augmentCap.canBeAppliedToItem(augmentable) && augmentableCap.isAugmentAcceptable(augment, nextSlot);
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack augmentable = ItemStack.field_190927_a;
        ItemStack augment = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.hasCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)) {
                    if (!augment.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    augment = stack;
                }
                else {
                    if (!stack.hasCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null)) {
                        return ItemStack.field_190927_a;
                    }
                    if (!augmentable.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    augmentable = stack;
                }
            }
        }
        final ItemStack copy = augmentable.func_77946_l();
        final IAugmentableItem cap = (IAugmentableItem)copy.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        cap.setAugment(augment.func_77946_l(), cap.getNextAvailableSlot());
        return copy;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
