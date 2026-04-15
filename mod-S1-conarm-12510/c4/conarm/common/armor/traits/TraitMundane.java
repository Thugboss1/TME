// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.lib.traits.AbstractArmorTraitLeveled;

public class TraitMundane extends AbstractArmorTraitLeveled
{
    private static final float MODIFIER = 0.2f;
    
    public TraitMundane(final int lvl) {
        super("mundane", 4342338, 3, lvl);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (source.func_76364_f() instanceof EntityLivingBase) {
            final EntityLivingBase entityLiving = (EntityLivingBase)source.func_76364_f();
            if (entityLiving.func_184614_ca().func_190926_b()) {
                mods.addEffectiveness(0.2f * this.levels);
            }
        }
        return super.getModifications(player, mods, armor, source, damage, slot);
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = Util.translate("modifier.%s.extra", new Object[] { this.getIdentifier() });
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { Util.dfPercent.format(0.20000000298023224) }));
    }
}
