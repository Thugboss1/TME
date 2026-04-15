// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

public class CreativeModel implements IModel
{
    public static CreativeModel instance;
    public static CreativeBakedModel bakedModel;
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableSet.of();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableSet.of();
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)CreativeModel.bakedModel;
    }
    
    static {
        CreativeModel.instance = new CreativeModel();
        CreativeModel.bakedModel = new CreativeBakedModel();
    }
}
