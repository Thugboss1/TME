// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;

public class ModShulking extends ModifierTrait
{
    public ModShulking() {
        super("shulking", 11193599, 1, 50);
    }
    
    private int getDuration(final ItemStack tool) {
        return this.getData(tool).current / 2 + 10;
    }
    
    @Override
    public void onHit(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, final boolean isCritical) {
        final int duration = this.getDuration(tool);
        target.func_70690_d(new PotionEffect(MobEffects.field_188424_y, duration, 0));
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        float duration = (float)this.getDuration(tool);
        duration /= 20.0f;
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.df.format(duration)));
    }
}
