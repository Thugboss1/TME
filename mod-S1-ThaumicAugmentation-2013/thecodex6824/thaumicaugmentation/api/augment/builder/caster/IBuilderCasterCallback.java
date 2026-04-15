// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder.caster;

import java.util.List;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;

public interface IBuilderCasterCallback
{
    default void onEquip(final ICustomCasterAugment augment, final Entity user) {
    }
    
    default void onUnequip(final ICustomCasterAugment augment, final Entity user) {
    }
    
    default void onTick(final ICustomCasterAugment augment, final Entity user) {
    }
    
    default void onHurtEntity(final ICustomCasterAugment augment, final Entity user, final Entity attacked) {
    }
    
    default void onDamagedEntity(final ICustomCasterAugment augment, final Entity user, final Entity attacked) {
    }
    
    default void onHurt(final ICustomCasterAugment augment, final Entity user, @Nullable final Entity attacker) {
    }
    
    default void onDamaged(final ICustomCasterAugment augment, final Entity user, @Nullable final Entity attacker) {
    }
    
    default void appendAdditionalTooltip(final ItemStack component, final List<String> tooltip) {
    }
}
