// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.inversion;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.HashMap;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.block.Block;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Map;

public class CorruptionHandler
{
    public static Map<Pair<Block, Integer>, Map<EnumDemonWillType, IBlockState>> corruptBlockMap;
    
    public static void registerBlockCorruption(final EnumDemonWillType type, final Block block, final int meta, final IBlockState corruptedState) {
        final Pair<Block, Integer> pair = (Pair<Block, Integer>)Pair.of((Object)block, (Object)meta);
        if (CorruptionHandler.corruptBlockMap.containsKey(pair)) {
            final Map<EnumDemonWillType, IBlockState> stateMap = CorruptionHandler.corruptBlockMap.get(pair);
            stateMap.put(type, corruptedState);
        }
        else {
            final Map<EnumDemonWillType, IBlockState> stateMap = new HashMap<EnumDemonWillType, IBlockState>();
            stateMap.put(type, corruptedState);
            CorruptionHandler.corruptBlockMap.put(pair, stateMap);
        }
    }
    
    public static boolean isBlockCorruptible(final World world, final EnumDemonWillType type, final BlockPos pos, final IBlockState state, final Block block) {
        final int meta = block.func_176201_c(state);
        final Pair<Block, Integer> pair = (Pair<Block, Integer>)Pair.of((Object)block, (Object)meta);
        if (CorruptionHandler.corruptBlockMap.containsKey(pair)) {
            final Map<EnumDemonWillType, IBlockState> stateMap = CorruptionHandler.corruptBlockMap.get(pair);
            return stateMap.containsKey(type);
        }
        return false;
    }
    
    public static boolean corruptBlock(final World world, final EnumDemonWillType type, final BlockPos pos, final IBlockState state, final Block block) {
        final int meta = block.func_176201_c(state);
        final Pair<Block, Integer> pair = (Pair<Block, Integer>)Pair.of((Object)block, (Object)meta);
        if (CorruptionHandler.corruptBlockMap.containsKey(pair)) {
            final Map<EnumDemonWillType, IBlockState> stateMap = CorruptionHandler.corruptBlockMap.get(pair);
            if (stateMap.containsKey(type)) {
                return world.func_175656_a(pos, (IBlockState)stateMap.get(type));
            }
        }
        return false;
    }
    
    public static boolean corruptSurroundingBlocks(final World world, final EnumDemonWillType type, final BlockPos centerPos, final int radius, final double featheringChance, final double featheringDepth) {
        for (int i = -radius; i <= radius; ++i) {
            for (int j = -radius; j <= radius; ++j) {
                for (int k = -radius; k <= radius; ++k) {
                    if (i * i + j * j + k * k <= (radius + 0.5) * (radius + 0.5)) {
                        if (featheringChance <= 0.0 || i * i + j * j + k * k <= (radius - featheringDepth + 0.5) * (radius - featheringDepth + 0.5) || world.field_73012_v.nextDouble() >= featheringChance) {
                            if (!world.func_175623_d(centerPos)) {
                                final BlockPos offsetPos = centerPos.func_177982_a(i, j, k);
                                final IBlockState offsetState = world.func_180495_p(offsetPos);
                                final Block offsetBlock = offsetState.func_177230_c();
                                corruptBlock(world, type, offsetPos, offsetState, offsetBlock);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    static {
        CorruptionHandler.corruptBlockMap = new HashMap<Pair<Block, Integer>, Map<EnumDemonWillType, IBlockState>>();
    }
}
