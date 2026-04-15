// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.biome;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import net.minecraft.world.biome.Biome;
import com.google.common.base.Optional;
import net.minecraft.world.WorldType;
import java.util.List;

public class BOPBiomes
{
    public static final IBiomeRegistry REG_INSTANCE;
    public static List<WorldType> excludedDecoratedWorldTypes;
    public static Optional<Biome> alps;
    public static Optional<Biome> bamboo_forest;
    public static Optional<Biome> bayou;
    public static Optional<Biome> bog;
    public static Optional<Biome> boreal_forest;
    public static Optional<Biome> brushland;
    public static Optional<Biome> chaparral;
    public static Optional<Biome> cherry_blossom_grove;
    public static Optional<Biome> cold_desert;
    public static Optional<Biome> coniferous_forest;
    public static Optional<Biome> crag;
    public static Optional<Biome> dead_forest;
    public static Optional<Biome> dead_swamp;
    public static Optional<Biome> eucalyptus_forest;
    public static Optional<Biome> fen;
    public static Optional<Biome> flower_field;
    public static Optional<Biome> grassland;
    public static Optional<Biome> grove;
    public static Optional<Biome> highland;
    public static Optional<Biome> land_of_lakes;
    public static Optional<Biome> lavender_fields;
    public static Optional<Biome> lush_desert;
    public static Optional<Biome> lush_swamp;
    public static Optional<Biome> mangrove;
    public static Optional<Biome> maple_woods;
    public static Optional<Biome> marsh;
    public static Optional<Biome> meadow;
    public static Optional<Biome> moor;
    public static Optional<Biome> mountain;
    public static Optional<Biome> mystic_grove;
    public static Optional<Biome> ominous_woods;
    public static Optional<Biome> orchard;
    public static Optional<Biome> outback;
    public static Optional<Biome> overgrown_cliffs;
    public static Optional<Biome> prairie;
    public static Optional<Biome> quagmire;
    public static Optional<Biome> rainforest;
    public static Optional<Biome> redwood_forest;
    public static Optional<Biome> sacred_springs;
    public static Optional<Biome> seasonal_forest;
    public static Optional<Biome> shield;
    public static Optional<Biome> shrubland;
    public static Optional<Biome> snowy_coniferous_forest;
    public static Optional<Biome> snowy_forest;
    public static Optional<Biome> steppe;
    public static Optional<Biome> temperate_rainforest;
    public static Optional<Biome> tropical_rainforest;
    public static Optional<Biome> tundra;
    public static Optional<Biome> wasteland;
    public static Optional<Biome> wetland;
    public static Optional<Biome> woodland;
    public static Optional<Biome> xeric_shrubland;
    public static Optional<Biome> alps_foothills;
    public static Optional<Biome> mountain_foothills;
    public static Optional<Biome> redwood_forest_edge;
    public static Optional<Biome> pasture;
    public static Optional<Biome> glacier;
    public static Optional<Biome> oasis;
    public static Optional<Biome> snowy_tundra;
    public static Optional<Biome> coral_reef;
    public static Optional<Biome> kelp_forest;
    public static Optional<Biome> origin_island;
    public static Optional<Biome> tropical_island;
    public static Optional<Biome> volcanic_island;
    public static Optional<Biome> flower_island;
    public static Optional<Biome> gravel_beach;
    public static Optional<Biome> white_beach;
    public static Optional<Biome> origin_beach;
    public static Optional<Biome> corrupted_sands;
    public static Optional<Biome> fungi_forest;
    public static Optional<Biome> phantasmagoric_inferno;
    public static Optional<Biome> undergarden;
    public static Optional<Biome> visceral_heap;
    public static IExtendedBiome end_extension;
    public static IExtendedBiome mushroom_island_extension;
    public static IExtendedBiome plains_extension;
    public static IExtendedBiome flower_forest_extension;
    public static IExtendedBiome forest_extension;
    public static IExtendedBiome forest_hills_extension;
    public static IExtendedBiome jungle_extension;
    public static IExtendedBiome jungle_hills_extension;
    public static IExtendedBiome desert_extension;
    public static IExtendedBiome desert_hills_extension;
    public static IExtendedBiome taiga_extension;
    public static IExtendedBiome taiga_hills_extension;
    public static IExtendedBiome mesa_extension;
    public static IExtendedBiome mesa_plateau_extension;
    public static IExtendedBiome ice_plains_extension;
    public static IExtendedBiome ice_mountains_extension;
    public static IExtendedBiome extreme_hills_extension;
    public static IExtendedBiome extreme_hills_plus_extension;
    public static IExtendedBiome swampland_extension;
    public static IExtendedBiome birch_forest_extension;
    public static IExtendedBiome birch_forest_hills_extension;
    public static IExtendedBiome roofed_forest_extension;
    public static IExtendedBiome savanna_extension;
    public static IExtendedBiome savanna_plateau_extension;
    public static IExtendedBiome ocean_extension;
    public static IExtendedBiome cold_taiga_extension;
    public static IExtendedBiome cold_taiga_hills_extension;
    public static IExtendedBiome mega_taiga_extension;
    public static IExtendedBiome mega_taiga_hills_extension;
    public static IExtendedBiome hell_extension;
    public static IExtendedBiome beach_extension;
    
    private static IBiomeRegistry createRegistry() {
        IBiomeRegistry instance = null;
        try {
            instance = (IBiomeRegistry)Class.forName("biomesoplenty.common.init.ModBiomes").newInstance();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return instance;
    }
    
    static {
        REG_INSTANCE = createRegistry();
        BOPBiomes.excludedDecoratedWorldTypes = Lists.newArrayList();
        BOPBiomes.alps = (Optional<Biome>)Optional.absent();
        BOPBiomes.bamboo_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.bayou = (Optional<Biome>)Optional.absent();
        BOPBiomes.bog = (Optional<Biome>)Optional.absent();
        BOPBiomes.boreal_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.brushland = (Optional<Biome>)Optional.absent();
        BOPBiomes.chaparral = (Optional<Biome>)Optional.absent();
        BOPBiomes.cherry_blossom_grove = (Optional<Biome>)Optional.absent();
        BOPBiomes.cold_desert = (Optional<Biome>)Optional.absent();
        BOPBiomes.coniferous_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.crag = (Optional<Biome>)Optional.absent();
        BOPBiomes.dead_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.dead_swamp = (Optional<Biome>)Optional.absent();
        BOPBiomes.eucalyptus_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.fen = (Optional<Biome>)Optional.absent();
        BOPBiomes.flower_field = (Optional<Biome>)Optional.absent();
        BOPBiomes.grassland = (Optional<Biome>)Optional.absent();
        BOPBiomes.grove = (Optional<Biome>)Optional.absent();
        BOPBiomes.highland = (Optional<Biome>)Optional.absent();
        BOPBiomes.land_of_lakes = (Optional<Biome>)Optional.absent();
        BOPBiomes.lavender_fields = (Optional<Biome>)Optional.absent();
        BOPBiomes.lush_desert = (Optional<Biome>)Optional.absent();
        BOPBiomes.lush_swamp = (Optional<Biome>)Optional.absent();
        BOPBiomes.mangrove = (Optional<Biome>)Optional.absent();
        BOPBiomes.maple_woods = (Optional<Biome>)Optional.absent();
        BOPBiomes.marsh = (Optional<Biome>)Optional.absent();
        BOPBiomes.meadow = (Optional<Biome>)Optional.absent();
        BOPBiomes.moor = (Optional<Biome>)Optional.absent();
        BOPBiomes.mountain = (Optional<Biome>)Optional.absent();
        BOPBiomes.mystic_grove = (Optional<Biome>)Optional.absent();
        BOPBiomes.ominous_woods = (Optional<Biome>)Optional.absent();
        BOPBiomes.orchard = (Optional<Biome>)Optional.absent();
        BOPBiomes.outback = (Optional<Biome>)Optional.absent();
        BOPBiomes.overgrown_cliffs = (Optional<Biome>)Optional.absent();
        BOPBiomes.prairie = (Optional<Biome>)Optional.absent();
        BOPBiomes.quagmire = (Optional<Biome>)Optional.absent();
        BOPBiomes.rainforest = (Optional<Biome>)Optional.absent();
        BOPBiomes.redwood_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.sacred_springs = (Optional<Biome>)Optional.absent();
        BOPBiomes.seasonal_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.shield = (Optional<Biome>)Optional.absent();
        BOPBiomes.shrubland = (Optional<Biome>)Optional.absent();
        BOPBiomes.snowy_coniferous_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.snowy_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.steppe = (Optional<Biome>)Optional.absent();
        BOPBiomes.temperate_rainforest = (Optional<Biome>)Optional.absent();
        BOPBiomes.tropical_rainforest = (Optional<Biome>)Optional.absent();
        BOPBiomes.tundra = (Optional<Biome>)Optional.absent();
        BOPBiomes.wasteland = (Optional<Biome>)Optional.absent();
        BOPBiomes.wetland = (Optional<Biome>)Optional.absent();
        BOPBiomes.woodland = (Optional<Biome>)Optional.absent();
        BOPBiomes.xeric_shrubland = (Optional<Biome>)Optional.absent();
        BOPBiomes.alps_foothills = (Optional<Biome>)Optional.absent();
        BOPBiomes.mountain_foothills = (Optional<Biome>)Optional.absent();
        BOPBiomes.redwood_forest_edge = (Optional<Biome>)Optional.absent();
        BOPBiomes.pasture = (Optional<Biome>)Optional.absent();
        BOPBiomes.glacier = (Optional<Biome>)Optional.absent();
        BOPBiomes.oasis = (Optional<Biome>)Optional.absent();
        BOPBiomes.snowy_tundra = (Optional<Biome>)Optional.absent();
        BOPBiomes.coral_reef = (Optional<Biome>)Optional.absent();
        BOPBiomes.kelp_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.origin_island = (Optional<Biome>)Optional.absent();
        BOPBiomes.tropical_island = (Optional<Biome>)Optional.absent();
        BOPBiomes.volcanic_island = (Optional<Biome>)Optional.absent();
        BOPBiomes.flower_island = (Optional<Biome>)Optional.absent();
        BOPBiomes.gravel_beach = (Optional<Biome>)Optional.absent();
        BOPBiomes.white_beach = (Optional<Biome>)Optional.absent();
        BOPBiomes.origin_beach = (Optional<Biome>)Optional.absent();
        BOPBiomes.corrupted_sands = (Optional<Biome>)Optional.absent();
        BOPBiomes.fungi_forest = (Optional<Biome>)Optional.absent();
        BOPBiomes.phantasmagoric_inferno = (Optional<Biome>)Optional.absent();
        BOPBiomes.undergarden = (Optional<Biome>)Optional.absent();
        BOPBiomes.visceral_heap = (Optional<Biome>)Optional.absent();
    }
    
    public interface IBiomeRegistry
    {
        IExtendedBiome registerBiome(final IExtendedBiome p0, final String p1);
        
        IExtendedBiome getExtendedBiome(final Biome p0);
        
        ImmutableSet<Biome> getPresentBiomes();
    }
}
