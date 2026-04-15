// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import java.util.Collection;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.property.IExtendedBlockState;

public class FoamyExtendedBlockState extends FoamyBlockState implements IExtendedBlockState
{
    private final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties;
    private final boolean hasUnlistedProperty;
    
    public FoamyExtendedBlockState(final PropertyValueMapper owner, final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties, final boolean hasUnlistedProperty) {
        super(owner, block, properties);
        this.unlistedProperties = unlistedProperties;
        this.hasUnlistedProperty = hasUnlistedProperty;
    }
    
    public FoamyExtendedBlockState(final PropertyValueMapper owner, final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties, final boolean hasUnlistedProperty, final int value) {
        super(owner, block, properties);
        this.unlistedProperties = unlistedProperties;
        this.hasUnlistedProperty = hasUnlistedProperty;
        this.value = value;
    }
    
    @Override
    public <T extends Comparable<T>, V extends T> IBlockState func_177226_a(final IProperty<T> property, final V propertyValue) {
        final int newValue = this.owner.withPropertyValue(this.value, property, propertyValue);
        if (newValue == this.value) {
            return (IBlockState)this;
        }
        if (newValue < 0) {
            if (!this.func_177228_b().containsKey((Object)property)) {
                throw new IllegalArgumentException("Cannot set property " + property + " as it does not exist in " + this.func_177230_c().func_176194_O());
            }
            if (!property.func_177700_c().contains(propertyValue)) {
                throw new IllegalArgumentException("Cannot set property " + property + " to " + this.value + " on block " + Block.field_149771_c.func_177774_c((Object)this.func_177230_c()) + ", it is not an allowed value");
            }
            throw new IllegalArgumentException("Cannot set property " + property + " because FoamFix could not find a mapping for it! Please reproduce without FoamFix first!");
        }
        else {
            final IBlockState state = this.owner.getPropertyByValue(newValue);
            if (state == null) {
                throw new IllegalArgumentException("Incomplete? list of values when trying to set property " + property + "! Please reproduce without FoamFix first! (Info: " + this.func_177230_c().getRegistryName() + " " + this.value + " -> " + newValue + ")");
            }
            if (this.hasUnlistedProperty) {
                return (IBlockState)new FoamyExtendedBlockState(this.owner, this.func_177230_c(), (ImmutableMap<IProperty<?>, Comparable<?>>)state.func_177228_b(), this.unlistedProperties, true, newValue);
            }
            return state;
        }
    }
    
    public <V> IExtendedBlockState withProperty(final IUnlistedProperty<V> property, final V value) {
        if (!property.isValid((Object)value)) {
            throw new IllegalArgumentException("Cannot set unlisted property " + property + " to " + value + " on block " + Block.field_149771_c.func_177774_c((Object)this.func_177230_c()) + ", it is not an allowed value");
        }
        boolean hasOpt = false;
        boolean setValue = false;
        final ImmutableMap.Builder<IUnlistedProperty<?>, Optional<?>> newMap = (ImmutableMap.Builder<IUnlistedProperty<?>, Optional<?>>)new ImmutableMap.Builder();
        for (final Map.Entry<IUnlistedProperty<?>, Optional<?>> entry : this.unlistedProperties.entrySet()) {
            final IUnlistedProperty<?> entryKey = entry.getKey();
            if (!setValue && entryKey.equals(property)) {
                newMap.put((Object)entryKey, (Object)Optional.ofNullable(value));
                setValue = true;
            }
            else {
                final Optional<?> entryValue = entry.getValue();
                newMap.put((Object)entryKey, (Object)entryValue);
                hasOpt |= entryValue.isPresent();
            }
        }
        if (!setValue) {
            throw new IllegalArgumentException("Cannot set unlisted property " + property + " as it does not exist in " + this.func_177230_c().func_176194_O());
        }
        if (value != null || hasOpt) {
            return (IExtendedBlockState)new FoamyExtendedBlockState(this.owner, this.func_177230_c(), (ImmutableMap<IProperty<?>, Comparable<?>>)this.func_177228_b(), (ImmutableMap<IUnlistedProperty<?>, Optional<?>>)newMap.build(), true, this.value);
        }
        return (IExtendedBlockState)this.owner.getPropertyByValue(this.value);
    }
    
    public Collection<IUnlistedProperty<?>> getUnlistedNames() {
        return (Collection<IUnlistedProperty<?>>)this.unlistedProperties.keySet();
    }
    
    public <V> V getValue(final IUnlistedProperty<V> property) {
        final Optional optional = (Optional)this.unlistedProperties.get((Object)property);
        if (optional == null) {
            throw new IllegalArgumentException("Cannot get unlisted property " + property + " as it does not exist in " + this.func_177230_c().func_176194_O());
        }
        return property.getType().cast(optional.orElse(null));
    }
    
    public ImmutableMap<IUnlistedProperty<?>, Optional<?>> getUnlistedProperties() {
        return this.unlistedProperties;
    }
    
    public IBlockState getClean() {
        return this.owner.getPropertyByValue(this.value);
    }
}
