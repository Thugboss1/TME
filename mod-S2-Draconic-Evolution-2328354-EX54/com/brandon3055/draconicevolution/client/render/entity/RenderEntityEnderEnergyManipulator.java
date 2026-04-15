// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import codechicken.lib.render.shader.ShaderProgram;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.entity.EntityEnderEnergyManipulator;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityEnderEnergyManipulator extends Render<EntityEnderEnergyManipulator>
{
    private static ItemStack stack;
    private static ShaderProgram shaderProgram;
    
    public RenderEntityEnderEnergyManipulator(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityEnderEnergyManipulator entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y + Math.cos((ClientEventHandler.elapsedTicks + partialTicks) / 20.0) * 0.1, z);
        GlStateManager.func_179114_b(ClientEventHandler.elapsedTicks + partialTicks, 0.0f, 1.0f, 0.0f);
        mc.func_175599_af().func_181564_a(RenderEntityEnderEnergyManipulator.stack, ItemCameraTransforms.TransformType.FIXED);
        if (DEShaders.useShaders()) {
            if (RenderEntityEnderEnergyManipulator.shaderProgram == null) {
                (RenderEntityEnderEnergyManipulator.shaderProgram = new ShaderProgram()).attachShader(DEShaders.reactorShield);
            }
            RenderEntityEnderEnergyManipulator.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + mc.func_184121_ak()) / -100.0f);
                cache.glUniform1F("intensity", 0.09f);
            });
            mc.func_175599_af().func_181564_a(RenderEntityEnderEnergyManipulator.stack, ItemCameraTransforms.TransformType.FIXED);
            RenderEntityEnderEnergyManipulator.shaderProgram.useShader(cache -> {
                cache.glUniform1F("time", (ClientEventHandler.elapsedTicks + mc.func_184121_ak()) / 100.0f);
                cache.glUniform1F("intensity", 0.02f);
            });
            mc.func_175599_af().func_181564_a(RenderEntityEnderEnergyManipulator.stack, ItemCameraTransforms.TransformType.FIXED);
            RenderEntityEnderEnergyManipulator.shaderProgram.releaseShader();
        }
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityEnderEnergyManipulator entity) {
        return ResourceHelperDE.getResource("textures/items/components/dragon_heart.png");
    }
    
    static {
        RenderEntityEnderEnergyManipulator.stack = new ItemStack(Items.field_151144_bL, 1, 1);
    }
}
