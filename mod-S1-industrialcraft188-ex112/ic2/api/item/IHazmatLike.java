// 
// Decompiled by Procyon v0.6.0
// 

package ic2.api.item;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLivingBase;

public interface IHazmatLike
{
    boolean addsProtection(final EntityLivingBase p0, final EntityEquipmentSlot p1, final ItemStack p2);
    
    default boolean fullyProtects(final EntityLivingBase entity, final EntityEquipmentSlot slot, final ItemStack stack) {
        return false;
    }
    
    default boolean hasCompleteHazmat(final EntityLivingBase living) {
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            if (slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
                final ItemStack stack = living.func_184582_a(slot);
                if (stack == null || !(stack.func_77973_b() instanceof IHazmatLike)) {
                    return false;
                }
                final IHazmatLike hazmat = (IHazmatLike)stack.func_77973_b();
                if (!hazmat.addsProtection(living, slot, stack)) {
                    return false;
                }
                if (hazmat.fullyProtects(living, slot, stack)) {
                    return true;
                }
            }
        }
        return true;
    }
}
