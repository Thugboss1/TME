// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import net.minecraft.util.text.translation.I18n;
import java.util.List;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EnumCreatureAttribute;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;

public class ModAntiMonsterType extends ModifierTrait
{
    protected final EnumCreatureAttribute type;
    private final float dmgPerItem;
    
    public ModAntiMonsterType(final String identifier, final int color, final int maxLevel, final int countPerLevel, final EnumCreatureAttribute type) {
        super(identifier, color, maxLevel, countPerLevel);
        this.type = type;
        this.dmgPerItem = 7.0f / countPerLevel;
    }
    
    protected float calcIncreasedDamage(final NBTTagCompound modifierTag, final float baseDamage) {
        final ModifierNBT.IntegerNBT data = ModifierNBT.readInteger(modifierTag);
        return baseDamage + data.current * this.dmgPerItem;
    }
    
    @Override
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, final float newDamage, final boolean isCritical) {
        if (target.func_70668_bt() == this.type) {
            final NBTTagCompound tag = TinkerUtil.getModifierTag(tool, this.identifier);
            return this.calcIncreasedDamage(tag, newDamage);
        }
        return super.damage(tool, player, target, damage, newDamage, isCritical);
    }
    
    @Override
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        if (I18n.func_94522_b(loc)) {
            final float dmg = this.calcIncreasedDamage(modifierTag, 0.0f);
            return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, Util.df.format(dmg)));
        }
        return super.getExtraInfo(tool, modifierTag);
    }
}
