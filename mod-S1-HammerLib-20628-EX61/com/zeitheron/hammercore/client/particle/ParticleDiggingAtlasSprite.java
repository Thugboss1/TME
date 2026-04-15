// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleDigging;

public class ParticleDiggingAtlasSprite extends ParticleDigging
{
    public ParticleDiggingAtlasSprite(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final IBlockState state, final TextureAtlasSprite sprite) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, state);
        this.func_187117_a(sprite);
    }
}
