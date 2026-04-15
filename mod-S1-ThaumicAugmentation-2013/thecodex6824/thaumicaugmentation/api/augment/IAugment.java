// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumHand;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public interface IAugment
{
    default void onEquip(final Entity user) {
    }
    
    default void onUnequip(final Entity user) {
    }
    
    default boolean onCastPre(final ItemStack caster, final FocusWrapper focus, final Entity user) {
        return false;
    }
    
    default void onCastPost(final ItemStack caster, final FocusWrapper focus, final Entity user) {
    }
    
    default boolean onTick(final Entity user) {
        return false;
    }
    
    default boolean onHurtEntity(final Entity user, final Entity attacked) {
        return false;
    }
    
    default boolean onDamagedEntity(final Entity user, final Entity attacked) {
        return false;
    }
    
    default boolean onHurt(final Entity user, @Nullable final Entity attacker) {
        return false;
    }
    
    default boolean onDamaged(final Entity user, @Nullable final Entity attacker) {
        return false;
    }
    
    default boolean onInteractEntity(final Entity user, final ItemStack used, final Entity target, final EnumHand hand) {
        return false;
    }
    
    default boolean onInteractBlock(final Entity user, final ItemStack used, final BlockPos target, final EnumFacing face, final EnumHand hand) {
        return false;
    }
    
    default boolean onInteractAir(final Entity user, final ItemStack used, final EnumHand hand) {
        return false;
    }
    
    default boolean onUseItem(final Entity user, final ItemStack used) {
        return false;
    }
    
    default boolean isCompatible(final ItemStack otherAugment) {
        return true;
    }
    
    default boolean canBeAppliedToItem(final ItemStack augmentable) {
        return true;
    }
    
    default boolean hasAdditionalAugmentTooltip() {
        return false;
    }
    
    default void appendAdditionalAugmentTooltip(final List<String> tooltip) {
    }
    
    default boolean shouldSync() {
        return false;
    }
}
