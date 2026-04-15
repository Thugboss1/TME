// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.lib.armor.ArmorNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSkeletal extends AbstractArmorTrait
{
    private static final float MULTIPLIER = 0.5f;
    
    public TraitSkeletal() {
        super("skeletal", TextFormatting.WHITE);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        super.applyEffect(rootCompound, modifierTag);
        final ArmorNBT data = ArmorTagUtil.getArmorStats(rootCompound);
        final ArmorNBT original = ArmorTagUtil.getOriginalArmorStats(rootCompound);
        final ArmorNBT armorNBT = data;
        armorNBT.toughness += original.toughness * 0.5f;
        TagUtil.setToolTag(rootCompound, data.get());
    }
}
