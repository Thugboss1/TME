// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.materials;

import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.materials.IMaterialStats;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.tools.TinkerTraits;
import slimeknights.tconstruct.library.traits.ITrait;
import c4.conarm.common.armor.traits.ArmorTraits;
import slimeknights.tconstruct.tools.TinkerMaterials;

public class ArmorMaterials
{
    public static void setupArmorMaterials() {
        addArmorTrait(TinkerMaterials.wood, (ITrait)ArmorTraits.ecological);
        addArmorTrait(TinkerMaterials.stone, (ITrait)ArmorTraits.cheapskate, (ITrait)ArmorTraits.cheap);
        addArmorTrait(TinkerMaterials.flint, (ITrait)ArmorTraits.mundane2, (ITrait)ArmorTraits.mundane);
        addArmorTrait(TinkerMaterials.obsidian, (ITrait)ArmorTraits.duritae);
        addArmorTrait(TinkerMaterials.cactus, (ITrait)ArmorTraits.spiny);
        addArmorTrait(TinkerMaterials.prismarine, (ITrait)ArmorTraits.aquaspeed);
        addArmorTrait(TinkerMaterials.prismarine, (ITrait)ArmorTraits.rough, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.netherrack, (ITrait)ArmorTraits.aridiculous, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.netherrack, (ITrait)ArmorTraits.infernal);
        addArmorTrait(TinkerMaterials.endstone, (ITrait)ArmorTraits.alien, (ITrait)ArmorTraits.enderport);
        addArmorTrait(TinkerMaterials.bone, (ITrait)ArmorTraits.calcic, (ITrait)ArmorTraits.skeletal);
        addArmorTrait(TinkerMaterials.paper, (ITrait)TinkerTraits.writable2, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.sponge, (ITrait)ArmorTraits.absorbent);
        addArmorTrait(TinkerMaterials.firewood, (ITrait)ArmorTraits.combustible);
        addArmorTrait(TinkerMaterials.slime, (ITrait)ArmorTraits.slimeyGreen);
        addArmorTrait(TinkerMaterials.slime, (ITrait)ArmorTraits.bouncy, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.blueslime, (ITrait)ArmorTraits.slimeyBlue);
        addArmorTrait(TinkerMaterials.blueslime, (ITrait)ArmorTraits.bouncy, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.knightslime, (ITrait)ArmorTraits.dramatic, (ITrait)ArmorTraits.invigorating);
        addArmorTrait(TinkerMaterials.magmaslime, (ITrait)ArmorTraits.autoforge, (ITrait)ArmorTraits.superhot);
        addArmorTrait(TinkerMaterials.iron, (ITrait)ArmorTraits.magnetic2, (ITrait)ArmorTraits.magnetic);
        addArmorTrait(TinkerMaterials.pigiron, (ITrait)ArmorTraits.baconlicious, ArmorMaterialType.CORE);
        addArmorTrait(TinkerMaterials.pigiron, (ITrait)ArmorTraits.tasty);
        addArmorTrait(TinkerMaterials.cobalt, (ITrait)ArmorTraits.featherweight, (ITrait)ArmorTraits.lightweight);
        addArmorTrait(TinkerMaterials.ardite, (ITrait)ArmorTraits.subterranean, (ITrait)ArmorTraits.petravidity);
        addArmorTrait(TinkerMaterials.manyullyn, (ITrait)ArmorTraits.vengeful, (ITrait)ArmorTraits.prideful);
        addArmorTrait(TinkerMaterials.copper, (ITrait)ArmorTraits.ambitious);
        addArmorTrait(TinkerMaterials.bronze, (ITrait)ArmorTraits.dense);
        addArmorTrait(TinkerMaterials.lead, (ITrait)ArmorTraits.heavy);
        addArmorTrait(TinkerMaterials.lead, (ITrait)ArmorTraits.shielding);
        addArmorTrait(TinkerMaterials.silver, (ITrait)ArmorTraits.blessed);
        addArmorTrait(TinkerMaterials.electrum, (ITrait)ArmorTraits.voltaic);
        addArmorTrait(TinkerMaterials.steel, (ITrait)ArmorTraits.steady, (ITrait)ArmorTraits.indomitable);
    }
    
    public static void addArmorTrait(final Material material, final ITrait trait) {
        addArmorTrait(material, trait, (ITrait)null);
    }
    
    public static void addArmorTrait(final Material material, final ITrait trait, final ITrait secondTrait) {
        material.addTrait(trait, ArmorMaterialType.CORE);
        if (secondTrait != null) {
            material.addTrait(secondTrait, ArmorMaterialType.PLATES);
            material.addTrait(secondTrait, ArmorMaterialType.TRIM);
        }
        else {
            material.addTrait(trait, ArmorMaterialType.PLATES);
            material.addTrait(trait, ArmorMaterialType.TRIM);
        }
    }
    
    public static void addArmorTrait(final Material material, final ITrait trait, final String type) {
        material.addTrait(trait, type);
    }
    
    public static void registerArmorMaterialStats() {
        Material.UNKNOWN.addStats((IMaterialStats)new TrimMaterialStats(0.0f));
        Material.UNKNOWN.addStats((IMaterialStats)new CoreMaterialStats(0.0f, 0.0f));
        Material.UNKNOWN.addStats((IMaterialStats)new PlatesMaterialStats(1.0f, 0.0f, 0.0f));
        TinkerRegistry.addMaterialStats(TinkerMaterials.wood, (IMaterialStats)new CoreMaterialStats(2.5f, 3.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.0f, 1.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(0.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.stone, (IMaterialStats)new CoreMaterialStats(8.7f, 5.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.5f, -3.5f, 0.0f), (IMaterialStats)new TrimMaterialStats(0.75f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.flint, (IMaterialStats)new CoreMaterialStats(10.0f, 4.5f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.6f, -5.0f, 1.0f), (IMaterialStats)new TrimMaterialStats(2.6f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.cactus, (IMaterialStats)new CoreMaterialStats(12.5f, 10.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.85f, 0.75f, 0.0f), (IMaterialStats)new TrimMaterialStats(3.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.bone, (IMaterialStats)new CoreMaterialStats(12.0f, 4.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.1f, 3.5f, 1.0f), (IMaterialStats)new TrimMaterialStats(5.3f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.obsidian, (IMaterialStats)new CoreMaterialStats(9.5f, 16.2f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.9f, -8.0f, 3.5f), (IMaterialStats)new TrimMaterialStats(7.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.prismarine, (IMaterialStats)new CoreMaterialStats(16.0f, 18.8f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.6f, -10.0f, 2.0f), (IMaterialStats)new TrimMaterialStats(8.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.endstone, (IMaterialStats)new CoreMaterialStats(15.5f, 9.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.85f, 0.0f, 1.0f), (IMaterialStats)new TrimMaterialStats(2.7f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.paper, (IMaterialStats)new CoreMaterialStats(0.4f, 0.5f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.1f, 0.3f, 0.0f), (IMaterialStats)new TrimMaterialStats(0.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.sponge, (IMaterialStats)new CoreMaterialStats(21.0f, 1.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.2f, 13.0f, 5.0f), (IMaterialStats)new TrimMaterialStats(13.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.slime, (IMaterialStats)new CoreMaterialStats(20.7f, 2.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.7f, 0.0f, 2.0f), (IMaterialStats)new TrimMaterialStats(14.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.blueslime, (IMaterialStats)new CoreMaterialStats(19.5f, 1.8f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.3f, -3.5f, 2.25f), (IMaterialStats)new TrimMaterialStats(12.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.knightslime, (IMaterialStats)new CoreMaterialStats(20.0f, 17.1f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.5f, 16.7f, 1.0f), (IMaterialStats)new TrimMaterialStats(9.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.magmaslime, (IMaterialStats)new CoreMaterialStats(18.0f, 19.4f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.85f, -12.0f, 2.5f), (IMaterialStats)new TrimMaterialStats(10.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.netherrack, (IMaterialStats)new CoreMaterialStats(13.5f, 5.3f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.85f, -10.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(5.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.cobalt, (IMaterialStats)new CoreMaterialStats(19.5f, 15.6f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.9f, 8.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(14.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.ardite, (IMaterialStats)new CoreMaterialStats(20.5f, 13.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.4f, -12.0f, 4.0f), (IMaterialStats)new TrimMaterialStats(16.2f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.manyullyn, (IMaterialStats)new CoreMaterialStats(19.7f, 20.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.0f, 13.0f, 3.0f), (IMaterialStats)new TrimMaterialStats(3.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.firewood, (IMaterialStats)new CoreMaterialStats(17.0f, 17.5f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.0f, -12.0f, 0.5f), (IMaterialStats)new TrimMaterialStats(10.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.iron, (IMaterialStats)new CoreMaterialStats(12.0f, 15.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.85f, 5.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(3.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.pigiron, (IMaterialStats)new CoreMaterialStats(15.0f, 16.7f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.2f, 0.0f, 1.0f), (IMaterialStats)new TrimMaterialStats(10.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.copper, (IMaterialStats)new CoreMaterialStats(12.0f, 8.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.05f, 2.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(8.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.bronze, (IMaterialStats)new CoreMaterialStats(16.0f, 12.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.1f, 5.5f, 1.25f), (IMaterialStats)new TrimMaterialStats(6.5f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.lead, (IMaterialStats)new CoreMaterialStats(16.0f, 11.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.7f, -3.5f, 2.0f), (IMaterialStats)new TrimMaterialStats(8.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.silver, (IMaterialStats)new CoreMaterialStats(13.0f, 17.0f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.95f, 3.5f, 2.0f), (IMaterialStats)new TrimMaterialStats(10.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.electrum, (IMaterialStats)new CoreMaterialStats(3.5f, 8.1f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(1.1f, -1.0f, 0.0f), (IMaterialStats)new TrimMaterialStats(13.0f) });
        TinkerRegistry.addMaterialStats(TinkerMaterials.steel, (IMaterialStats)new CoreMaterialStats(17.0f, 18.4f), new IMaterialStats[] { (IMaterialStats)new PlatesMaterialStats(0.9f, 10.0f, 4.5f), (IMaterialStats)new TrimMaterialStats(1.0f) });
    }
}
