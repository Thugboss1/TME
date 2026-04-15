// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import thecodex6824.thaumicaugmentation.common.util.FractureLocatorSearchManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.world.capability.CapabilityFractureLocations;
import thecodex6824.thaumicaugmentation.api.world.capability.IFractureLocations;
import thecodex6824.thaumicaugmentation.common.world.feature.FractureUtils;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thecodex6824.thaumicaugmentation.common.world.structure.EldritchSpireComponentPlacer;
import net.minecraft.world.WorldServer;
import thecodex6824.thaumicaugmentation.common.world.WorldDataCache;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.api.world.IPurgeBiomeSpawns;
import thecodex6824.thaumicaugmentation.api.world.TABiomes;
import thecodex6824.thaumicaugmentation.api.world.BiomeMonitorColors;
import net.minecraft.init.Blocks;
import net.minecraft.init.Biomes;
import thecodex6824.thaumicaugmentation.api.world.BiomeTerrainBlocks;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import thecodex6824.thaumicaugmentation.common.world.TAWorldGenerator;
import thaumcraft.common.world.biomes.BiomeHandler;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import thecodex6824.thaumicaugmentation.common.world.WorldProviderEmptiness;
import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.world.DimensionType;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class WorldHandler
{
    private WorldHandler() {
    }
    
    private static int findFreeDimensionID() {
        for (int i = 2; i < Integer.MAX_VALUE; ++i) {
            if (!DimensionManager.isDimensionRegistered(i)) {
                return i;
            }
        }
        throw new IllegalStateException("Could not find a free dimension ID (there are over 2 billion used?!?!)");
    }
    
    private static int currentIDOrSubstitute(final int id) {
        boolean conflict = false;
        for (final DimensionType type : DimensionType.values()) {
            if (type.func_186068_a() == id) {
                conflict = true;
                break;
            }
        }
        if (!conflict) {
            return id;
        }
        return findFreeDimensionID();
    }
    
    public static void preInit() {
        if (!TAConfig.disableEmptiness.getValue()) {
            final int emptinessID = currentIDOrSubstitute(TAConfig.emptinessDimID.getValue());
            if (emptinessID != TAConfig.emptinessDimID.getValue()) {
                ThaumicAugmentation.getLogger().warn("The dimension ID {} was already taken. Assigning {} instead and updating the config...", (Object)TAConfig.emptinessDimID.getValue(), (Object)emptinessID);
                TAConfigHolder.world.emptinessDimID = emptinessID;
                TAConfigHolder.gameplay.augment.dimensionalModifierEmptinessDims = new Integer[] { emptinessID };
                TAConfigHolder.syncLocally();
                TAConfigHolder.syncConfig();
            }
            DimensionManager.registerDimension(emptinessID, TADimensions.EMPTINESS = DimensionType.register("emptiness", "_emptiness", emptinessID, (Class)WorldProviderEmptiness.class, false));
            BiomeHandler.addDimBlacklist(emptinessID, 0);
        }
    }
    
    public static void init() {
        GameRegistry.registerWorldGenerator((IWorldGenerator)new TAWorldGenerator(), 20);
    }
    
    public static void postInit() {
        BiomeTerrainBlocks.init();
        BiomeTerrainBlocks.registerBiomeOverride(Biomes.field_76778_j, Blocks.field_150424_aL.func_176223_P(), Blocks.field_150424_aL.func_176223_P());
        BiomeTerrainBlocks.registerBiomeOverride(Biomes.field_76779_k, Blocks.field_150377_bs.func_176223_P(), Blocks.field_150377_bs.func_176223_P());
        BiomeMonitorColors.init();
        BiomeMonitorColors.registerMonitorColorOverride(Biomes.field_76778_j, 8917248, 10506797, 16729344);
        BiomeMonitorColors.registerMonitorColorOverride(Biomes.field_76779_k, 16775388, -1, -1);
        BiomeMonitorColors.registerMonitorColorOverride(TABiomes.EMPTINESS, 5963867, 3866683, -1);
        BiomeMonitorColors.registerMonitorColorOverride(TABiomes.EMPTINESS_HIGHLANDS, 3866683, -1, -1);
        BiomeMonitorColors.registerMonitorColorOverride(TABiomes.TAINTED_LANDS, 10158235, 16711935, -1);
        for (final Biome biome : TABiomes.getAllBiomes()) {
            if (biome instanceof IPurgeBiomeSpawns) {
                ((IPurgeBiomeSpawns)biome).purgeSpawns();
            }
        }
    }
    
    @SubscribeEvent
    public static void onWorldLoad(final WorldEvent.Load event) {
        if (!event.getWorld().field_72995_K && !TAConfig.disableEmptiness.getValue()) {
            WorldDataCache.addOrUpdateData(event.getWorld());
            if (event.getWorld().field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
                EldritchSpireComponentPlacer.findTemplateVariants(((WorldServer)event.getWorld()).func_184163_y());
            }
        }
    }
    
    @SubscribeEvent
    public static void onChunkLoad(final ChunkEvent.Load event) {
        if (!event.getWorld().field_72995_K && !TAConfig.disableEmptiness.getValue() && FractureUtils.isDimAllowedForLinking(event.getWorld().field_73011_w.getDimension())) {
            final IFractureLocations loc = (IFractureLocations)event.getChunk().getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
            if (loc != null && loc.hasFracture()) {
                FractureLocatorSearchManager.addFractureLocations(event.getWorld(), loc.getFractureLocations());
            }
        }
    }
    
    @SubscribeEvent
    public static void onChunkUnload(final ChunkEvent.Unload event) {
        if (!event.getWorld().field_72995_K && !TAConfig.disableEmptiness.getValue() && FractureUtils.isDimAllowedForLinking(event.getWorld().field_73011_w.getDimension())) {
            final IFractureLocations loc = (IFractureLocations)event.getChunk().getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
            if (loc != null && loc.hasFracture()) {
                FractureLocatorSearchManager.removeFractureLocations(event.getWorld(), loc.getFractureLocations());
            }
        }
    }
}
