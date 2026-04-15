// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.variables;

import com.google.common.base.Optional;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import cofh.shade.com.typesafe.config.Config;
import java.util.Map;
import net.minecraft.nbt.NBTException;
import org.apache.logging.log4j.Level;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.util.math.MathHelper;
import cofh.shade.com.typesafe.config.ConfigObject;
import cofh.cofhworld.CoFHWorld;
import cofh.shade.com.typesafe.config.ConfigList;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigValue;

public class BlockData
{
    public static boolean parseBlockList(final ConfigValue blockEntry, final List<WeightedBlock> list, final boolean wildcard) {
        if (blockEntry == null) {
            return false;
        }
        if (blockEntry.valueType() == ConfigValueType.LIST) {
            final ConfigList blockList = (ConfigList)blockEntry;
            for (int i = 0, e = blockList.size(); i < e; ++i) {
                final WeightedBlock entry = parseBlockEntry(blockList.get(i), wildcard);
                if (entry == null) {
                    return false;
                }
                list.add(entry);
            }
        }
        else {
            if (blockEntry.valueType() == ConfigValueType.NULL) {
                return true;
            }
            final WeightedBlock entry2 = parseBlockEntry(blockEntry, wildcard);
            if (entry2 == null) {
                return false;
            }
            list.add(entry2);
        }
        return true;
    }
    
    public static WeightedBlock parseBlockEntry(final ConfigValue blockEntry, final boolean wildcard) {
        final int min = wildcard ? 0 : -1;
        switch (blockEntry.valueType()) {
            case NULL: {
                CoFHWorld.log.warn("Null Block entry on line {}!", (Object)blockEntry.origin().lineNumber());
                return null;
            }
            case OBJECT: {
                final Config blockObject = ((ConfigObject)blockEntry).toConfig();
                if (!blockObject.hasPath("name")) {
                    CoFHWorld.log.error("Block entry needs a name!");
                    return null;
                }
                final String blockName;
                final Block block = parseBlock(blockName = blockObject.getString("name"));
                if (block == null) {
                    CoFHWorld.log.error("Invalid block name on line {}!", (Object)blockObject.getValue("name").origin().lineNumber());
                    return null;
                }
                final int weight = blockObject.hasPath("weight") ? MathHelper.func_76125_a(blockObject.getInt("weight"), 1, 1000000) : 100;
                NBTTagCompound dataTag = null;
                if (blockObject.hasPath("data-tag")) {
                    try {
                        dataTag = JsonToNBT.func_180713_a(blockObject.getString("data-tag"));
                    }
                    catch (final NBTException e) {
                        CoFHWorld.log.error("Invalid NBT data defined on line {}.", (Object)blockObject.getValue("data-tag").origin().lineNumber());
                        CoFHWorld.log.catching(Level.DEBUG, (Throwable)e);
                    }
                }
                if (blockObject.hasPath("properties")) {
                    final BlockStateContainer blockstatecontainer = block.func_176194_O();
                    IBlockState state = block.func_176223_P();
                    for (final Map.Entry<String, ConfigValue> propEntry : blockObject.getObject("properties").entrySet()) {
                        IProperty<?> prop = (IProperty<?>)blockstatecontainer.func_185920_a((String)propEntry.getKey());
                        if (prop == null) {
                            CoFHWorld.log.warn("Block '{}' does not have property '{}'.", (Object)blockName, (Object)propEntry.getKey());
                        }
                        if (propEntry.getValue().valueType() != ConfigValueType.STRING) {
                            CoFHWorld.log.error("Property '{}' is not a string. All block properties must be strings.", (Object)propEntry.getKey());
                            prop = null;
                        }
                        if (prop != null) {
                            state = setValue(state, prop, (String)propEntry.getValue().unwrapped());
                            if (state == null) {
                                return null;
                            }
                            continue;
                        }
                    }
                    return new WeightedBlock(state, dataTag, weight);
                }
                ConfigValue data = null;
                if (blockObject.hasPath("data")) {
                    data = blockObject.getValue("data");
                }
                else if (blockObject.hasPath("metadata")) {
                    data = blockObject.getValue("metadata");
                }
                if (data != null) {
                    CoFHWorld.log.warn("Using `metadata` (at line: {}) for blocks is deprecated, and will be removed in the future. Use `properties` instead.", (Object)data.origin().lineNumber());
                    if (data.valueType() != ConfigValueType.NUMBER) {
                        data = null;
                    }
                }
                final int metadata = (data != null) ? MathHelper.func_76125_a(((Number)data.unwrapped()).intValue(), min, 15) : min;
                return new WeightedBlock(block, metadata, dataTag, weight);
            }
            case STRING: {
                final Block block = parseBlock((String)blockEntry.unwrapped());
                if (block == null) {
                    CoFHWorld.log.error("Invalid block name on line {}!", (Object)blockEntry.origin().lineNumber());
                    return null;
                }
                return new WeightedBlock(block, min);
            }
            default: {
                CoFHWorld.log.error("Invalid type for block entry on line!", (Object)blockEntry.origin().lineNumber());
                return null;
            }
        }
    }
    
    private static Block parseBlock(final String blockName) {
        final ResourceLocation loc = new ResourceLocation(blockName);
        if (ForgeRegistries.BLOCKS.containsKey(loc)) {
            return (Block)ForgeRegistries.BLOCKS.getValue(loc);
        }
        return null;
    }
    
    private static <T extends Comparable<T>> IBlockState setValue(final IBlockState state, final IProperty<T> prop, final String val) {
        final Optional<T> value = (Optional<T>)prop.func_185929_b(val);
        if (!value.isPresent()) {
            final String[] valid = prop.func_177700_c().stream().map((Function<? super Object, ?>)prop::func_177702_a).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()).toArray(new String[0]);
            CoFHWorld.log.error("Unknown value `{}` for property '{}'; allowed values are: \n{}", (Object)val, (Object)prop.func_177701_a(), (Object)Arrays.toString(valid));
            return null;
        }
        return state.func_177226_a((IProperty)prop, (Comparable)value.get());
    }
}
