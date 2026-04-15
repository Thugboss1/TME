// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.items.armor;

import slimeknights.tconstruct.library.tools.IToolPart;
import c4.conarm.lib.materials.ArmorMaterialType;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.inventory.EntityEquipmentSlot;
import c4.conarm.lib.armor.ArmorCore;

public class Chestplate extends ArmorCore
{
    public Chestplate(final String appearanceName) {
        super(EntityEquipmentSlot.CHEST, appearanceName, ArmorMaterialType.core((IToolPart)ConstructsRegistry.chestCore));
    }
}
