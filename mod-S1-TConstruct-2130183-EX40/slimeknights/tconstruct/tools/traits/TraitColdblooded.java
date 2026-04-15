// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitColdblooded extends AbstractTrait
{
    public TraitColdblooded() {
        super("coldblooded", 16711680);
    }
    
    @Override
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, float newDamage, final boolean isCritical) {
        if (target.func_110138_aP() == target.func_110143_aJ()) {
            newDamage += damage / 2.0f;
        }
        return super.damage(tool, player, target, damage, newDamage, isCritical);
    }
}
