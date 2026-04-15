// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;

public class FoamyBlockStateContainer extends BlockStateContainer
{
    public FoamyBlockStateContainer(final Block blockIn, final IProperty<?>... properties) {
        super(blockIn, (IProperty[])properties);
    }
    
    protected BlockStateContainer.StateImplementation createState(final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        if (block == null || block.getClass().getName().startsWith("jds.bibliocraft")) {
            return this.createState_foamfix_old(block, properties, unlistedProperties);
        }
        return new FoamyBlockState(PropertyValueMapper.getOrCreate(this), block, properties);
    }
    
    protected BlockStateContainer.StateImplementation createState_foamfix_old(final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        return null;
    }
}
