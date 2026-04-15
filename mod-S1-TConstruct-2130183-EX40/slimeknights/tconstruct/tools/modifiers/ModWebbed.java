// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;

public class ModWebbed extends ModifierTrait
{
    public ModWebbed() {
        super("webbed", 16777215, 3, 0);
    }
    
    @Override
    public void onHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, final boolean isCritical) {
        final int duration = this.getData(tool).level * 20;
        target.func_70690_d(new PotionEffect(MobEffects.field_76421_d, duration, 1));
    }
}
