// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.backend.model.Textures;

public class SimpleWorldTexture implements ISolidWorldTexture
{
    final String texture;
    
    public SimpleWorldTexture(final String texture) {
        this.texture = texture;
        Textures.register(texture);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getWorldIcon(final IBlockAccess world, final BlockPos blockPos, final EnumFacing side) {
        return Textures.getSprite(this.texture);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getItemTexture(final EnumFacing side) {
        return this.texture;
    }
}
