// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitHoly extends AbstractTrait
{
    private static float bonusDamage;
    
    public TraitHoly() {
        super("holy", 16777215);
    }
    
    @Override
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, float newDamage, final boolean isCritical) {
        if (target.func_70668_bt() == EnumCreatureAttribute.UNDEAD) {
            newDamage += TraitHoly.bonusDamage;
        }
        return super.damage(tool, player, target, damage, newDamage, isCritical);
    }
    
    @Override
    public void afterHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damageDealt, final boolean wasCritical, final boolean wasHit) {
        if (wasHit && !target.field_70128_L && target.func_70668_bt() == EnumCreatureAttribute.UNDEAD) {
            target.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 50, 0, false, true));
        }
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = Util.translate("modifier.%s.extra", this.getIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.df.format(TraitHoly.bonusDamage)));
    }
    
    static {
        TraitHoly.bonusDamage = 5.0f;
    }
}
