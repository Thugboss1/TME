// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.conveyor;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class ConveyorUpgradeFactory extends IForgeRegistryEntry.Impl<ConveyorUpgradeFactory>
{
    public static final ImmutableSet<EnumFacing> HORIZONTAL;
    public static final ImmutableSet<EnumFacing> DOWN;
    
    public abstract ConveyorUpgrade create(final IConveyorContainer p0, final EnumFacing p1);
    
    @Nonnull
    public Set<EnumFacing> getValidFacings() {
        return (Set<EnumFacing>)ConveyorUpgradeFactory.HORIZONTAL;
    }
    
    @Nonnull
    public abstract ResourceLocation getModel(final EnumFacing p0, final EnumFacing p1);
    
    @Nonnull
    public abstract ResourceLocation getItemModel();
    
    public Set<ResourceLocation> getTextures() {
        return Collections.emptySet();
    }
    
    public EnumFacing getSideForPlacement(final World world, final BlockPos pos, final EntityPlayer player) {
        return player.func_174811_aO();
    }
    
    static {
        HORIZONTAL = ImmutableSet.copyOf((Object[])EnumFacing.Plane.HORIZONTAL.func_179516_a());
        DOWN = ImmutableSet.of((Object)EnumFacing.DOWN);
    }
}
