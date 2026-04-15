// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import java.util.HashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import forestry.core.utils.Log;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.HashSet;
import java.util.Iterator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.AlleleManager;
import forestry.core.config.LocalizedConfiguration;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Set;
import java.util.Map;

public class TreeConfig
{
    public static final String CONFIG_CATEGORY_TREE = "trees";
    public static final String CONFIG_COMMENT = "This config can be used to customise the world generation for all trees that where added by forestry or\nby an addon mod like extra trees.\n\n# The spawn rarity of the tree species in the world. [range: 0.0 ~ 1.0]\nS:rarity=1.0\n\n# Dimension ids can be added to these lists to blacklist or whitelist them. \ndimensions {\n\tI:blacklist <\n\t\t1\n\t >\n\tI:whitelist <\n\t\t-1\n\t >\n}\n\n# Biome types or registry names can be added to these lists to blacklist them. \nbiomes {\n\tblacklist {\n\t\tS:names <\n\t\t\tminecraft:plains\n\t\t >\n\t\tS:types <\n\t\t\tforest\n\t\t >\n\t}\n}";
    private static final Map<String, TreeConfig> configs;
    private static final TreeConfig GLOBAL;
    private final String treeName;
    private final float defaultRarity;
    private final Set<Integer> blacklistedDimensions;
    private final Set<Integer> whitelistedDimensions;
    private final Set<BiomeDictionary.Type> blacklistedBiomeTypes;
    private final Set<Biome> blacklistedBiomes;
    private float spawnRarity;
    
    public static void parse(final LocalizedConfiguration config) {
        config.setCategoryComment("trees", "This config can be used to customise the world generation for all trees that where added by forestry or\nby an addon mod like extra trees.\n\n# The spawn rarity of the tree species in the world. [range: 0.0 ~ 1.0]\nS:rarity=1.0\n\n# Dimension ids can be added to these lists to blacklist or whitelist them. \ndimensions {\n\tI:blacklist <\n\t\t1\n\t >\n\tI:whitelist <\n\t\t-1\n\t >\n}\n\n# Biome types or registry names can be added to these lists to blacklist them. \nbiomes {\n\tblacklist {\n\t\tS:names <\n\t\t\tminecraft:plains\n\t\t >\n\t\tS:types <\n\t\t\tforest\n\t\t >\n\t}\n}");
        config.setCategoryComment("trees.global", "All options defined in the global category are used for all trees.");
        TreeConfig.GLOBAL.parseConfig(config);
        for (final IAllele treeAllele : AlleleManager.alleleRegistry.getRegisteredAlleles(EnumTreeChromosome.SPECIES)) {
            if (!(treeAllele instanceof IAlleleTreeSpecies)) {
                continue;
            }
            final IAlleleTreeSpecies treeSpecies = (IAlleleTreeSpecies)treeAllele;
            TreeConfig.configs.put(treeSpecies.getUID(), new TreeConfig(treeSpecies.getUID(), treeSpecies.getRarity()).parseConfig(config));
        }
    }
    
    private TreeConfig(final String treeName, final float defaultRarity) {
        this.blacklistedDimensions = new HashSet<Integer>();
        this.whitelistedDimensions = new HashSet<Integer>();
        this.blacklistedBiomeTypes = new HashSet<BiomeDictionary.Type>();
        this.blacklistedBiomes = new HashSet<Biome>();
        this.treeName = treeName;
        this.defaultRarity = defaultRarity;
        this.spawnRarity = defaultRarity;
    }
    
    private TreeConfig parseConfig(final LocalizedConfiguration config) {
        for (final int dimId : config.get("trees." + this.treeName + ".dimensions", "blacklist", new int[0]).getIntList()) {
            this.blacklistedDimensions.add(dimId);
        }
        for (final int dimId : config.get("trees." + this.treeName + ".dimensions", "whitelist", new int[0]).getIntList()) {
            this.whitelistedDimensions.add(dimId);
        }
        for (final String typeName : config.get("trees." + this.treeName + ".biomes.blacklist", "types", new String[0]).getStringList()) {
            this.blacklistedBiomeTypes.add(BiomeDictionary.Type.getType(typeName, new BiomeDictionary.Type[0]));
        }
        for (final String biomeName : config.get("trees." + this.treeName + ".biomes.blacklist", "names", new String[0]).getStringList()) {
            final Biome biome = (Biome)ForgeRegistries.BIOMES.getValue(new ResourceLocation(biomeName));
            if (biome != null) {
                this.blacklistedBiomes.add(biome);
            }
            else {
                Log.error("Failed to identify biome for the config property for the tree with the uid '" + this.treeName + "'. No biome is registered under the registry name '" + biomeName + "'.", new Object[0]);
            }
        }
        this.spawnRarity = (float)config.get("trees." + this.treeName, "rarity", (double)this.defaultRarity).setMinValue(0.0).setMaxValue(1.0).getDouble();
        return this;
    }
    
    public static void blacklistTreeDim(@Nullable final String treeUID, final int dimID) {
        TreeConfig treeConfig = TreeConfig.configs.get(treeUID);
        if (treeUID == null) {
            treeConfig = TreeConfig.GLOBAL;
        }
        treeConfig.blacklistedDimensions.add(dimID);
    }
    
    public static void whitelistTreeDim(@Nullable final String treeUID, final int dimID) {
        TreeConfig treeConfig = TreeConfig.configs.get(treeUID);
        if (treeUID == null) {
            treeConfig = TreeConfig.GLOBAL;
        }
        treeConfig.whitelistedDimensions.add(dimID);
    }
    
    public static boolean isValidDimension(@Nullable final String treeUID, final int dimID) {
        final TreeConfig treeConfig = TreeConfig.configs.get(treeUID);
        return TreeConfig.GLOBAL.isValidDimension(dimID) && (treeConfig == null || treeConfig.isValidDimension(dimID));
    }
    
    private boolean isValidDimension(final int dimID) {
        return (this.blacklistedDimensions.isEmpty() || !this.blacklistedDimensions.contains(dimID)) && (this.whitelistedDimensions.isEmpty() || this.whitelistedDimensions.contains(dimID));
    }
    
    public static boolean isValidBiome(@Nullable final String treeUID, final Biome biome) {
        final TreeConfig treeConfig = TreeConfig.configs.get(treeUID);
        return TreeConfig.GLOBAL.isValidBiome(biome) && (treeConfig == null || treeConfig.isValidBiome(biome));
    }
    
    private boolean isValidBiome(final Biome biome) {
        return !this.blacklistedBiomes.contains(biome) && BiomeDictionary.getTypes(biome).stream().noneMatch(this.blacklistedBiomeTypes::contains);
    }
    
    public static float getSpawnRarity(@Nullable final String treeUID) {
        TreeConfig treeConfig = TreeConfig.configs.get(treeUID);
        if (treeUID == null) {
            treeConfig = TreeConfig.GLOBAL;
        }
        return treeConfig.spawnRarity;
    }
    
    static {
        configs = new HashMap<String, TreeConfig>();
        GLOBAL = new TreeConfig("global", 1.0f);
    }
}
