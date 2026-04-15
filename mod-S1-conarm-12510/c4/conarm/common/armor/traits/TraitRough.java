// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitRough extends AbstractArmorTrait
{
    public TraitRough() {
        super("rough", TextFormatting.AQUA);
    }
    
    private double calcAttack(final ItemStack armor) {
        final int durability = ToolHelper.getCurrentDurability(armor);
        final int maxDurability = ToolHelper.getMaxDurability(armor);
        return Math.log((maxDurability - durability) / 72.0 + 1.0) * 2.0;
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        if (source.func_76364_f() instanceof EntityLivingBase) {
            attackEntitySecondary((DamageSource)new EntityDamageSource("prismarine", (Entity)player).func_180138_v(), (float)this.calcAttack(armor), source.func_76364_f(), true, false, false);
        }
        return newDamage;
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { Util.df.format(this.calcAttack(tool)) }));
    }
}
