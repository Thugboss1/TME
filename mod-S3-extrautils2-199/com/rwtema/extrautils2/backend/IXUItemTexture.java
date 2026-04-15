// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.rwtema.extrautils2.backend.model.Textures;

public interface IXUItemTexture extends IXUItem
{
    default void registerTextures() {
        for (int i = 0; i <= this.getMaxMetadata(); ++i) {
            Textures.register(this.getTexture(i));
        }
    }
    
    String getTexture(final int p0);
    
    default IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem(this);
    }
    
    default TextureAtlasSprite getBaseTexture() {
        return Textures.getSprite(this.getTexture(0));
    }
    
    default void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addSprite(Textures.getSprite(this.getTexture(stack.func_77960_j())));
    }
    
    default void postTextureRegister() {
    }
    
    default void clearCaches() {
    }
    
    default boolean allowOverride() {
        return true;
    }
    
    int getMaxMetadata();
}
