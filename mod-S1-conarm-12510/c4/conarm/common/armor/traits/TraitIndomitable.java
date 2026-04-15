// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.lib.armor.ArmorNBT;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.common.armor.utils.ArmorTagUtil;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import net.minecraft.nbt.NBTTagCompound;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitIndomitable extends AbstractArmorTrait
{
    private static final float MULTIPLIER = 0.2f;
    
    public TraitIndomitable() {
        super("indomitable", 16777215);
    }
    
    public void applyEffect(final NBTTagCompound rootCompound, final NBTTagCompound modifierTag) {
        if (!TinkerUtil.hasTrait(rootCompound, this.identifier)) {
            final ArmorNBT data = ArmorTagUtil.getArmorStats(rootCompound);
            final ArmorNBT original = ArmorTagUtil.getOriginalArmorStats(rootCompound);
            final ArmorNBT armorNBT = data;
            armorNBT.defense += original.defense * 0.2f;
            final ArmorNBT armorNBT2 = data;
            armorNBT2.toughness += original.toughness * 0.2f;
            TagUtil.setToolTag(rootCompound, data.get());
        }
        super.applyEffect(rootCompound, modifierTag);
    }
}
