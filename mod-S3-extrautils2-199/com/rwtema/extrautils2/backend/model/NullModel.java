// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import com.google.common.collect.ImmutableMap;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.SimpleBakedModel;

public abstract class NullModel extends SimpleBakedModel
{
    protected static final List<BakedQuad> EMPTY_QUADS;
    protected static final boolean EMPTY_AMBIENTOCCLUSION = false;
    protected static final boolean EMPTY_GUI3D = false;
    protected static final TextureAtlasSprite EMPTY_TEXTURE;
    protected static final ItemCameraTransforms EMPTY_CAMERATRANSFORMS;
    protected static final Map<EnumFacing, List<BakedQuad>> EMPTY_FACE_QUADS;
    
    public NullModel() {
        super((List)NullModel.EMPTY_QUADS, (Map)NullModel.EMPTY_FACE_QUADS, false, false, Textures.MISSING_SPRITE, NullModel.EMPTY_CAMERATRANSFORMS, new ItemOverrideList((List)ImmutableList.of()));
    }
    
    @Nonnull
    public abstract TextureAtlasSprite func_177554_e();
    
    static {
        EMPTY_QUADS = (List)ImmutableList.of();
        EMPTY_TEXTURE = null;
        EMPTY_CAMERATRANSFORMS = ItemCameraTransforms.field_178357_a;
        EMPTY_FACE_QUADS = (Map)ImmutableMap.builder().put((Object)EnumFacing.DOWN, (Object)ImmutableList.of()).put((Object)EnumFacing.UP, (Object)ImmutableList.of()).put((Object)EnumFacing.EAST, (Object)ImmutableList.of()).put((Object)EnumFacing.WEST, (Object)ImmutableList.of()).put((Object)EnumFacing.NORTH, (Object)ImmutableList.of()).put((Object)EnumFacing.SOUTH, (Object)ImmutableList.of()).build();
    }
}
