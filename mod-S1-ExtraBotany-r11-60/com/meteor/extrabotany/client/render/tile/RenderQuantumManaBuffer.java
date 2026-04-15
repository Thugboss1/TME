// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.client.model.ModelQuantumManaBuffer;
import com.meteor.extrabotany.common.block.tile.TileQuantumManaBuffer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderQuantumManaBuffer extends TileEntitySpecialRenderer<TileQuantumManaBuffer>
{
    private static final ModelQuantumManaBuffer model;
    private static final ResourceLocation texture;
    
    public void render(@Nonnull final TileQuantumManaBuffer spreader, final double d0, final double d1, final double d2, final float ticks, final int digProgress, final float unused) {
        if (!spreader.func_145831_w().func_175668_a(spreader.func_174877_v(), false) || spreader.func_145831_w().func_180495_p(spreader.func_174877_v()).func_177230_c() != ModBlocks.quantummanabuffer) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
        final ResourceLocation r = RenderQuantumManaBuffer.texture;
        Minecraft.func_71410_x().field_71446_o.func_110577_a(r);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        RenderQuantumManaBuffer.model.render();
        RenderQuantumManaBuffer.model.renderMana();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179121_F();
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    static {
        model = new ModelQuantumManaBuffer();
        texture = new ResourceLocation("extrabotany:textures/model/quantummanabuffer.png");
    }
}
