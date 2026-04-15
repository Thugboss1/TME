// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import biomesoplenty.common.command.BOPCommand;
import java.util.ArrayList;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.DimensionType;
import biomesoplenty.common.world.WorldProviderBOPHell;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.common.BiomeDictionary;
import biomesoplenty.common.biome.vanilla.BiomeExtBeach;
import biomesoplenty.common.biome.vanilla.BiomeExtHell;
import biomesoplenty.common.biome.vanilla.BiomeExtTaigaHills;
import biomesoplenty.common.biome.vanilla.BiomeExtTaiga;
import biomesoplenty.common.biome.vanilla.BiomeExtSwampland;
import biomesoplenty.common.biome.vanilla.BiomeExtSavannaPlateau;
import biomesoplenty.common.biome.vanilla.BiomeExtSavanna;
import biomesoplenty.common.biome.vanilla.BiomeExtRoofedForest;
import biomesoplenty.common.biome.vanilla.BiomeExtPlains;
import biomesoplenty.common.biome.vanilla.BiomeExtOcean;
import biomesoplenty.common.biome.vanilla.BiomeExtMesaPlateau;
import biomesoplenty.common.biome.vanilla.BiomeExtMesa;
import biomesoplenty.common.biome.vanilla.BiomeExtMegaTaigaHills;
import biomesoplenty.common.biome.vanilla.BiomeExtMegaTaiga;
import biomesoplenty.common.biome.vanilla.BiomeExtJungleHills;
import biomesoplenty.common.biome.vanilla.BiomeExtJungle;
import biomesoplenty.common.biome.vanilla.BiomeExtIceMountains;
import biomesoplenty.common.biome.vanilla.BiomeExtIcePlains;
import biomesoplenty.common.biome.vanilla.BiomeExtForestHills;
import biomesoplenty.common.biome.vanilla.BiomeExtForest;
import biomesoplenty.common.biome.vanilla.BiomeExtFlowerForest;
import biomesoplenty.common.biome.vanilla.BiomeExtExtremeHillsPlus;
import biomesoplenty.common.biome.vanilla.BiomeExtExtremeHills;
import biomesoplenty.common.biome.vanilla.BiomeExtDesertHills;
import biomesoplenty.common.biome.vanilla.BiomeExtDesert;
import biomesoplenty.common.biome.vanilla.BiomeExtColdTaigaHills;
import biomesoplenty.common.biome.vanilla.BiomeExtColdTaiga;
import biomesoplenty.common.biome.vanilla.BiomeExtBirchForestHills;
import biomesoplenty.common.biome.vanilla.BiomeExtBirchForest;
import biomesoplenty.common.biome.vanilla.BiomeExtMushroomIsland;
import biomesoplenty.common.biome.vanilla.BiomeExtEnd;
import biomesoplenty.common.biome.nether.BiomeVisceralHeap;
import biomesoplenty.common.biome.nether.BiomeUndergarden;
import biomesoplenty.common.biome.nether.BiomePhantasmagoricInferno;
import biomesoplenty.common.biome.nether.BiomeFungiForest;
import biomesoplenty.common.biome.nether.BOPHellBiome;
import biomesoplenty.common.biome.nether.BiomeCorruptedSands;
import biomesoplenty.common.biome.overworld.BiomeGenFlowerIsland;
import biomesoplenty.common.biome.overworld.BiomeGenVolcanicIsland;
import biomesoplenty.common.biome.overworld.BiomeGenTropicalIsland;
import biomesoplenty.common.biome.overworld.BiomeGenOriginIsland;
import com.google.common.base.Optional;
import biomesoplenty.common.biome.overworld.BiomeGenKelpForest;
import biomesoplenty.common.biome.overworld.BiomeGenCoralReef;
import biomesoplenty.common.biome.overworld.BiomeGenOasis;
import biomesoplenty.common.biome.overworld.BiomeGenGlacier;
import biomesoplenty.common.biome.overworld.BiomeGenPasture;
import biomesoplenty.common.biome.overworld.BiomeGenXericShrubland;
import biomesoplenty.common.biome.overworld.BiomeGenWoodland;
import biomesoplenty.common.biome.overworld.BiomeGenWetland;
import biomesoplenty.common.biome.overworld.BiomeGenWasteland;
import biomesoplenty.common.biome.overworld.BiomeGenTundra;
import biomesoplenty.common.biome.overworld.BiomeGenTropicalRainforest;
import biomesoplenty.common.biome.overworld.BiomeGenTemperateRainforest;
import biomesoplenty.common.biome.overworld.BiomeGenSteppe;
import biomesoplenty.common.biome.overworld.BiomeGenSnowyForest;
import biomesoplenty.common.biome.overworld.BiomeGenSnowyConiferousForest;
import biomesoplenty.common.biome.overworld.BiomeGenShrubland;
import biomesoplenty.common.biome.overworld.BiomeGenShield;
import biomesoplenty.common.biome.overworld.BiomeGenSeasonalForest;
import biomesoplenty.common.biome.overworld.BiomeGenSacredSprings;
import biomesoplenty.common.biome.overworld.BiomeGenRedwoodForest;
import biomesoplenty.common.biome.overworld.BiomeGenRainforest;
import biomesoplenty.common.biome.overworld.BiomeGenQuagmire;
import biomesoplenty.common.biome.overworld.BiomeGenPrairie;
import biomesoplenty.common.biome.overworld.BiomeGenOvergrownCliffs;
import biomesoplenty.common.biome.overworld.BiomeGenOutback;
import biomesoplenty.common.biome.overworld.BiomeGenOrchard;
import biomesoplenty.common.biome.overworld.BiomeGenOminousWoods;
import biomesoplenty.common.biome.overworld.BiomeGenMysticGrove;
import biomesoplenty.common.biome.overworld.BiomeGenMountain;
import biomesoplenty.common.biome.overworld.BiomeGenMoor;
import biomesoplenty.common.biome.overworld.BiomeGenMeadow;
import biomesoplenty.common.biome.overworld.BiomeGenMarsh;
import biomesoplenty.common.biome.overworld.BiomeGenMapleWoods;
import biomesoplenty.common.biome.overworld.BiomeGenMangrove;
import biomesoplenty.common.biome.overworld.BiomeGenLushSwamp;
import biomesoplenty.common.biome.overworld.BiomeGenLushDesert;
import biomesoplenty.common.biome.overworld.BiomeGenLavenderFields;
import biomesoplenty.common.biome.overworld.BiomeGenLandOfLakes;
import biomesoplenty.common.biome.overworld.BiomeGenHighland;
import biomesoplenty.common.biome.overworld.BiomeGenGrove;
import biomesoplenty.common.biome.overworld.BiomeGenGrassland;
import biomesoplenty.common.biome.overworld.BiomeGenFlowerField;
import biomesoplenty.common.biome.overworld.BiomeGenFen;
import biomesoplenty.common.biome.overworld.BiomeGenEucalyptusForest;
import biomesoplenty.common.biome.overworld.BiomeGenDeadSwamp;
import biomesoplenty.common.biome.overworld.BiomeGenDeadForest;
import biomesoplenty.common.biome.overworld.BiomeGenCrag;
import biomesoplenty.common.biome.overworld.BiomeGenConiferousForest;
import biomesoplenty.common.biome.overworld.BiomeGenColdDesert;
import biomesoplenty.common.biome.overworld.BiomeGenCherryBlossomGrove;
import biomesoplenty.common.biome.overworld.BiomeGenChaparral;
import biomesoplenty.common.biome.overworld.BiomeGenBrushland;
import biomesoplenty.common.biome.overworld.BiomeGenBorealForest;
import biomesoplenty.common.biome.overworld.BiomeGenBog;
import biomesoplenty.common.biome.overworld.BiomeGenBayou;
import biomesoplenty.common.biome.overworld.BiomeGenBambooForest;
import biomesoplenty.common.biome.overworld.BiomeGenAlps;
import biomesoplenty.common.biome.overworld.BiomeGenOriginBeach;
import biomesoplenty.common.biome.overworld.BiomeGenWhiteBeach;
import biomesoplenty.common.biome.overworld.BOPOverworldBiome;
import biomesoplenty.common.biome.overworld.BiomeGenGravelBeach;
import net.minecraft.init.Biomes;
import java.util.Iterator;
import net.minecraft.world.WorldType;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.util.HashSet;
import com.google.common.collect.Sets;
import java.util.HashMap;
import biomesoplenty.common.util.config.BOPConfig;
import biomesoplenty.core.BiomesOPlenty;
import java.util.List;
import net.minecraft.world.biome.Biome;
import biomesoplenty.api.biome.IExtendedBiome;
import java.util.Set;
import java.util.Map;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.world.WorldTypeBOP;
import java.io.File;
import biomesoplenty.api.biome.BOPBiomes;

public class ModBiomes implements BOPBiomes.IBiomeRegistry
{
    public static final File BIOMES_DIR;
    public static final File DEFAULTS_DIR;
    public static final File BOP_DEFAULTS_DIR;
    public static final File VANILLA_DEFAULTS_DIR;
    public static WorldTypeBOP worldTypeBOP;
    private static int nextBiomeId;
    private static File biomeIdMapFile;
    private static IConfigObj biomeIdMapConf;
    protected static Map<String, Integer> biomeIdMap;
    private static Set<Integer> idsReservedInConfig;
    private static Map<Integer, IExtendedBiome> biomeWrapperMap;
    public static Set<Biome> presentBiomes;
    public static Map<Integer, List<Integer>> subBiomesMap;
    public static Map<Integer, Integer> islandBiomesMap;
    public static int totalIslandBiomesWeight;
    
    public static void init() {
        ModBiomes.worldTypeBOP = new WorldTypeBOP();
        ModBiomes.biomeIdMapFile = new File(BiomesOPlenty.configDirectory, "biome_ids.json");
        ModBiomes.biomeIdMapConf = new BOPConfig.ConfigFileObj(ModBiomes.biomeIdMapFile);
        ModBiomes.biomeIdMap = new HashMap<String, Integer>();
        ModBiomes.presentBiomes = Sets.newHashSet();
        ModBiomes.idsReservedInConfig = new HashSet<Integer>();
        for (final String biomeIdName : ModBiomes.biomeIdMapConf.getKeys()) {
            final Integer reservedId = ModBiomes.biomeIdMapConf.getInt(biomeIdName);
            if (reservedId != null && reservedId > -1) {
                ModBiomes.idsReservedInConfig.add(reservedId);
            }
        }
        if (!ModBiomes.BIOMES_DIR.exists()) {
            ModBiomes.BIOMES_DIR.mkdir();
            try {
                new File(ModBiomes.BIOMES_DIR, "Put biome config files here").createNewFile();
            }
            catch (final IOException ex) {}
        }
        try {
            FileUtils.deleteDirectory(ModBiomes.DEFAULTS_DIR);
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Could not delete default biome config directory!");
        }
        ModBiomes.DEFAULTS_DIR.mkdir();
        initSubBiomes();
        registerBiomes();
        registerBiomeDictionaryTags();
        initExtendedBiomes();
        registerNetherOverride();
        BOPConfig.writeFile(ModBiomes.biomeIdMapFile, ModBiomes.biomeIdMap);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_151360_e);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_180271_f);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_77137_b);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_77136_e);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_77138_c);
        BOPBiomes.excludedDecoratedWorldTypes.add(WorldType.field_77135_d);
    }
    
    public static void initSubBiomes() {
        ModBiomes.subBiomesMap = new HashMap<Integer, List<Integer>>();
        setSubBiome(Biomes.field_76769_d, Biomes.field_76786_s);
        setSubBiome(Biomes.field_76767_f, Biomes.field_76785_t);
        setSubBiome(Biomes.field_150583_P, Biomes.field_150582_Q);
        setSubBiome(Biomes.field_150585_R, Biomes.field_76772_c);
        setSubBiome(Biomes.field_76768_g, Biomes.field_76784_u);
        setSubBiome(Biomes.field_150578_U, Biomes.field_150581_V);
        setSubBiome(Biomes.field_150584_S, Biomes.field_150579_T);
        setSubBiome(Biomes.field_76772_c, Biomes.field_76785_t, Biomes.field_76767_f);
        setSubBiome(Biomes.field_76774_n, Biomes.field_76775_o);
        setSubBiome(Biomes.field_76782_w, Biomes.field_76792_x);
        setSubBiome(Biomes.field_76770_e, Biomes.field_150580_W);
        setSubBiome(Biomes.field_150588_X, Biomes.field_150587_Y);
        setSubBiome(Biomes.field_150607_aa, Biomes.field_150589_Z);
        setSubBiome(Biomes.field_76771_b, Biomes.field_150575_M);
    }
    
    private static void registerBiomes() {
        BOPBiomes.gravel_beach = registerOverworldBiome(new BiomeGenGravelBeach());
        BOPBiomes.white_beach = registerOverworldBiome(new BiomeGenWhiteBeach());
        BOPBiomes.origin_beach = registerOverworldBiome(new BiomeGenOriginBeach());
        BOPBiomes.alps = registerOverworldBiome(new BiomeGenAlps(BiomeGenAlps.AlpsType.ALPS));
        BOPBiomes.bamboo_forest = registerOverworldBiome(new BiomeGenBambooForest());
        BOPBiomes.bayou = registerOverworldBiome(new BiomeGenBayou());
        BOPBiomes.bog = registerOverworldBiome(new BiomeGenBog());
        BOPBiomes.boreal_forest = registerOverworldBiome(new BiomeGenBorealForest());
        BOPBiomes.brushland = registerOverworldBiome(new BiomeGenBrushland());
        BOPBiomes.chaparral = registerOverworldBiome(new BiomeGenChaparral());
        BOPBiomes.cherry_blossom_grove = registerOverworldBiome(new BiomeGenCherryBlossomGrove());
        BOPBiomes.cold_desert = registerOverworldBiome(new BiomeGenColdDesert());
        BOPBiomes.coniferous_forest = registerOverworldBiome(new BiomeGenConiferousForest());
        BOPBiomes.crag = registerOverworldBiome(new BiomeGenCrag());
        BOPBiomes.dead_forest = registerOverworldBiome(new BiomeGenDeadForest());
        BOPBiomes.dead_swamp = registerOverworldBiome(new BiomeGenDeadSwamp());
        BOPBiomes.eucalyptus_forest = registerOverworldBiome(new BiomeGenEucalyptusForest());
        BOPBiomes.fen = registerOverworldBiome(new BiomeGenFen());
        BOPBiomes.flower_field = registerOverworldBiome(new BiomeGenFlowerField());
        BOPBiomes.grassland = registerOverworldBiome(new BiomeGenGrassland());
        BOPBiomes.grove = registerOverworldBiome(new BiomeGenGrove());
        BOPBiomes.highland = registerOverworldBiome(new BiomeGenHighland());
        BOPBiomes.land_of_lakes = registerOverworldBiome(new BiomeGenLandOfLakes());
        BOPBiomes.lavender_fields = registerOverworldBiome(new BiomeGenLavenderFields());
        BOPBiomes.lush_desert = registerOverworldBiome(new BiomeGenLushDesert());
        BOPBiomes.lush_swamp = registerOverworldBiome(new BiomeGenLushSwamp());
        BOPBiomes.mangrove = registerOverworldBiome(new BiomeGenMangrove());
        BOPBiomes.maple_woods = registerOverworldBiome(new BiomeGenMapleWoods());
        BOPBiomes.marsh = registerOverworldBiome(new BiomeGenMarsh());
        BOPBiomes.meadow = registerOverworldBiome(new BiomeGenMeadow());
        BOPBiomes.moor = registerOverworldBiome(new BiomeGenMoor());
        BOPBiomes.mountain = registerOverworldBiome(new BiomeGenMountain(BiomeGenMountain.MountainType.MOUNTAIN));
        BOPBiomes.mystic_grove = registerOverworldBiome(new BiomeGenMysticGrove());
        BOPBiomes.ominous_woods = registerOverworldBiome(new BiomeGenOminousWoods());
        BOPBiomes.orchard = registerOverworldBiome(new BiomeGenOrchard());
        BOPBiomes.outback = registerOverworldBiome(new BiomeGenOutback());
        BOPBiomes.overgrown_cliffs = registerOverworldBiome(new BiomeGenOvergrownCliffs());
        BOPBiomes.prairie = registerOverworldBiome(new BiomeGenPrairie());
        BOPBiomes.quagmire = registerOverworldBiome(new BiomeGenQuagmire());
        BOPBiomes.rainforest = registerOverworldBiome(new BiomeGenRainforest());
        BOPBiomes.redwood_forest = registerOverworldBiome(new BiomeGenRedwoodForest(BiomeGenRedwoodForest.ForestType.REDWOOD_FOREST));
        BOPBiomes.sacred_springs = registerOverworldBiome(new BiomeGenSacredSprings());
        BOPBiomes.seasonal_forest = registerOverworldBiome(new BiomeGenSeasonalForest());
        BOPBiomes.shield = registerOverworldBiome(new BiomeGenShield());
        BOPBiomes.shrubland = registerOverworldBiome(new BiomeGenShrubland());
        BOPBiomes.snowy_coniferous_forest = registerOverworldBiome(new BiomeGenSnowyConiferousForest());
        BOPBiomes.snowy_forest = registerOverworldBiome(new BiomeGenSnowyForest());
        BOPBiomes.steppe = registerOverworldBiome(new BiomeGenSteppe());
        BOPBiomes.temperate_rainforest = registerOverworldBiome(new BiomeGenTemperateRainforest());
        BOPBiomes.tropical_rainforest = registerOverworldBiome(new BiomeGenTropicalRainforest());
        BOPBiomes.tundra = registerOverworldBiome(new BiomeGenTundra(BiomeGenTundra.TundraType.TUNDRA));
        BOPBiomes.wasteland = registerOverworldBiome(new BiomeGenWasteland());
        BOPBiomes.wetland = registerOverworldBiome(new BiomeGenWetland());
        BOPBiomes.woodland = registerOverworldBiome(new BiomeGenWoodland());
        BOPBiomes.xeric_shrubland = registerOverworldBiome(new BiomeGenXericShrubland());
        BOPBiomes.alps_foothills = registerOverworldBiome(new BiomeGenAlps(BiomeGenAlps.AlpsType.ALPS_FOOTHILLS));
        BOPBiomes.mountain_foothills = registerOverworldBiome(new BiomeGenMountain(BiomeGenMountain.MountainType.MOUNTAIN_FOOTHILLS));
        BOPBiomes.redwood_forest_edge = registerOverworldBiome(new BiomeGenRedwoodForest(BiomeGenRedwoodForest.ForestType.REDWOOD_FOREST_EDGE));
        BOPBiomes.pasture = registerOverworldBiome(new BiomeGenPasture());
        BOPBiomes.glacier = registerOverworldBiome(new BiomeGenGlacier());
        BOPBiomes.oasis = registerOverworldBiome(new BiomeGenOasis());
        BOPBiomes.snowy_tundra = registerOverworldBiome(new BiomeGenTundra(BiomeGenTundra.TundraType.SNOWY_TUNDRA));
        BOPBiomes.coral_reef = registerOverworldBiome(new BiomeGenCoralReef());
        BOPBiomes.kelp_forest = registerOverworldBiome(new BiomeGenKelpForest());
        setSubBiome(BOPBiomes.prairie, BOPBiomes.pasture);
        setSubBiome(BOPBiomes.tundra, BOPBiomes.snowy_tundra);
        setSubBiome((Optional<Biome>)Optional.of((Object)Biomes.field_76774_n), BOPBiomes.glacier);
        setSubBiome((Optional<Biome>)Optional.of((Object)Biomes.field_76769_d), BOPBiomes.oasis);
        setSubBiome((Optional<Biome>)Optional.of((Object)Biomes.field_76771_b), BOPBiomes.coral_reef);
        setSubBiome((Optional<Biome>)Optional.of((Object)Biomes.field_76771_b), BOPBiomes.kelp_forest);
        BOPBiomes.origin_island = registerOverworldBiome(new BiomeGenOriginIsland());
        BOPBiomes.tropical_island = registerOverworldBiome(new BiomeGenTropicalIsland());
        BOPBiomes.volcanic_island = registerOverworldBiome(new BiomeGenVolcanicIsland());
        BOPBiomes.flower_island = registerOverworldBiome(new BiomeGenFlowerIsland());
        addIslandBiome(BOPBiomes.origin_island, 1);
        addIslandBiome(BOPBiomes.tropical_island, 3);
        addIslandBiome(BOPBiomes.volcanic_island, 5);
        addIslandBiome(BOPBiomes.flower_island, 7);
        BOPBiomes.corrupted_sands = registerNetherBiome(new BiomeCorruptedSands());
        BOPBiomes.fungi_forest = registerNetherBiome(new BiomeFungiForest());
        BOPBiomes.phantasmagoric_inferno = registerNetherBiome(new BiomePhantasmagoricInferno());
        BOPBiomes.undergarden = registerNetherBiome(new BiomeUndergarden());
        BOPBiomes.visceral_heap = registerNetherBiome(new BiomeVisceralHeap());
    }
    
    public static void initExtendedBiomes() {
        ModBiomes.biomeWrapperMap = new HashMap<Integer, IExtendedBiome>();
        BOPBiomes.end_extension = registerWrappedBiome(new BiomeExtEnd());
        BOPBiomes.mushroom_island_extension = registerWrappedBiome(new BiomeExtMushroomIsland());
        BOPBiomes.birch_forest_extension = registerWrappedBiome(new BiomeExtBirchForest());
        BOPBiomes.birch_forest_hills_extension = registerWrappedBiome(new BiomeExtBirchForestHills());
        BOPBiomes.cold_taiga_extension = registerWrappedBiome(new BiomeExtColdTaiga());
        BOPBiomes.cold_taiga_hills_extension = registerWrappedBiome(new BiomeExtColdTaigaHills());
        BOPBiomes.desert_extension = registerWrappedBiome(new BiomeExtDesert());
        BOPBiomes.desert_hills_extension = registerWrappedBiome(new BiomeExtDesertHills());
        BOPBiomes.extreme_hills_extension = registerWrappedBiome(new BiomeExtExtremeHills());
        BOPBiomes.extreme_hills_plus_extension = registerWrappedBiome(new BiomeExtExtremeHillsPlus());
        BOPBiomes.flower_forest_extension = registerWrappedBiome(new BiomeExtFlowerForest());
        BOPBiomes.forest_extension = registerWrappedBiome(new BiomeExtForest());
        BOPBiomes.forest_hills_extension = registerWrappedBiome(new BiomeExtForestHills());
        BOPBiomes.ice_plains_extension = registerWrappedBiome(new BiomeExtIcePlains());
        BOPBiomes.ice_mountains_extension = registerWrappedBiome(new BiomeExtIceMountains());
        BOPBiomes.jungle_extension = registerWrappedBiome(new BiomeExtJungle());
        BOPBiomes.jungle_hills_extension = registerWrappedBiome(new BiomeExtJungleHills());
        BOPBiomes.mega_taiga_extension = registerWrappedBiome(new BiomeExtMegaTaiga());
        BOPBiomes.mega_taiga_hills_extension = registerWrappedBiome(new BiomeExtMegaTaigaHills());
        BOPBiomes.mesa_extension = registerWrappedBiome(new BiomeExtMesa());
        BOPBiomes.mesa_plateau_extension = registerWrappedBiome(new BiomeExtMesaPlateau());
        BOPBiomes.ocean_extension = registerWrappedBiome(new BiomeExtOcean());
        BOPBiomes.plains_extension = registerWrappedBiome(new BiomeExtPlains());
        BOPBiomes.roofed_forest_extension = registerWrappedBiome(new BiomeExtRoofedForest());
        BOPBiomes.savanna_extension = registerWrappedBiome(new BiomeExtSavanna());
        BOPBiomes.savanna_plateau_extension = registerWrappedBiome(new BiomeExtSavannaPlateau());
        BOPBiomes.swampland_extension = registerWrappedBiome(new BiomeExtSwampland());
        BOPBiomes.taiga_extension = registerWrappedBiome(new BiomeExtTaiga());
        BOPBiomes.taiga_hills_extension = registerWrappedBiome(new BiomeExtTaigaHills());
        BOPBiomes.hell_extension = registerWrappedBiome(new BiomeExtHell());
        BOPBiomes.beach_extension = registerWrappedBiome(new BiomeExtBeach());
    }
    
    private static void registerBiomeDictionaryTags() {
        registerBiomeToDictionary(BOPBiomes.alps, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.bamboo_forest, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.bayou, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.bog, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET);
        registerBiomeToDictionary(BOPBiomes.boreal_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.brushland, BiomeDictionary.Type.SAVANNA, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.chaparral, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.cherry_blossom_grove, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.cold_desert, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.DRY, BiomeDictionary.Type.COLD);
        registerBiomeToDictionary(BOPBiomes.coniferous_forest, BiomeDictionary.Type.CONIFEROUS, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.crag, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.dead_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.dead_swamp, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.SPOOKY, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.eucalyptus_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.fen, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.flower_field, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH);
        registerBiomeToDictionary(BOPBiomes.grassland, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.WET);
        registerBiomeToDictionary(BOPBiomes.grove, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.highland, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.WET);
        registerBiomeToDictionary(BOPBiomes.land_of_lakes, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.lavender_fields, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.LUSH);
        registerBiomeToDictionary(BOPBiomes.lush_desert, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.HOT, BiomeDictionary.Type.SAVANNA, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.lush_swamp, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.mangrove, BiomeDictionary.Type.WATER, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.maple_woods, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.marsh, BiomeDictionary.Type.WET, BiomeDictionary.Type.LUSH);
        registerBiomeToDictionary(BOPBiomes.meadow, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.moor, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.WET);
        registerBiomeToDictionary(BOPBiomes.mountain, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.mystic_grove, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.RARE);
        registerBiomeToDictionary(BOPBiomes.ominous_woods, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.SPOOKY, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.RARE);
        registerBiomeToDictionary(BOPBiomes.orchard, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.LUSH);
        registerBiomeToDictionary(BOPBiomes.outback, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.SAVANNA, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.overgrown_cliffs, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.prairie, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.quagmire, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.WET);
        registerBiomeToDictionary(BOPBiomes.rainforest, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.redwood_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.sacred_springs, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.RARE);
        registerBiomeToDictionary(BOPBiomes.seasonal_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.shield, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.shrubland, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.snowy_coniferous_forest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.snowy_forest, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.steppe, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.temperate_rainforest, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.tropical_rainforest, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.tundra, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.wasteland, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.wetland, BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.woodland, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DRY, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.xeric_shrubland, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.SAVANNA, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.alps_foothills, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.SPARSE, BiomeDictionary.Type.COLD, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.mountain_foothills, BiomeDictionary.Type.HILLS, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.redwood_forest_edge, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.pasture, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.glacier, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.COLD);
        registerBiomeToDictionary(BOPBiomes.oasis, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.snowy_tundra, BiomeDictionary.Type.SNOWY, BiomeDictionary.Type.COLD, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WET, BiomeDictionary.Type.SPARSE);
        registerBiomeToDictionary(BOPBiomes.coral_reef, BiomeDictionary.Type.WATER, BiomeDictionary.Type.OCEAN);
        registerBiomeToDictionary(BOPBiomes.kelp_forest, BiomeDictionary.Type.WATER, BiomeDictionary.Type.OCEAN);
        registerBiomeToDictionary(BOPBiomes.tropical_island, BiomeDictionary.Type.WATER, BiomeDictionary.Type.JUNGLE, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.WET, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.volcanic_island, BiomeDictionary.Type.WATER, BiomeDictionary.Type.DEAD, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY);
        registerBiomeToDictionary(BOPBiomes.flower_island, BiomeDictionary.Type.WATER, BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.MAGICAL);
        registerBiomeToDictionary(BOPBiomes.origin_island, BiomeDictionary.Type.WATER, BiomeDictionary.Type.FOREST, BiomeDictionary.Type.RARE);
        registerBiomeToDictionary(BOPBiomes.gravel_beach, BiomeDictionary.Type.BEACH);
        registerBiomeToDictionary(BOPBiomes.white_beach, BiomeDictionary.Type.BEACH);
        registerBiomeToDictionary(BOPBiomes.origin_beach, BiomeDictionary.Type.BEACH, BiomeDictionary.Type.RARE);
        registerBiomeToDictionary(BOPBiomes.corrupted_sands, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY, BiomeDictionary.Type.SANDY, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.fungi_forest, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.MUSHROOM, BiomeDictionary.Type.DENSE);
        registerBiomeToDictionary(BOPBiomes.phantasmagoric_inferno, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WASTELAND, BiomeDictionary.Type.DRY, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.SPOOKY);
        registerBiomeToDictionary(BOPBiomes.undergarden, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.LUSH);
        registerBiomeToDictionary(BOPBiomes.visceral_heap, BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET);
    }
    
    public static void registerNetherOverride() {
        DimensionManager.unregisterDimension(-1);
        final DimensionType netherBOP = DimensionType.register("Nether", "_nether", -1, (Class)WorldProviderBOPHell.class, false);
        DimensionManager.registerDimension(-1, netherBOP);
    }
    
    @Override
    public IExtendedBiome registerBiome(final IExtendedBiome extendedBiome, final String idName) {
        if (extendedBiome == null) {
            throw new IllegalArgumentException("Extended biome to register cannot be null!");
        }
        ModBiomes.presentBiomes.add(extendedBiome.getBaseBiome());
        if (extendedBiome instanceof Biome) {
            for (final Map.Entry<BOPClimates, Integer> entry : extendedBiome.getWeightMap().entrySet()) {
                if (entry != null) {
                    final BOPClimates climate = entry.getKey();
                    final int weight = entry.getValue();
                    climate.addBiome(weight, extendedBiome.getBaseBiome());
                }
            }
        }
        else {
            ModBiomes.biomeWrapperMap.put(Biome.func_185362_a(extendedBiome.getBaseBiome()), extendedBiome);
        }
        return extendedBiome;
    }
    
    @Override
    public IExtendedBiome getExtendedBiome(final Biome biome) {
        if (biome instanceof IExtendedBiome) {
            return (IExtendedBiome)biome;
        }
        final IExtendedBiome wrapper = ModBiomes.biomeWrapperMap.get(Biome.func_185362_a(biome));
        if (wrapper != null) {
            return wrapper;
        }
        return null;
    }
    
    @Override
    public ImmutableSet<Biome> getPresentBiomes() {
        return (ImmutableSet<Biome>)ImmutableSet.copyOf((Collection)ModBiomes.presentBiomes);
    }
    
    public static IConfigObj readConfigFile(final String idName) {
        final File configFile = new File(new File(BiomesOPlenty.configDirectory, "biomes"), idName + ".json");
        final IConfigObj conf = new BOPConfig.ConfigFileObj(configFile, false, true);
        return conf;
    }
    
    public static void writeDefaultConfigFile(final File basePath, final String idName, final IConfigObj conf) {
        final File defaultFile = new File(basePath, idName + ".json");
        final String json = BOPConfig.serializer.toJson(conf.serializeDefaults());
        try {
            FileUtils.write(defaultFile, (CharSequence)json);
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.error("Could not write default biome config file " + defaultFile.getName());
        }
    }
    
    private static void setSubBiome(final Optional<Biome> parent, final Optional<Biome>... subBiomes) {
        if (parent.isPresent()) {
            for (final Optional<Biome> subBiome : subBiomes) {
                if (subBiome.isPresent()) {
                    setSubBiome((Biome)parent.get(), (Biome)subBiome.get());
                }
            }
        }
    }
    
    private static void setSubBiome(final Biome parent, final Biome... subBiomes) {
        final Map<Integer, List<Integer>> map = ModBiomes.subBiomesMap;
        final int parentId = Biome.func_185362_a(parent);
        if (!map.containsKey(parentId)) {
            map.put(parentId, new ArrayList<Integer>());
        }
        for (final Biome subBiome : subBiomes) {
            map.get(parentId).add(Biome.func_185362_a(subBiome));
        }
    }
    
    private static void addIslandBiome(final Optional<Biome> biome, final int weight) {
        if (biome.isPresent()) {
            ModBiomes.totalIslandBiomesWeight += weight;
            ModBiomes.islandBiomesMap.put(Biome.func_185362_a((Biome)biome.get()), weight);
        }
    }
    
    private static IExtendedBiome registerWrappedBiome(final IExtendedBiome extendedBiome) {
        if (extendedBiome.getBaseBiome() instanceof IExtendedBiome) {
            throw new IllegalArgumentException("Biome already implements IExtendedBiome, it should be registered appropriately");
        }
        final String idName = extendedBiome.getResourceLocation().func_110623_a();
        extendedBiome.configure(readConfigFile(idName));
        return BOPBiomes.REG_INSTANCE.registerBiome(extendedBiome, idName);
    }
    
    private static Optional<Biome> registerOverworldBiome(final BOPOverworldBiome biome) {
        final String idName = biome.getResourceLocation().func_110623_a();
        Integer id = ModBiomes.biomeIdMapConf.getInt(idName, null);
        if (id == null) {
            id = new Integer(getNextFreeBiomeId());
        }
        ModBiomes.biomeIdMap.put(idName, id);
        if (id > -1) {
            biome.configure(biome.conf);
            ++BOPCommand.biomeCount;
            BOPBiomes.REG_INSTANCE.registerBiome(biome, idName);
            biome.setRegistryName(biome.getResourceLocation());
            ForgeRegistries.BIOMES.register((IForgeRegistryEntry)biome);
            if (biome.canSpawnInBiome) {
                BiomeManager.addSpawnBiome((Biome)biome);
            }
            if (biome.canGenerateVillages) {
                BiomeManager.addVillageBiome((Biome)biome, true);
            }
            return (Optional<Biome>)Optional.of((Object)biome);
        }
        return (Optional<Biome>)Optional.absent();
    }
    
    private static Optional<Biome> registerNetherBiome(final BOPHellBiome biome) {
        final String idName = biome.getResourceLocation().func_110623_a();
        Integer id = ModBiomes.biomeIdMapConf.getInt(idName, null);
        if (id == null) {
            id = new Integer(getNextFreeBiomeId());
        }
        ModBiomes.biomeIdMap.put(idName, id);
        if (id > -1) {
            biome.configure(biome.conf);
            ++BOPCommand.biomeCount;
            BOPBiomes.REG_INSTANCE.registerBiome(biome, idName);
            biome.setRegistryName(biome.getResourceLocation());
            ForgeRegistries.BIOMES.register((IForgeRegistryEntry)biome);
            return (Optional<Biome>)Optional.of((Object)biome);
        }
        return (Optional<Biome>)Optional.absent();
    }
    
    private static void registerBiomeToDictionary(final Optional<Biome> biome, final BiomeDictionary.Type... types) {
        if (biome.isPresent()) {
            BiomeDictionary.addTypes((Biome)biome.get(), types);
        }
    }
    
    public static int getNextFreeBiomeId() {
        for (int i = ModBiomes.nextBiomeId; i < 256; ++i) {
            if (Biome.func_150568_d(i) != null) {
                if (i == 255) {
                    throw new IllegalArgumentException("There are no more biome ids avaliable!");
                }
            }
            else if (!ModBiomes.idsReservedInConfig.contains(i)) {
                ModBiomes.nextBiomeId = i + 1;
                return i;
            }
        }
        return -1;
    }
    
    static {
        BIOMES_DIR = new File(BiomesOPlenty.configDirectory, "biomes");
        DEFAULTS_DIR = new File(ModBiomes.BIOMES_DIR, "defaults");
        BOP_DEFAULTS_DIR = new File(ModBiomes.DEFAULTS_DIR, "biomesoplenty");
        VANILLA_DEFAULTS_DIR = new File(ModBiomes.DEFAULTS_DIR, "vanilla");
        ModBiomes.nextBiomeId = 40;
        ModBiomes.islandBiomesMap = new HashMap<Integer, Integer>();
    }
}
