// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import c4.conarm.lib.armor.ArmorNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;
import c4.conarm.lib.modifiers.ArmorModifier;

public class ModDiamond extends ArmorModifier
{
    public ModDiamond() {
        super("diamond", 9237730);
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this), (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this), ModifierAspect.freeModifier });
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final ArmorNBT armorStats;
        final ArmorNBT data = armorStats = ArmorTagUtil.getArmorStats(rootCompound);
        armorStats.durability += 150;
        final ArmorNBT armorNBT = data;
        armorNBT.defense += 4.0f;
        final ArmorNBT armorNBT2 = data;
        armorNBT2.toughness += 2.0f;
        TagUtil.setToolTag(rootCompound, data.get());
    }
}
