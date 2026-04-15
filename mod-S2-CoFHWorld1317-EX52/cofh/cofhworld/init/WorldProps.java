// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.init;

import cofh.cofhworld.util.Utils;
import java.io.IOException;
import java.nio.file.Paths;
import cofh.cofhworld.parser.generator.GenParserConsecutive;
import cofh.cofhworld.parser.generator.GenParserSequential;
import cofh.cofhworld.parser.generator.GenParserStructure;
import cofh.cofhworld.parser.generator.GenParserSpout;
import cofh.cofhworld.parser.generator.GenParserSmallTree;
import cofh.cofhworld.parser.generator.GenParserStalagmite;
import cofh.cofhworld.parser.generator.GenParserDungeon;
import cofh.cofhworld.parser.generator.GenParserBoulder;
import cofh.cofhworld.parser.generator.GenParserSpike;
import cofh.cofhworld.parser.generator.GenParserGeode;
import cofh.cofhworld.parser.generator.GenParserPlate;
import cofh.cofhworld.parser.generator.GenParserLake;
import cofh.cofhworld.parser.generator.GenParserDecoration;
import cofh.cofhworld.parser.generator.GenParserLargeVein;
import cofh.cofhworld.parser.IGeneratorParser;
import cofh.cofhworld.parser.generator.GenParserCluster;
import cofh.cofhworld.parser.distribution.DistParserCustom;
import cofh.cofhworld.parser.distribution.DistParserSequential;
import cofh.cofhworld.parser.distribution.DistParserCave;
import cofh.cofhworld.parser.distribution.DistParserUnderfluid;
import cofh.cofhworld.parser.distribution.DistParserDecoration;
import cofh.cofhworld.parser.distribution.DistParserFractal;
import cofh.cofhworld.parser.distribution.DistParserSurface;
import cofh.cofhworld.parser.distribution.DistParserUniform;
import cofh.cofhworld.parser.IDistributionParser;
import cofh.cofhworld.parser.distribution.DistParserGaussian;
import cofh.cofhworld.CoFHWorld;
import java.nio.file.Path;
import java.io.File;

public class WorldProps
{
    public static File configDir;
    public static Path worldGenPath;
    public static File worldGenDir;
    public static String cannonicalWorldGenDir;
    public static File standardGenFile;
    public static final String FILE_GEN_STANDARD_INTERNAL = "00_minecraft.json";
    public static final String PATH_GEN_STANDARD_INTERNAL = "assets/cofhworld/world/00_minecraft.json";
    public static boolean disableFeatureGeneration;
    public static boolean replaceStandardGeneration;
    public static boolean enableRetroactiveGeneration;
    public static boolean enableFlatBedrock;
    public static boolean enableRetroactiveFlatBedrock;
    public static boolean forceFullRegeneration;
    public static int chanceTreeGrowth;
    public static int numBedrockLayers;
    public static int maxBedrockLayers;
    
    private WorldProps() {
    }
    
    public static void preInit() {
        config();
        initFeatures();
    }
    
    private static void config() {
        String category = "World";
        String comment = "If TRUE, CoFH World will not generate features at all. This option is intended for use when you want another mod to handle ore generation but do not want to blank out the various .json files yourself. Flat Bedrock may still be used.";
        WorldProps.disableFeatureGeneration = CoFHWorld.config.getBoolean("DisableAllGeneration", category, WorldProps.disableFeatureGeneration, comment);
        comment = "If TRUE, standard Minecraft ore generation will be REPLACED. Configure in the 00_minecraft.json file; standard Minecraft defaults have been provided. If you rename the 00_minecraft.json file, this option WILL NOT WORK.";
        WorldProps.replaceStandardGeneration = CoFHWorld.config.getBoolean("ReplaceStandardGeneration", category, WorldProps.replaceStandardGeneration, comment);
        comment = "If TRUE, world generation handled by CoFH World will be retroactively applied to existing chunks.";
        WorldProps.enableRetroactiveGeneration = CoFHWorld.config.getBoolean("RetroactiveGeneration", category, WorldProps.enableRetroactiveGeneration, comment);
        comment = "This adjusts the % chance that a tree will grow as normal when it is meant to. Reducing this value will mean that trees take longer to grow, on average.";
        WorldProps.chanceTreeGrowth = CoFHWorld.config.getInt("TreeGrowthChance", category, WorldProps.chanceTreeGrowth, 1, 100, comment);
        category = "World.Bedrock";
        comment = "If TRUE, the bedrock layer will be flattened.";
        WorldProps.enableFlatBedrock = CoFHWorld.config.getBoolean("EnableFlatBedrock", category, WorldProps.enableFlatBedrock, comment);
        comment = "This adjusts the number of layers of Flat Bedrock, if enabled.";
        WorldProps.numBedrockLayers = CoFHWorld.config.getInt("NumBedrockLayers", category, 2, 1, WorldProps.maxBedrockLayers, comment);
        comment = "If TRUE, Flat Bedrock will retroactively be applied to existing chunks, if retroactive generation is enabled.";
        WorldProps.enableRetroactiveFlatBedrock = CoFHWorld.config.getBoolean("EnableRetroactiveFlatBedrock", category, WorldProps.enableRetroactiveFlatBedrock, comment);
    }
    
    private static void initFeatures() {
        CoFHWorld.log.info("Registering default Feature Templates...");
        FeatureParser.registerTemplate("gaussian", new DistParserGaussian());
        FeatureParser.registerTemplate("uniform", new DistParserUniform());
        FeatureParser.registerTemplate("surface", new DistParserSurface());
        FeatureParser.registerTemplate("fractal", new DistParserFractal());
        FeatureParser.registerTemplate("decoration", new DistParserDecoration());
        FeatureParser.registerTemplate("underwater", new DistParserUnderfluid(true));
        FeatureParser.registerTemplate("underfluid", new DistParserUnderfluid(false));
        FeatureParser.registerTemplate("cave", new DistParserCave());
        FeatureParser.registerTemplate("sequential", new DistParserSequential());
        FeatureParser.registerTemplate("custom", new DistParserCustom());
        CoFHWorld.log.info("Registering default World Generators...");
        FeatureParser.registerGenerator(null, new GenParserCluster(false));
        FeatureParser.registerGenerator("", new GenParserCluster(false));
        FeatureParser.registerGenerator("cluster", new GenParserCluster(false));
        FeatureParser.registerGenerator("sparse-cluster", new GenParserCluster(true));
        FeatureParser.registerGenerator("large-vein", new GenParserLargeVein());
        FeatureParser.registerGenerator("decoration", new GenParserDecoration());
        FeatureParser.registerGenerator("lake", new GenParserLake());
        FeatureParser.registerGenerator("plate", new GenParserPlate());
        FeatureParser.registerGenerator("geode", new GenParserGeode());
        FeatureParser.registerGenerator("spike", new GenParserSpike());
        FeatureParser.registerGenerator("boulder", new GenParserBoulder());
        FeatureParser.registerGenerator("dungeon", new GenParserDungeon());
        FeatureParser.registerGenerator("stalagmite", new GenParserStalagmite(false));
        FeatureParser.registerGenerator("stalactite", new GenParserStalagmite(true));
        FeatureParser.registerGenerator("small-tree", new GenParserSmallTree());
        FeatureParser.registerGenerator("spout", new GenParserSpout());
        FeatureParser.registerGenerator("structure", new GenParserStructure());
        FeatureParser.registerGenerator("sequential", new GenParserSequential());
        FeatureParser.registerGenerator("consecutive", new GenParserConsecutive());
        CoFHWorld.log.info("Verifying or creating base world generation directory...");
        WorldProps.worldGenDir = new File(WorldProps.configDir, "/cofh/world/");
        WorldProps.worldGenPath = Paths.get(WorldProps.configDir.getPath(), new String[0]);
        try {
            WorldProps.cannonicalWorldGenDir = WorldProps.worldGenDir.getCanonicalPath();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        if (!WorldProps.worldGenDir.exists()) {
            try {
                if (!WorldProps.worldGenDir.mkdir()) {
                    throw new Error("Could not create directory (unspecified error).");
                }
                CoFHWorld.log.info("Created world generation directory.");
            }
            catch (final Throwable t) {
                CoFHWorld.log.fatal("Could not create world generation directory:", t);
                return;
            }
        }
        WorldProps.standardGenFile = new File(WorldProps.worldGenDir, "00_minecraft.json");
        try {
            if (WorldProps.standardGenFile.createNewFile()) {
                Utils.copyFileUsingStream("assets/cofhworld/world/00_minecraft.json", WorldProps.standardGenFile);
                CoFHWorld.log.info("Created standard generation json.");
            }
            else if (!WorldProps.standardGenFile.exists()) {
                throw new Error("Unable to create standard generation json (unspecified error).");
            }
        }
        catch (final Throwable t) {
            WorldProps.replaceStandardGeneration = false;
            CoFHWorld.log.error("Could not create standard generation json.", t);
        }
        CoFHWorld.log.info("Complete.");
    }
    
    static {
        WorldProps.disableFeatureGeneration = false;
        WorldProps.replaceStandardGeneration = false;
        WorldProps.enableRetroactiveGeneration = false;
        WorldProps.enableFlatBedrock = false;
        WorldProps.enableRetroactiveFlatBedrock = false;
        WorldProps.forceFullRegeneration = false;
        WorldProps.chanceTreeGrowth = 100;
        WorldProps.numBedrockLayers = 1;
        WorldProps.maxBedrockLayers = 8;
    }
}
