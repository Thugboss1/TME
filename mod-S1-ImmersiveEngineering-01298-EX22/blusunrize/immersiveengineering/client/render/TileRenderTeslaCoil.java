// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderTeslaCoil extends TileEntitySpecialRenderer<TileEntityTeslaCoil>
{
    public void render(final TileEntityTeslaCoil tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.isDummy() || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final Iterator<TileEntityTeslaCoil.LightningAnimation> animationIt = TileEntityTeslaCoil.effectMap.get((Object)tile.func_174877_v()).iterator();
        this.func_190053_a(true);
        final boolean wasLightingEnabled = GL11.glIsEnabled(2896);
        GlStateManager.func_179140_f();
        GlStateManager.func_179112_b(770, 771);
        while (animationIt.hasNext()) {
            final TileEntityTeslaCoil.LightningAnimation animation = animationIt.next();
            if (animation.shoudlRecalculateLightning()) {
                animation.createLightning(Utils.RAND);
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            final double tx = tile.func_174877_v().func_177958_n();
            final double ty = tile.func_174877_v().func_177956_o();
            final double tz = tile.func_174877_v().func_177952_p();
            final float curWidth = GL11.glGetFloat(2849);
            drawAnimation(animation, tx, ty, tz, new float[] { 0.3019608f, 0.2901961f, 0.59607846f, 0.75f }, 4.0f);
            drawAnimation(animation, tx, ty, tz, new float[] { 1.0f, 1.0f, 1.0f, 1.0f }, 1.0f);
            GL11.glLineWidth(curWidth);
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
        }
        if (wasLightingEnabled) {
            GlStateManager.func_179145_e();
        }
        else {
            GlStateManager.func_179140_f();
        }
        this.func_190053_a(false);
    }
    
    public static void drawAnimation(final TileEntityTeslaCoil.LightningAnimation animation, final double tileX, final double tileY, final double tileZ, final float[] rgba, final float lineWidth) {
        GlStateManager.func_179131_c(rgba[0], rgba[1], rgba[2], rgba[3]);
        GL11.glLineWidth(lineWidth);
        final Tessellator tes = ClientUtils.tes();
        final BufferBuilder worldrenderer = tes.func_178180_c();
        worldrenderer.func_181668_a(3, DefaultVertexFormats.field_181705_e);
        final List<Vec3d> subs = animation.subPoints;
        worldrenderer.func_181662_b(animation.startPos.field_72450_a - tileX, animation.startPos.field_72448_b - tileY, animation.startPos.field_72449_c - tileZ).func_181675_d();
        for (int i = 0; i < subs.size(); ++i) {
            worldrenderer.func_181662_b(subs.get(i).field_72450_a - tileX, subs.get(i).field_72448_b - tileY, subs.get(i).field_72449_c - tileZ).func_181675_d();
        }
        final Vec3d end = ((animation.targetEntity != null) ? animation.targetEntity.func_174791_d() : animation.targetPos).func_72441_c(-tileX, -tileY, -tileZ);
        worldrenderer.func_181662_b(end.field_72450_a, end.field_72448_b, end.field_72449_c).func_181675_d();
        tes.func_78381_a();
    }
}
