// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Optional;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;

public class FoamyExtendedBlockStateContainer extends ExtendedBlockState
{
    public FoamyExtendedBlockStateContainer(final Block blockIn, final IProperty<?>[] properties, final IUnlistedProperty<?>[] unlistedProperties) {
        super(blockIn, (IProperty[])properties, (IUnlistedProperty[])unlistedProperties);
    }
    
    protected BlockStateContainer.StateImplementation createState(final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        if (block == null || block.getClass().getName().startsWith("jds.bibliocraft")) {
            return this.createState_foamfix_old(block, properties, unlistedProperties);
        }
        if (unlistedProperties == null || unlistedProperties.isEmpty()) {
            return new FoamyBlockState(PropertyValueMapper.getOrCreate((BlockStateContainer)this), block, properties);
        }
        boolean has = false;
        for (final Optional o : unlistedProperties.values()) {
            if (o.isPresent()) {
                has = true;
                break;
            }
        }
        return new FoamyExtendedBlockState(PropertyValueMapper.getOrCreate((BlockStateContainer)this), block, properties, unlistedProperties, has);
    }
    
    protected BlockStateContainer.StateImplementation createState_foamfix_old(final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        return null;
    }
}
