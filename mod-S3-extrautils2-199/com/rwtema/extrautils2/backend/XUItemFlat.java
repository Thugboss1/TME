// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class XUItemFlat extends XUItem
{
    @SideOnly(Side.CLIENT)
    @Override
    public abstract void registerTextures();
    
    @SideOnly(Side.CLIENT)
    public abstract String getTexture(@Nullable final ItemStack p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite(@Nullable final ItemStack itemStack, final int renderPass) {
        final String texture = this.getTexture(itemStack, renderPass);
        TextureAtlasSprite sprite = (TextureAtlasSprite)Textures.sprites.get((Object)texture);
        if (sprite == null) {
            sprite = Textures.MISSING_SPRITE;
        }
        return sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public int getRenderLayers(@Nullable final ItemStack itemStack) {
        return 1;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseTexture() {
        return this.getSprite(null, 0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        for (int i = 0; i < this.getRenderLayers(stack); ++i) {
            model.addTintedSprite(this.getSprite(stack, i), this.renderLayerIn3D(stack, i), this.getTint(stack, i));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getTint(final ItemStack stack, final int i) {
        return -1;
    }
    
    public boolean renderLayerIn3D(final ItemStack stack, final int renderPass) {
        return true;
    }
}
