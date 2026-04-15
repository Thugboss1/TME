// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import org.apache.commons.lang3.Validate;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.google.common.collect.ImmutableMap;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStateContainerCompat extends BlockStateContainer
{
    public BlockStateContainerCompat(final Block blockIn, final IProperty<?>[] properties) {
        super(blockIn, (IProperty[])properties);
    }
    
    protected BlockStateContainerCompat(final Block blockIn, final IProperty<?>[] properties, final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        super(blockIn, (IProperty[])properties, (ImmutableMap)unlistedProperties);
    }
    
    @Nonnull
    protected BlockStateContainer.StateImplementation createState(@Nonnull final Block block, @Nonnull final ImmutableMap<IProperty<?>, Comparable<?>> properties, @Nullable final ImmutableMap<IUnlistedProperty<?>, Optional<?>> unlistedProperties) {
        Validate.isTrue(unlistedProperties == null || unlistedProperties.isEmpty());
        return this.createState(block, properties);
    }
    
    protected BlockStateContainer.StateImplementation createState(final Block block, final ImmutableMap<IProperty<?>, Comparable<?>> properties) {
        return super.createState(block, (ImmutableMap)properties, (ImmutableMap)null);
    }
}
