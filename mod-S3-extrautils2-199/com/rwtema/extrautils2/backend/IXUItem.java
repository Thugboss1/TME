// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IXUItem extends IRegisterItemColors
{
    @SideOnly(Side.CLIENT)
    void registerTextures();
    
    @SideOnly(Side.CLIENT)
    IBakedModel createModel(final int p0);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getBaseTexture();
    
    @SideOnly(Side.CLIENT)
    void addQuads(final PassthruModelItem.ModelLayer p0, final ItemStack p1, @Nullable final World p2, @Nullable final EntityLivingBase p3);
    
    @SideOnly(Side.CLIENT)
    void postTextureRegister();
    
    @SideOnly(Side.CLIENT)
    boolean renderAsTool();
    
    @SideOnly(Side.CLIENT)
    void clearCaches();
    
    @SideOnly(Side.CLIENT)
    boolean allowOverride();
    
    @SideOnly(Side.CLIENT)
    int getMaxMetadata();
    
    @SideOnly(Side.CLIENT)
    default String getModelSubName(final int metadata) {
        return String.valueOf(metadata);
    }
}
