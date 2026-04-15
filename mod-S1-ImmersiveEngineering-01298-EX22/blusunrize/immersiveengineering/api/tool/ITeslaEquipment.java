// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import javax.annotation.Nullable;
import net.minecraft.util.DamageSource;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;

@Deprecated
public interface ITeslaEquipment extends IElectricEquipment
{
    void onStrike(final ItemStack p0, final EntityEquipmentSlot p1, final EntityLivingBase p2, final Map<String, Object> p3, final DamageSource p4);
    
    default void onStrike(final ItemStack s, final EntityEquipmentSlot eqSlot, final EntityLivingBase p, final Map<String, Object> cache, @Nullable final DamageSource dmg, final ElectricSource desc) {
        if (dmg != null) {
            this.onStrike(s, eqSlot, p, cache, dmg);
        }
    }
}
