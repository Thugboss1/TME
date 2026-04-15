// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.base.Optional;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;

public class BlockUtils
{
    public static final int UPDATE = 1;
    public static final int SEND_TO_CLIENTS = 2;
    public static final int NO_RERENDER = 4;
    public static final int RERENDER_MAIN_THREAD = 8;
    public static final int NO_OBSERVERS = 16;
    public static final int DEFAULT = 3;
    public static final int DEFAULT_AND_RERENDER = 11;
    public static final IBlockState AIR_STATE;
    public static final String DATA_TAG = "BlockEntityTag";
    
    public static String getNameFromState(final IBlockState state) {
        if (state == BlockUtils.AIR_STATE) {
            return "minecraft:air";
        }
        final StringBuilder builder = new StringBuilder();
        builder.append(Block.field_149771_c.func_177774_c((Object)state.func_177230_c()));
        if (state != state.func_177230_c().func_176223_P() && !state.func_177228_b().isEmpty()) {
            builder.append('[');
            boolean first = true;
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                if (first) {
                    first = false;
                }
                else {
                    builder.append(',');
                }
                builder.append(entry.getKey().func_177701_a());
                builder.append('=');
                builder.append(entry.getKey().func_177702_a((Comparable)CommonUtils.cast(entry.getValue())));
            }
            builder.append(']');
        }
        return builder.toString();
    }
    
    public static IBlockState getStateFromName(final String name, final IBlockState def) {
        if (name.isEmpty()) {
            return def;
        }
        final int p = name.indexOf(91);
        final String stateName = (p == -1) ? name : name.substring(0, p);
        IBlockState state = ((Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(stateName))).func_176223_P();
        if (state == BlockUtils.AIR_STATE) {
            return def;
        }
        if (p >= 0) {
            for (final String property : name.substring(p + 1, name.length() - 1).split(",")) {
                final String[] p2 = property.split("=", 2);
                final IProperty<?> property2 = (IProperty<?>)state.func_177230_c().func_176194_O().func_185920_a(p2[0]);
                if (property2 != null) {
                    final Optional<?> propValue = (Optional<?>)property2.func_185929_b(p2[1]);
                    if (propValue.isPresent()) {
                        state = state.func_177226_a((IProperty)property2, (Comparable)CommonUtils.cast(propValue.get()));
                    }
                }
            }
        }
        return state;
    }
    
    public static IBlockState getStateFromName(final String name) {
        return getStateFromName(name, BlockUtils.AIR_STATE);
    }
    
    public static void notifyBlockUpdate(final World world, final BlockPos pos, @Nullable IBlockState state) {
        if (state == null) {
            state = world.func_180495_p(pos);
        }
        world.func_184138_a(pos, state, state, 11);
    }
    
    public static boolean hasData(final ItemStack stack) {
        final NBTTagCompound nbt = stack.func_77978_p();
        return nbt != null && nbt.func_74764_b("BlockEntityTag");
    }
    
    public static NBTTagCompound getData(final ItemStack stack) {
        final NBTTagCompound nbt = stack.func_77978_p();
        return (nbt != null) ? nbt.func_74775_l("BlockEntityTag") : new NBTTagCompound();
    }
    
    public static void removeData(final ItemStack stack) {
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt != null) {
            nbt.func_82580_o("BlockEntityTag");
            nbt.func_74775_l("display").func_82580_o("Lore");
            stack.func_77982_d(NBTUtils.minimize(nbt));
        }
    }
    
    static {
        AIR_STATE = Blocks.field_150350_a.func_176223_P();
    }
}
