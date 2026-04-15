// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.items.armor;

import slimeknights.tconstruct.library.tools.IToolPart;
import c4.conarm.lib.materials.ArmorMaterialType;
import c4.conarm.common.ConstructsRegistry;
import net.minecraft.inventory.EntityEquipmentSlot;
import c4.conarm.lib.armor.ArmorCore;

public class Boots extends ArmorCore
{
    public Boots(final String appearanceName) {
        super(EntityEquipmentSlot.FEET, appearanceName, ArmorMaterialType.core((IToolPart)ConstructsRegistry.bootsCore));
    }
}
