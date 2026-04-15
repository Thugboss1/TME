// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.biome;

import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.block.BlockQueries;
import java.util.Collection;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.BlockLog;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import net.minecraft.block.state.IBlockState;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.Random;
import org.apache.commons.lang3.tuple.Pair;

public class GeneratorUtils
{
    public static Pair<Integer, Integer> validateMinMaxHeight(int minHeight, int maxHeight) {
        if (maxHeight < minHeight) {
            final int prevMinHeight = minHeight;
            minHeight = maxHeight;
            maxHeight = prevMinHeight;
        }
        return (Pair<Integer, Integer>)Pair.of((Object)minHeight, (Object)maxHeight);
    }
    
    public static int safeNextInt(final Random random, final int i) {
        if (i <= 1) {
            return 0;
        }
        return random.nextInt(i);
    }
    
    public static int nextIntBetween(final Random rand, final int a, final int b) {
        if (a == b) {
            return a;
        }
        final int min = (a < b) ? a : b;
        final int max = (a > b) ? a : b;
        return min + rand.nextInt(1 + max - min);
    }
    
    public static IBlockState deserializeStateNonNull(final JsonObject json, final String memberName, final JsonDeserializationContext context) {
        final IBlockState state = (IBlockState)context.deserialize(json.get(memberName), (Type)IBlockState.class);
        if (state == null) {
            throw new JsonSyntaxException("Property " + memberName + " doesn't exist");
        }
        return state;
    }
    
    public static BlockPos getFirstBlockMatching(final World world, final BlockPos startPos, final IBlockPosQuery query) {
        for (BlockPos pos = startPos; pos.func_177956_o() > 0; pos = pos.func_177977_b()) {
            if (query.matches(world, pos)) {
                return pos;
            }
        }
        return null;
    }
    
    public static IProperty getAxisProperty(final IBlockState log) {
        for (final Object property : log.func_177228_b().keySet()) {
            final Collection allowedValues = ((IProperty)property).func_177700_c();
            if (allowedValues.contains(BlockLog.EnumAxis.X) && allowedValues.contains(BlockLog.EnumAxis.Y) && allowedValues.contains(BlockLog.EnumAxis.Z)) {
                return (IProperty)property;
            }
        }
        return null;
    }
    
    public enum ScatterYMethod
    {
        ANYWHERE, 
        NETHER_SURFACE, 
        NETHER_ROOF, 
        AT_SURFACE, 
        AT_GROUND, 
        BELOW_SURFACE, 
        BELOW_GROUND, 
        ABOVE_SURFACE, 
        ABOVE_GROUND;
        
        public BlockPos getBlockPos(final World world, final Random random, final int x, final int z) {
            switch (this) {
                case AT_SURFACE: {
                    final BlockPos pos = GeneratorUtils.getFirstBlockMatching(world, new BlockPos(x, 255, z), BlockQueries.surfaceBlocks);
                    return (pos == null) ? new BlockPos(x, 1, z) : pos.func_177984_a();
                }
                case AT_GROUND: {
                    final BlockPos pos = GeneratorUtils.getFirstBlockMatching(world, new BlockPos(x, 255, z), BlockQueries.groundBlocks);
                    return (pos == null) ? new BlockPos(x, 1, z) : pos.func_177984_a();
                }
                case BELOW_SURFACE: {
                    final int tempY = world.func_175645_m(new BlockPos(x, 0, z)).func_177956_o();
                    return new BlockPos(x, GeneratorUtils.nextIntBetween(random, 1, tempY - 1), z);
                }
                case BELOW_GROUND: {
                    final int tempY = world.func_175672_r(new BlockPos(x, 0, z)).func_177956_o();
                    return new BlockPos(x, GeneratorUtils.nextIntBetween(random, 1, tempY - 1), z);
                }
                case ABOVE_SURFACE: {
                    final int tempY = world.func_175645_m(new BlockPos(x, 0, z)).func_177956_o();
                    return new BlockPos(x, GeneratorUtils.nextIntBetween(random, tempY, 255), z);
                }
                case ABOVE_GROUND: {
                    final int tempY = world.func_175672_r(new BlockPos(x, 0, z)).func_177956_o();
                    return new BlockPos(x, GeneratorUtils.nextIntBetween(random, tempY, 255), z);
                }
                case NETHER_SURFACE: {
                    final int tempY = world.func_175645_m(new BlockPos(x, 0, z)).func_177956_o();
                    final BlockPos pos = GeneratorUtils.getFirstBlockMatching(world, new BlockPos(x, GeneratorUtils.nextIntBetween(random, 1, 122), z), BlockQuery.buildAnd().add(BlockQueries.solid).withAirAbove().create());
                    return (pos == null) ? new BlockPos(x, 1, z) : pos.func_177984_a();
                }
                case NETHER_ROOF: {
                    final int tempY = world.func_175645_m(new BlockPos(x, 0, z)).func_177956_o();
                    final BlockPos pos = GeneratorUtils.getFirstBlockMatching(world, new BlockPos(x, GeneratorUtils.nextIntBetween(random, 1, 122), z), BlockQuery.buildAnd().add(BlockQueries.solid).withAirBelow().create());
                    return (pos == null) ? new BlockPos(x, 1, z) : pos.func_177977_b();
                }
                default: {
                    return new BlockPos(x, GeneratorUtils.nextIntBetween(random, 1, 255), z);
                }
            }
        }
    }
}
