// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.util.Map;
import java.util.LinkedList;
import com.google.common.base.Objects;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;

public class BlockStateUtils
{
    public static int hashBlockState(final IBlockState state) {
        if (state instanceof IExtendedBlockState) {
            return hashBlockState((IExtendedBlockState)state);
        }
        return hashBlockState_(state);
    }
    
    public static int hashBlockState_(final IBlockState state) {
        return Objects.hashCode(new Object[] { state.toString() });
    }
    
    private static int hashBlockState(final IExtendedBlockState state) {
        final List<String> toHash = new LinkedList<String>();
        toHash.add(state.toString());
        toHash.add("meta=" + state.func_177230_c().func_176201_c((IBlockState)state));
        for (final Map.Entry<IUnlistedProperty<?>, Optional<?>> entry : state.getUnlistedProperties().entrySet()) {
            final IUnlistedProperty property = entry.getKey();
            toHash.add(property.getName() + "=" + property.valueToString(state.getValue(property)));
        }
        return Objects.hashCode(toHash.toArray());
    }
}
