// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.renderer.OpenGlHelper;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelSpinningCubes extends ModelBase
{
    final ModelRenderer spinningCube;
    
    public ModelSpinningCubes() {
        (this.spinningCube = new ModelRenderer((ModelBase)this, 42, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 1);
        this.spinningCube.func_78793_a(0.0f, 0.0f, 0.0f);
        this.spinningCube.func_78787_b(64, 64);
    }
    
    public void renderSpinningCubes(final int cubes, final int repeat, final int origRepeat) {
        GlStateManager.func_179090_x();
        final float modifier = 6.0f;
        final float rotationModifier = 0.2f;
        final float radiusBase = 0.35f;
        final float radiusMod = 0.05f;
        final double ticks = ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks - 1.3 * (origRepeat - repeat);
        final float offsetPerCube = (float)(360 / cubes);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(-0.025f, 0.85f, -0.025f);
        for (int i = 0; i < cubes; ++i) {
            final float offset = offsetPerCube * i;
            final float deg = (float)(int)(ticks / 0.20000000298023224 % 360.0 + offset);
            final float rad = deg * 3.1415927f / 180.0f;
            final float radiusX = (float)(0.3499999940395355 + 0.05000000074505806 * Math.sin(ticks / 6.0));
            final float radiusZ = (float)(0.3499999940395355 + 0.05000000074505806 * Math.cos(ticks / 6.0));
            final float x = (float)(radiusX * Math.cos(rad));
            final float z = (float)(radiusZ * Math.sin(rad));
            final float y = (float)Math.cos((ticks + 50 * i) / 5.0) / 10.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(x, y, z);
            final float xRotate = (float)Math.sin(ticks * 0.20000000298023224) / 2.0f;
            final float yRotate = (float)Math.max(0.6000000238418579, Math.sin(ticks * 0.10000000149011612) / 2.0 + 0.5);
            final float zRotate = (float)Math.cos(ticks * 0.20000000298023224) / 2.0f;
            GlStateManager.func_179114_b(deg, xRotate, yRotate, zRotate);
            if (repeat < origRepeat) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, repeat / (float)origRepeat * 0.4f);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                GlStateManager.func_179118_c();
            }
            else {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            this.spinningCube.func_78785_a(0.0625f);
            if (repeat < origRepeat) {
                GlStateManager.func_179084_k();
                GlStateManager.func_179141_d();
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179098_w();
        if (repeat != 0) {
            this.renderSpinningCubes(cubes, repeat - 1, origRepeat);
        }
    }
}
