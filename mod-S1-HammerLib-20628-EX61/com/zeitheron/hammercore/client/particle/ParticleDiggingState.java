// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleDigging;

public class ParticleDiggingState extends ParticleDigging
{
    public ParticleDiggingState(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final IBlockState state) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, state);
    }
}
