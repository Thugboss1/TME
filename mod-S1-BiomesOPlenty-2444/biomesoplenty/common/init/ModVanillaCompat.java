// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import biomesoplenty.common.entities.projectiles.dispenser.DispenserBehaviorBOPBoat;
import biomesoplenty.common.entities.item.EntityBOPBoat;
import biomesoplenty.common.entities.projectiles.dispenser.DispenserBehaviorMudball;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.block.BlockDispenser;
import java.util.List;
import net.minecraft.world.gen.structure.WoodlandMansion;
import java.util.Collection;
import com.google.common.collect.Lists;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import biomesoplenty.common.util.biome.BiomeUtils;
import biomesoplenty.api.biome.BOPBiomes;
import com.google.common.base.Optional;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import biomesoplenty.common.world.BOPMapGenScatteredFeature;

public class ModVanillaCompat
{
    public static void init() {
        registerDispenserBehaviors();
        MapGenStructureIO.func_143034_b((Class)BOPMapGenScatteredFeature.Start.class, "BOPTemple");
        final List<Biome> mansionBiomes = BiomeUtils.filterPresentBiomes(BOPBiomes.coniferous_forest, BOPBiomes.dead_forest, BOPBiomes.ominous_woods, BOPBiomes.snowy_coniferous_forest, BOPBiomes.woodland);
        mansionBiomes.addAll(Lists.newArrayList((Object[])new Biome[] { Biomes.field_150585_R, Biomes.field_185430_ab }));
        WoodlandMansion.field_191072_a = mansionBiomes;
    }
    
    private static void registerDispenserBehaviors() {
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.mudball, (Object)new DispenserBehaviorMudball());
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_sacred_oak, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.SACRED_OAK));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_cherry, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.CHERRY));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_umbran, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.UMBRAN));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_fir, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.FIR));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_ethereal, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.ETHEREAL));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_magic, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.MAGIC));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_mangrove, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.MANGROVE));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_palm, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.PALM));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_redwood, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.REDWOOD));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_willow, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.WILLOW));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_pine, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.PINE));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_hellbark, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.HELLBARK));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_jacaranda, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.JACARANDA));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_mahogany, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.MAHOGANY));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_ebony, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.EBONY));
        BlockDispenser.field_149943_a.func_82595_a((Object)BOPItems.boat_eucalyptus, (Object)new DispenserBehaviorBOPBoat(EntityBOPBoat.Type.EUCALYPTUS));
    }
}
