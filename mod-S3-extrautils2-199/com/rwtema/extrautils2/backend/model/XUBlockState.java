// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import javax.annotation.Nonnull;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.util.Collection;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.StringUtils;
import java.util.Map;
import com.rwtema.extrautils2.backend.IMetaProperty;
import net.minecraft.block.properties.IProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;

public class XUBlockState extends BlockStateContainer.StateImplementation implements IExtendedBlockState
{
    @SideOnly(Side.CLIENT)
    public ThreadLocal<MutableModel> result;
    public int metadata;
    public int dropMeta;
    public String dropName;
    public String unlocalizedName;
    @Nullable
    private IBlockState clean;
    
    public XUBlockState(final Block blockIn, final ImmutableMap<IProperty<?>, Comparable<?>> propertiesIn) {
        super(blockIn, (ImmutableMap)propertiesIn);
    }
    
    private static <T extends Comparable<T>> IBlockState withDefaultMetaProperty(final IBlockState base, final IMetaProperty<T> property) {
        return base.func_177226_a((IProperty)property, (Comparable)property.getDefaultValue());
    }
    
    public void func_177235_a(final Map<Map<IProperty<?>, Comparable<?>>, BlockStateContainer.StateImplementation> map) {
        super.func_177235_a((Map)map);
        this.clean = null;
    }
    
    public String getUnlocalizedName() {
        if (this.unlocalizedName == null) {
            if (StringUtils.func_151246_b(this.dropName)) {
                this.unlocalizedName = this.func_177230_c().func_149739_a() + ".name";
            }
            else {
                this.unlocalizedName = this.func_177230_c().func_149739_a() + "." + this.dropName + ".name";
            }
        }
        return this.unlocalizedName;
    }
    
    @SideOnly(Side.CLIENT)
    public void load(final BoxModel model) {
        if (this.result == null) {
            this.result = ThreadLocal.withInitial(() -> new MutableModel(Transforms.blockTransforms));
        }
        model.loadIntoMutable(this.result.get(), MinecraftForgeClient.getRenderLayer());
    }
    
    public void clearPropertyTable() {
        this.field_177238_c = null;
    }
    
    public Collection<IUnlistedProperty<?>> getUnlistedNames() {
        return (Collection<IUnlistedProperty<?>>)ImmutableList.of();
    }
    
    public <V> V getValue(final IUnlistedProperty<V> property) {
        throw new IllegalArgumentException("Cannot get unlisted property " + property + " as it does not exist in " + this.func_177230_c().func_176194_O());
    }
    
    public <V> IExtendedBlockState withProperty(final IUnlistedProperty<V> property, final V value) {
        throw new IllegalArgumentException("Cannot set unlisted property " + property + " as it does not exist in " + this.func_177230_c().func_176194_O());
    }
    
    public ImmutableMap getUnlistedProperties() {
        return ImmutableMap.of();
    }
    
    @Nonnull
    public IBlockState getClean() {
        IBlockState clean = this.clean;
        if (clean == null) {
            clean = (IBlockState)this;
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : this.func_177228_b().entrySet()) {
                if (entry.getKey() instanceof IMetaProperty) {
                    final IMetaProperty<?> metaProperty = (IMetaProperty)entry.getKey();
                    clean = withDefaultMetaProperty(clean, metaProperty);
                }
            }
            this.clean = clean;
        }
        return clean;
    }
}
