// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitHellish extends AbstractTrait
{
    private static final float bonusDamage = 4.0f;
    
    public TraitHellish() {
        super("hellish", 16711680);
    }
    
    @Override
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, float newDamage, final boolean isCritical) {
        if (!target.func_70045_F()) {
            newDamage += 4.0f;
        }
        return super.damage(tool, player, target, damage, newDamage, isCritical);
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.df.format(4.0)));
    }
}
