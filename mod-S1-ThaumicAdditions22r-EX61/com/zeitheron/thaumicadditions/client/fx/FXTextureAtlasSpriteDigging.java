// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.fx;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleDigging;

public class FXTextureAtlasSpriteDigging extends ParticleDigging
{
    public FXTextureAtlasSpriteDigging(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final IBlockState state, final TextureAtlasSprite sprite) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, state);
        this.func_187117_a(sprite);
    }
}
