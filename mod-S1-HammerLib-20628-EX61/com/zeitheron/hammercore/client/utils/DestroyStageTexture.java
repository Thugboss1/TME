// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public class DestroyStageTexture
{
    private static final ResourceLocation[] DESTROY_STAGES_SPRITED;
    private static final ResourceLocation[] DESTROY_STAGES;
    
    @Nullable
    public static ResourceLocation getByProgress(final float progress) {
        if (progress == 0.0f) {
            return null;
        }
        return DestroyStageTexture.DESTROY_STAGES[Math.round(progress * (DestroyStageTexture.DESTROY_STAGES.length - 1))];
    }
    
    @Nullable
    public static TextureAtlasSprite getAsSprite(final float progress) {
        if (progress == 0.0f) {
            return null;
        }
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(DestroyStageTexture.DESTROY_STAGES_SPRITED[Math.round(progress * (DestroyStageTexture.DESTROY_STAGES_SPRITED.length - 1))].toString());
    }
    
    static {
        DESTROY_STAGES_SPRITED = new ResourceLocation[] { new ResourceLocation("blocks/destroy_stage_0"), new ResourceLocation("blocks/destroy_stage_1"), new ResourceLocation("blocks/destroy_stage_2"), new ResourceLocation("blocks/destroy_stage_3"), new ResourceLocation("blocks/destroy_stage_4"), new ResourceLocation("blocks/destroy_stage_5"), new ResourceLocation("blocks/destroy_stage_6"), new ResourceLocation("blocks/destroy_stage_7"), new ResourceLocation("blocks/destroy_stage_8"), new ResourceLocation("blocks/destroy_stage_9") };
        DESTROY_STAGES = new ResourceLocation[] { new ResourceLocation("hammercore", "textures/models/destroy_stage_0.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_1.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_2.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_3.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_4.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_5.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_6.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_7.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_8.png"), new ResourceLocation("hammercore", "textures/models/destroy_stage_9.png") };
    }
}
