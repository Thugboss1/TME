// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.harvest;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Sets;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.BlockStem;
import com.google.common.collect.Multimap;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import net.minecraft.block.Block;
import java.util.Map;
import java.util.List;

public class HarvestRegistry
{
    private static final List<IHarvestHandler> HARVEST_HANDLERS;
    private static final Map<Block, Integer> STANDARD_CROPS;
    private static final Set<IBlockState> TALL_CROPS;
    private static final Multimap<IBlockState, IBlockState> STEM_CROPS;
    private static final Map<IBlockState, Integer> AMPLIFIERS;
    
    public static void registerHandler(final IHarvestHandler handler) {
        if (!HarvestRegistry.HARVEST_HANDLERS.contains(handler)) {
            HarvestRegistry.HARVEST_HANDLERS.add(handler);
        }
    }
    
    public static void registerStandardCrop(final Block crop, final int matureMeta) {
        if (!HarvestRegistry.STANDARD_CROPS.containsKey(crop)) {
            HarvestRegistry.STANDARD_CROPS.put(crop, matureMeta);
        }
    }
    
    public static void registerTallCrop(final IBlockState crop) {
        if (!HarvestRegistry.TALL_CROPS.contains(crop)) {
            HarvestRegistry.TALL_CROPS.add(crop);
        }
    }
    
    public static void registerStemCrop(final IBlockState crop, final IBlockState stem) {
        if (!HarvestRegistry.STEM_CROPS.containsKey((Object)crop) && stem.func_177230_c() instanceof BlockStem) {
            HarvestRegistry.STEM_CROPS.put((Object)stem, (Object)crop);
        }
    }
    
    public static void registerRangeAmplifier(final IBlockState block, final int range) {
        if (!HarvestRegistry.AMPLIFIERS.containsKey(block)) {
            HarvestRegistry.AMPLIFIERS.put(block, range);
        }
    }
    
    public static List<IHarvestHandler> getHarvestHandlers() {
        return (List<IHarvestHandler>)ImmutableList.copyOf((Collection)HarvestRegistry.HARVEST_HANDLERS);
    }
    
    public static Map<Block, Integer> getStandardCrops() {
        return (Map<Block, Integer>)ImmutableMap.copyOf((Map)HarvestRegistry.STANDARD_CROPS);
    }
    
    public static Set<IBlockState> getTallCrops() {
        return (Set<IBlockState>)ImmutableSet.copyOf((Collection)HarvestRegistry.TALL_CROPS);
    }
    
    public static Multimap<IBlockState, IBlockState> getStemCrops() {
        return (Multimap<IBlockState, IBlockState>)ImmutableMultimap.copyOf((Multimap)HarvestRegistry.STEM_CROPS);
    }
    
    public static Map<IBlockState, Integer> getAmplifiers() {
        return (Map<IBlockState, Integer>)ImmutableMap.copyOf((Map)HarvestRegistry.AMPLIFIERS);
    }
    
    static {
        HARVEST_HANDLERS = Lists.newArrayList();
        STANDARD_CROPS = Maps.newHashMap();
        TALL_CROPS = Sets.newHashSet();
        STEM_CROPS = (Multimap)ArrayListMultimap.create();
        AMPLIFIERS = Maps.newHashMap();
    }
}
