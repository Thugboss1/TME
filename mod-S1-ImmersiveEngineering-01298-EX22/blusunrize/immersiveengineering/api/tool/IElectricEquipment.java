// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraft.util.DamageSource;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;

public interface IElectricEquipment
{
    void onStrike(final ItemStack p0, final EntityEquipmentSlot p1, final EntityLivingBase p2, final Map<String, Object> p3, @Nullable final DamageSource p4, final ElectricSource p5);
    
    default void applyToEntity(final EntityLivingBase entity, @Nullable final DamageSource dmg, final ElectricSource source) {
        final Map<String, Object> cache = new HashMap<String, Object>();
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            final ItemStack s = entity.func_184582_a(slot);
            if (!s.func_190926_b() && s.func_77973_b() instanceof IElectricEquipment) {
                ((IElectricEquipment)s.func_77973_b()).onStrike(s, slot, entity, cache, dmg, source);
            }
        }
    }
    
    public static class ElectricSource
    {
        public final float level;
        
        public ElectricSource(final float level) {
            this.level = level;
        }
    }
}
