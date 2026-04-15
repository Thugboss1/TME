// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.utils;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3i;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import java.util.Collection;

public class MiscUtils
{
    public static boolean isNotEmpty(final Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }
    
    public static ITextComponent translate(final int mark) {
        return (ITextComponent)new TextComponentTranslation("tips.tip" + mark, new Object[0]);
    }
    
    public static boolean areNull(final Object... objs) {
        return Arrays.stream(objs).anyMatch(Objects::isNull);
    }
    
    public static boolean isNotAirOrCanReplaced(final BlockPos pos, final World world) {
        return !world.func_175623_d(pos) && (!(world.func_180495_p(pos).func_177230_c() instanceof IPlantable) || world.func_175625_s(pos) != null);
    }
    
    public static boolean isLiquid(final IBlockState state) {
        final Block block = state.func_177230_c();
        return block instanceof BlockFluidBase || block == Blocks.field_150355_j || block == Blocks.field_150353_l;
    }
    
    public static boolean isNotLiquid(final IBlockState state) {
        return !isLiquid(state);
    }
    
    public static Map<BlockPos, BlockArray.BlockInformation> sortedAndCopy(final Map<BlockPos, BlockArray.BlockInformation> map) {
        final List<BlockPos> liquidList = Lists.newArrayList();
        final List<BlockPos> noFullBlockList = Lists.newArrayList();
        final Map<BlockPos, BlockArray.BlockInformation> toReturn = Maps.newLinkedHashMap();
        for (final Map.Entry<BlockPos, BlockArray.BlockInformation> entry : map.entrySet()) {
            if (entry.getValue().getSampleState().func_185913_b()) {
                noFullBlockList.add(entry.getKey());
            }
            else if (isLiquid(entry.getValue().getSampleState())) {
                liquidList.add(entry.getKey());
            }
            else {
                toReturn.put(new BlockPos((Vec3i)entry.getKey()), entry.getValue().copy());
            }
        }
        noFullBlockList.forEach(pos -> {
            final BlockArray.BlockInformation blockInformation = toReturn.put(new BlockPos((Vec3i)pos), map.get(pos).copy());
            return;
        });
        liquidList.forEach(pos -> {
            final BlockArray.BlockInformation blockInformation2 = toReturn.put(new BlockPos((Vec3i)pos), map.get(pos).copy());
            return;
        });
        return toReturn;
    }
}
