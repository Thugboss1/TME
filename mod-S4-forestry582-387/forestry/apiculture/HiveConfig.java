// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import java.util.EnumMap;
import java.util.function.Predicate;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.HashSet;
import forestry.core.config.LocalizedConfiguration;
import javax.annotation.Nullable;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Set;
import forestry.api.apiculture.hives.IHiveRegistry;
import java.util.Map;

public class HiveConfig
{
    private static final Map<IHiveRegistry.HiveType, HiveConfig> configs;
    private static final String CATEGORY = "world.generate.beehives.blacklist";
    private final Set<BiomeDictionary.Type> blacklistedTypes;
    private final Set<Biome> blacklistedBiomes;
    private static final Set<Integer> blacklistedDims;
    private static final Set<Integer> whitelistedDims;
    @Nullable
    private static HiveConfig GLOBAL;
    
    public static void parse(final LocalizedConfiguration config) {
        config.addCategoryCommentLocalized("world.generate.beehives.blacklist");
        for (final int dimId : config.get("world.generate.beehives", "dimBlacklist", new int[0]).getIntList()) {
            HiveConfig.blacklistedDims.add(dimId);
        }
        for (final int dimId : config.get("world.generate.beehives", "dimWhitelist", new int[0]).getIntList()) {
            HiveConfig.whitelistedDims.add(dimId);
        }
        for (final IHiveRegistry.HiveType type : IHiveRegistry.HiveType.values()) {
            final String[] entries = config.get("world.generate.beehives.blacklist", type.func_176610_l(), new String[0]).getStringList();
            HiveConfig.configs.put(type, new HiveConfig(entries));
        }
        final String[] globalEntries = config.get("world.generate.beehives.blacklist", "global", new String[0]).getStringList();
        HiveConfig.GLOBAL = new HiveConfig(globalEntries);
    }
    
    public HiveConfig(final String[] entries) {
        this.blacklistedTypes = new HashSet<BiomeDictionary.Type>();
        this.blacklistedBiomes = new HashSet<Biome>();
        for (final String entry : entries) {
            final BiomeDictionary.Type type = BiomeDictionary.Type.getType(entry, new BiomeDictionary.Type[0]);
            final Biome biome = (Biome)ForgeRegistries.BIOMES.getValue(new ResourceLocation(entry));
            if (type != null) {
                this.blacklistedTypes.add(type);
            }
            else if (biome != null) {
                this.blacklistedBiomes.add(biome);
            }
        }
    }
    
    public static boolean isBlacklisted(final IHiveRegistry.HiveType type, final Biome biome) {
        if (HiveConfig.GLOBAL != null && HiveConfig.GLOBAL.isBlacklisted(biome)) {
            return true;
        }
        final HiveConfig config = HiveConfig.configs.get(type);
        return config != null && config.isBlacklisted(biome);
    }
    
    private boolean isBlacklisted(final Biome biome) {
        return (HiveConfig.GLOBAL != null && this != HiveConfig.GLOBAL && HiveConfig.GLOBAL.isBlacklisted(biome)) || this.blacklistedBiomes.contains(biome) || BiomeDictionary.getTypes(biome).stream().anyMatch(this.blacklistedTypes::contains);
    }
    
    public static boolean isDimAllowed(final int dimId) {
        return (HiveConfig.blacklistedDims.isEmpty() || !HiveConfig.blacklistedDims.contains(dimId)) && (HiveConfig.whitelistedDims.isEmpty() || HiveConfig.whitelistedDims.contains(dimId));
    }
    
    public static void addBlacklistedDim(final int dimId) {
        HiveConfig.blacklistedDims.add(dimId);
    }
    
    public static void addWhitelistedDim(final int dimId) {
        HiveConfig.whitelistedDims.add(dimId);
    }
    
    static {
        configs = new EnumMap<IHiveRegistry.HiveType, HiveConfig>(IHiveRegistry.HiveType.class);
        blacklistedDims = new HashSet<Integer>();
        whitelistedDims = new HashSet<Integer>();
    }
}
