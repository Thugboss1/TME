// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.constructsarmory;

import slimeknights.tconstruct.library.TinkerRegistry;
import c4.conarm.lib.materials.TrimMaterialStats;
import c4.conarm.lib.materials.PlatesMaterialStats;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import c4.conarm.lib.materials.CoreMaterialStats;
import slimeknights.tconstruct.library.traits.ITrait;
import c4.conarm.lib.materials.ArmorMaterials;
import c4.conarm.common.armor.traits.ArmorTraits;
import com.meteor.extrabotany.common.integration.tinkerconstruct.TConstructCompat;

public class ConstructsArmoryCompat
{
    public static void init() {
        ArmorMaterials.addArmorTrait(TConstructCompat.orichalcos, (ITrait)ArmorTraits.featherweight, (ITrait)ArmorTraits.lightweight);
        ArmorMaterials.addArmorTrait(TConstructCompat.orichalcos, (ITrait)ArmorTraits.subterranean, (ITrait)ArmorTraits.petravidity);
        ArmorMaterials.addArmorTrait(TConstructCompat.orichalcos, (ITrait)ArmorTraits.vengeful, (ITrait)ArmorTraits.prideful);
        TinkerRegistry.addMaterialStats(TConstructCompat.orichalcos, (IMaterialStats)new CoreMaterialStats(25.0f, 25.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.0f, 15.0f, 4.0f), (IMaterialStats)new TrimMaterialStats(4.5f) });
        TinkerRegistry.addMaterialStats(TConstructCompat.material, (IMaterialStats)new CoreMaterialStats(13.0f, 16.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.95f, 5.0f, 1.0f), (IMaterialStats)new TrimMaterialStats(3.5f) });
    }
}
