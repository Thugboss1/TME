// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.render.shader.ShaderProgram;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelSkeletonHead;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemEnderEnergyManipulator implements IItemRenderer
{
    private final ModelSkeletonHead skeletonHead;
    private static final ResourceLocation WITHER_SKELETON_TEXTURES;
    private static ShaderProgram shaderProgram;
    
    public RenderItemEnderEnergyManipulator() {
        this.skeletonHead = new ModelSkeletonHead(0, 0, 64, 32);
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public void renderItem(final ItemStack item, final ItemCameraTransforms.TransformType transformType) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        if (transformType == ItemCameraTransforms.TransformType.FIXED) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        this.renderSkull();
        if (DEShaders.useShaders()) {
            if (RenderItemEnderEnergyManipulator.shaderProgram == null) {
                (RenderItemEnderEnergyManipulator.shaderProgram = new ShaderProgram()).attachShader(DEShaders.reactorShield);
            }
            RenderItemEnderEnergyManipulator.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + mc.func_184121_ak()) / -100.0f);
                cache.glUniform1F("intensity", 0.09f);
            });
            this.renderSkull();
            RenderItemEnderEnergyManipulator.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + mc.func_184121_ak()) / 100.0f);
                cache.glUniform1F("intensity", 0.02f);
            });
            this.renderSkull();
            RenderItemEnderEnergyManipulator.shaderProgram.releaseShader();
        }
        GlStateManager.func_179121_F();
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_ITEM;
    }
    
    private void renderSkull() {
        GlStateManager.func_179094_E();
        ResourceHelperDE.bindTexture(RenderItemEnderEnergyManipulator.WITHER_SKELETON_TEXTURES);
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
        GlStateManager.func_179137_b(0.0, 0.25, 0.0);
        this.skeletonHead.func_78088_a((Entity)null, 0.0f, 0.0f, 0.0f, 180.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }
    
    static {
        WITHER_SKELETON_TEXTURES = new ResourceLocation("textures/entity/skeleton/wither_skeleton.png");
    }
}
