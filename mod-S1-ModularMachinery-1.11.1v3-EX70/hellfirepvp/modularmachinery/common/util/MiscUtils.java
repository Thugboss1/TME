// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Map;

public class MiscUtils
{
    public static <K, V, N> Map<K, N> remap(final Map<K, V> map, final Function<V, N> remapFct) {
        return map.entrySet().stream().collect(Collectors.toMap((Function<? super Object, ? extends K>)Map.Entry::getKey, e -> remapFct.apply(e.getValue())));
    }
    
    public static List<String> splitStringBy(final String str, final String spl) {
        return Lists.newArrayList((Object[])str.split(spl));
    }
    
    public static BlockPos rotateYCCWNorthUntil(final BlockPos at, final EnumFacing dir) {
        EnumFacing currentFacing;
        BlockPos pos;
        for (currentFacing = EnumFacing.NORTH, pos = at; currentFacing != dir; currentFacing = currentFacing.func_176735_f(), pos = new BlockPos(pos.func_177952_p(), pos.func_177956_o(), -pos.func_177958_n())) {}
        return pos;
    }
    
    public static BlockArray rotateYCCWNorthUntil(final BlockArray array, final EnumFacing dir) {
        EnumFacing currentFacing;
        BlockArray rot;
        for (currentFacing = EnumFacing.NORTH, rot = array; currentFacing != dir; currentFacing = currentFacing.func_176735_f(), rot = rot.rotateYCCW()) {}
        return rot;
    }
    
    public static BlockPos rotateYCCW(final BlockPos pos) {
        return new BlockPos(pos.func_177952_p(), pos.func_177956_o(), -pos.func_177958_n());
    }
    
    public static <T> List<T> flatten(final Collection<List<T>> collection) {
        return collection.stream().flatMap((Function<? super List<T>, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
    }
    
    @Nullable
    public static <T> T iterativeSearch(final Collection<T> collection, final Predicate<T> matchingFct) {
        for (final T element : collection) {
            if (matchingFct.test(element)) {
                return element;
            }
        }
        return null;
    }
    
    public static long clamp(final long num, final long min, final long max) {
        if (num < min) {
            return min;
        }
        return (num > max) ? max : num;
    }
}
