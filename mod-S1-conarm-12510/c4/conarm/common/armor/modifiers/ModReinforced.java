// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.text.translation.I18n;
import java.util.List;
import slimeknights.tconstruct.tools.TinkerModifiers;
import slimeknights.tconstruct.library.Util;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.ModifierNBT;
import net.minecraft.nbt.NBTTagCompound;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModReinforced extends ArmorModifierTrait
{
    private static final float chancePerLevel = 0.2f;
    
    public ModReinforced() {
        super("reinforced", 5254787, 5, 0);
    }
    
    private float getReinforcedChance(final NBTTagCompound modifierTag) {
        final ModifierNBT data = ModifierNBT.readTag(modifierTag);
        return data.level * 0.2f;
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        if (this.getReinforcedChance(modifierTag) >= 1.0f) {
            rootCompound.func_74757_a("Unbreakable", true);
        }
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, int newDamage, final EntityPlayer player, final int slot) {
        if (player.func_130014_f_().field_72995_K) {
            return 0;
        }
        final NBTTagCompound tag = TinkerUtil.getModifierTag(armor, this.identifier);
        final float chance = this.getReinforcedChance(tag);
        if (chance >= ModReinforced.random.nextFloat()) {
            newDamage -= damage;
        }
        return Math.max(0, newDamage);
    }
    
    public String getLocalizedDesc() {
        return String.format(super.getLocalizedDesc(), Util.dfPercent.format(0.20000000298023224));
    }
    
    @Override
    public String getTooltip(final NBTTagCompound modifierTag, final boolean detailed) {
        final ModifierNBT data = ModifierNBT.readTag(modifierTag);
        if (data.level == this.maxLevel) {
            return Util.translate("modifier.%s.unbreakable", new Object[] { TinkerModifiers.modReinforced.getIdentifier() });
        }
        return super.getTooltip(modifierTag, detailed);
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getIdentifier());
        if (I18n.func_94522_b(loc)) {
            final float chance = this.getReinforcedChance(modifierTag);
            String chanceStr = Util.dfPercent.format(chance);
            if (chance >= 1.0f) {
                chanceStr = Util.translate("modifier.%s.unbreakable", new Object[] { TinkerModifiers.modReinforced.getIdentifier() });
            }
            return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { chanceStr }));
        }
        return super.getExtraInfo(tool, modifierTag);
    }
}
