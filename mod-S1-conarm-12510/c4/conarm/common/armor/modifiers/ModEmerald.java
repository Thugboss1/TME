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

public class ModEmerald extends ArmorModifier
{
    public ModEmerald() {
        super("emerald", 4322180);
        this.addAspects(new ModifierAspect[] { (ModifierAspect)new ModifierAspect.SingleAspect((IModifier)this), (ModifierAspect)new ModifierAspect.DataAspect((IModifier)this), ModifierAspect.freeModifier });
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        final ArmorNBT data = ArmorTagUtil.getArmorStats(rootCompound);
        final ArmorNBT base = ArmorTagUtil.getOriginalArmorStats(rootCompound);
        final ArmorNBT armorNBT = data;
        armorNBT.durability += base.durability / 2;
        data.toughness = Math.max(2.0f, data.toughness);
        TagUtil.setToolTag(rootCompound, data.get());
    }
}
