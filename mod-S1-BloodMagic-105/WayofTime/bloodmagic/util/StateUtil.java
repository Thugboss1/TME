// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public class StateUtil
{
    public static IBlockState parseState(final String state) {
        if (!state.contains("[")) {
            return ((Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(state))).func_176223_P();
        }
        final String[] split = state.split("\\[");
        split[1] = split[1].substring(0, split[1].lastIndexOf("]"));
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(split[0]));
        if (block == Blocks.field_150350_a) {
            return block.func_176223_P();
        }
        final BlockStateContainer blockState = block.func_176194_O();
        IBlockState returnState = blockState.func_177621_b();
        final String[] split2;
        final String[] stateValues = split2 = split[1].split(",");
        for (final String value : split2) {
            final String[] valueSplit = value.split("=");
            final IProperty property = blockState.func_185920_a(valueSplit[0]);
            if (property != null) {
                returnState = returnState.func_177226_a(property, (Comparable)property.func_185929_b(valueSplit[1]).get());
            }
        }
        return returnState;
    }
}
