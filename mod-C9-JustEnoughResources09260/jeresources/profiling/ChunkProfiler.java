// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import java.util.Arrays;
import net.minecraft.world.IBlockAccess;
import jeresources.util.MapKeys;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import java.util.function.Consumer;
import javax.annotation.Nonnull;
import net.minecraft.world.chunk.Chunk;
import java.util.List;
import net.minecraft.world.World;

public class ChunkProfiler implements Runnable
{
    private final World world;
    private final ProfilingTimer timer;
    private final ProfilingBlacklist blacklist;
    private final List<Chunk> chunks;
    @Nonnull
    private final ProfiledDimensionData dimensionData;
    public static final int CHUNK_SIZE = 16;
    public static final int CHUNK_HEIGHT = 256;
    
    public ChunkProfiler(final World world, final List<Chunk> chunks, @Nonnull final ProfiledDimensionData dimensionData, final ProfilingTimer timer, final ProfilingBlacklist blacklist) {
        this.world = world;
        this.chunks = chunks;
        this.dimensionData = dimensionData;
        this.timer = timer;
        this.blacklist = blacklist;
    }
    
    @Override
    public void run() {
        this.chunks.forEach(this::profileChunk);
    }
    
    private void profileChunk(final Chunk chunk) {
        final int dimId = this.world.field_73011_w.getDimension();
        this.timer.startChunk(dimId);
        final Map<String, Integer[]> temp = new HashMap<String, Integer[]>();
        final BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos();
        final RayTraceResult rayTraceResult = new RayTraceResult(new Vec3d(0.0, 0.0, 0.0), EnumFacing.DOWN, (BlockPos)blockPos);
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        for (int maxY = chunk.func_76625_h(), y = 0; y < maxY; ++y) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    blockPos.func_181079_c(x + chunk.field_76635_g * 16, y, z + chunk.field_76647_h * 16);
                    final IBlockState blockState = chunk.func_186032_a(x, y, z);
                    if (!this.blacklist.contains(blockState)) {
                        final String key = MapKeys.getKey(blockState, rayTraceResult, this.world, (BlockPos)blockPos, player);
                        if (!this.dimensionData.dropsMap.containsKey(key)) {
                            this.dimensionData.dropsMap.put(key, getDrops((IBlockAccess)this.world, (BlockPos)blockPos, blockState));
                        }
                        if (!this.dimensionData.silkTouchMap.containsKey(key)) {
                            final Block block = blockState.func_177230_c();
                            final boolean canSilkTouch = block.canSilkHarvest(this.world, (BlockPos)blockPos, blockState, player);
                            this.dimensionData.silkTouchMap.put(key, canSilkTouch);
                        }
                        Integer[] array = temp.get(key);
                        if (array == null) {
                            array = new Integer[256];
                            Arrays.fill(array, 0);
                        }
                        final Integer[] array3 = array;
                        final int n = y;
                        final Integer n2 = array3[n];
                        ++array3[n];
                        temp.put(key, array);
                    }
                }
            }
        }
        for (final Map.Entry<String, Integer[]> entry : temp.entrySet()) {
            Integer[] array2 = this.dimensionData.distributionMap.get(entry.getKey());
            if (array2 == null) {
                array2 = new Integer[256];
                Arrays.fill(array2, 0);
            }
            for (int i = 0; i < 256; ++i) {
                final Integer[] array4 = array2;
                final int n3 = i;
                array4[n3] += entry.getValue()[i];
            }
            this.dimensionData.distributionMap.put(entry.getKey(), array2);
        }
        this.timer.endChunk(dimId);
    }
    
    public static Map<String, Map<Integer, Float>> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state) {
        final int totalTries = 10000;
        final Block block = state.func_177230_c();
        final Map<String, Map<Integer, Float>> resultMap = new HashMap<String, Map<Integer, Float>>();
        for (int fortune = 0; fortune <= 3; ++fortune) {
            final Map<String, Integer> dropsMap = new HashMap<String, Integer>();
            for (int i = 0; i < 10000; ++i) {
                final List<ItemStack> drops = block.getDrops(world, pos, state, fortune);
                for (final ItemStack drop : drops) {
                    if (drop == null) {
                        continue;
                    }
                    final String key = MapKeys.getKey(drop);
                    Integer count = dropsMap.get(key);
                    if (count != null) {
                        count += drop.func_190916_E();
                    }
                    else {
                        count = drop.func_190916_E();
                    }
                    dropsMap.put(key, count);
                }
            }
            for (final Map.Entry<String, Integer> dropEntry : dropsMap.entrySet()) {
                Map<Integer, Float> fortuneMap = resultMap.get(dropEntry.getKey());
                if (fortuneMap == null) {
                    fortuneMap = new HashMap<Integer, Float>();
                }
                fortuneMap.put(fortune, dropEntry.getValue() / 10000.0f);
                resultMap.put(dropEntry.getKey(), fortuneMap);
            }
        }
        return resultMap;
    }
}
