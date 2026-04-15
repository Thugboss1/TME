// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.Objects;
import java.util.StringJoiner;
import crafttweaker.api.block.BlockStateMatcherOr;
import crafttweaker.api.block.IBlockStateMatcher;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import com.google.common.base.Optional;
import net.minecraft.block.properties.IProperty;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.world.IWorld;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockProperties;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.block.IBlockState;

public class MCBlockState extends MCBlockProperties implements IBlockState
{
    private final net.minecraft.block.state.IBlockState blockState;
    private IBlock block;
    
    public MCBlockState(final net.minecraft.block.state.IBlockState blockState) {
        super((net.minecraft.block.state.IBlockProperties)blockState);
        this.blockState = blockState;
        final Block block = blockState.func_177230_c();
        final int meta = block.func_176201_c(blockState);
        this.block = new MCSpecificBlock(block, meta);
    }
    
    @Override
    public IBlock getBlock() {
        return this.block;
    }
    
    @Override
    public int getMeta() {
        return this.block.getMeta();
    }
    
    @Override
    public boolean isReplaceable(final IWorld world, final IBlockPos blockPos) {
        return this.blockState.func_177230_c().func_176200_f((IBlockAccess)world.getInternal(), (BlockPos)blockPos.getInternal());
    }
    
    @Override
    public int compare(final IBlockState other) {
        int result = 0;
        if (!this.getInternal().equals(other.getInternal())) {
            if (this.blockState.func_177230_c().equals(((net.minecraft.block.state.IBlockState)other.getInternal()).func_177230_c())) {
                result = Integer.compare(this.getMeta(), other.getMeta());
            }
            else {
                final int blockId = ((ForgeRegistry)ForgeRegistries.BLOCKS).getID((IForgeRegistryEntry)((net.minecraft.block.state.IBlockState)this.getInternal()).func_177230_c());
                final int otherBlockId = ((ForgeRegistry)ForgeRegistries.BLOCKS).getID((IForgeRegistryEntry)((net.minecraft.block.state.IBlockState)other.getInternal()).func_177230_c());
                result = Integer.compare(blockId, otherBlockId);
            }
        }
        return result;
    }
    
    @Override
    public IBlockState withProperty(final String name, final String value) {
        final IProperty property = this.blockState.func_177230_c().func_176194_O().func_185920_a(name);
        if (property == null) {
            CraftTweakerAPI.logWarning("Invalid property name");
        }
        else {
            final Optional<? extends Comparable> propValue = (Optional<? extends Comparable>)property.func_185929_b(value);
            if (propValue.isPresent()) {
                return new MCBlockState(this.blockState.func_177226_a(property, (Comparable)propValue.get()));
            }
            CraftTweakerAPI.logWarning("Invalid property value");
        }
        return this;
    }
    
    @Override
    public List<String> getPropertyNames() {
        final List<String> props = new ArrayList<String>();
        for (final IProperty<?> prop : this.blockState.func_177227_a()) {
            props.add(prop.func_177701_a());
        }
        return (List<String>)ImmutableList.copyOf((Collection)props);
    }
    
    @Override
    public String getPropertyValue(final String name) {
        final IProperty<?> prop = (IProperty<?>)this.blockState.func_177230_c().func_176194_O().func_185920_a(name);
        if (prop != null) {
            return this.blockState.func_177229_b((IProperty)prop).toString();
        }
        CraftTweakerAPI.logWarning("Invalid property name");
        return "";
    }
    
    @Override
    public List<String> getAllowedValuesForProperty(final String name) {
        final IProperty<?> prop = (IProperty<?>)this.blockState.func_177230_c().func_176194_O().func_185920_a(name);
        if (prop != null) {
            final List<String> values = new ArrayList<String>();
            prop.func_177700_c().forEach(v -> values.add(v.toString()));
            return values;
        }
        CraftTweakerAPI.logWarning("Invalid property name");
        return (List<String>)ImmutableList.of();
    }
    
    @Override
    public Map<String, String> getProperties() {
        final Map<String, String> props = new HashMap<String, String>();
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : this.blockState.func_177228_b().entrySet()) {
            props.put(entry.getKey().func_177701_a(), entry.getValue().toString());
        }
        return (Map<String, String>)ImmutableMap.copyOf((Map)props);
    }
    
    @Override
    public IBlockStateMatcher matchBlock() {
        return new BlockStateMatcher(this);
    }
    
    @Override
    public boolean matches(final IBlockState other) {
        return this.compare(other) == 0;
    }
    
    @Override
    public IBlockStateMatcher or(final IBlockStateMatcher matcher) {
        return new BlockStateMatcherOr(this, matcher);
    }
    
    @Override
    public Collection<IBlockState> getMatchingBlockStates() {
        return (Collection<IBlockState>)ImmutableList.of((Object)this);
    }
    
    @Override
    public IBlockStateMatcher allowValuesForProperty(final String name, final String... values) {
        CraftTweakerAPI.logWarning("IBlockStateMatcher#allowValuesForProperty is deprecated. Please use IBlockStateMatcher#withMatchedValuesForProperty instead.");
        return this.withMatchedValuesForProperty(name, values);
    }
    
    @Override
    public IBlockStateMatcher withMatchedValuesForProperty(final String name, final String... values) {
        final Map<String, List<String>> newProps = new HashMap<String, List<String>>();
        final List<String> newValues = (List<String>)ImmutableList.copyOf((Object[])values);
        if (newValues.contains("*") && newValues.size() > 1) {
            newProps.put(name, (List<String>)ImmutableList.of((Object)"*"));
        }
        else {
            newProps.put(name, newValues);
        }
        return new BlockStateMatcher(this, newProps);
    }
    
    @Override
    public List<String> getMatchedValuesForProperty(final String name) {
        return (List<String>)ImmutableList.of((Object)this.getPropertyValue(name));
    }
    
    @Override
    public Map<String, List<String>> getMatchedProperties() {
        final Map<String, List<String>> props = new HashMap<String, List<String>>();
        for (final Map.Entry<String, String> entry : this.getProperties().entrySet()) {
            props.put(entry.getKey(), (List<String>)ImmutableList.of((Object)entry.getValue()));
        }
        return (Map<String, List<String>>)ImmutableMap.copyOf((Map)props);
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder("<blockstate:");
        builder.append(this.blockState.func_177230_c().getRegistryName());
        if (!this.blockState.func_177228_b().isEmpty()) {
            builder.append(":");
            final StringJoiner joiner = new StringJoiner(",");
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : this.blockState.func_177228_b().entrySet()) {
                joiner.add(entry.getKey().func_177701_a() + "=" + entry.getValue());
            }
            builder.append(joiner);
        }
        return builder.append(">").toString();
    }
    
    @Override
    public boolean isCompound() {
        return false;
    }
    
    @Override
    public String toCommandString() {
        return this.toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final MCBlockState that = (MCBlockState)o;
        return Objects.equals(this.blockState, that.blockState) && Objects.equals(this.block, that.block);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.blockState, this.block);
    }
}
