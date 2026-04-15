// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierFlame extends Modifier
{
    public ModifierFlame() {
        super("flame", Constants.Modifiers.FLAME_COUNTER.length, EnumModifierType.HEAD);
    }
    
    @Override
    public void hitEntity(final ItemStack itemStack, final EntityLivingBase target, final EntityLivingBase attacker, final int level) {
        target.func_70097_a(DamageSource.field_76370_b, (float)(level + 1));
        target.func_70015_d((level + 1) * 2);
    }
}
