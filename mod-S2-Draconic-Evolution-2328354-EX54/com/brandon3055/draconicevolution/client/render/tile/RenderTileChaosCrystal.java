// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.vec.Matrix4;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileChaosCrystal extends TESRBase<TileChaosCrystal>
{
    private CCModel model;
    
    public RenderTileChaosCrystal() {
        final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/chaos_crystal.obj"));
        this.model = CCModel.combine((Collection)map.values());
    }
    
    public void render(final TileChaosCrystal te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final CCRenderState ccrs = CCRenderState.instance();
        ResourceHelperDE.bindTexture("textures/models/chaos_crystal.png");
        ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
        final Matrix4 mat = RenderUtils.getMatrix(new Vector3(x + 0.5, y + 0.5, z + 0.5), new Rotation((double)((ClientEventHandler.elapsedTicks + partialTicks) / 40.0f), 0.0, 1.0, 0.0), -1.0);
        this.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
        ccrs.draw();
        if (!te.guardianDefeated.value) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, -4.5, 0.0);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            ResourceHelperDE.bindTexture(ResourceHelperDE.getResourceRAW("textures/entity/beacon_beam.png"));
            GlStateManager.func_187403_b(3553, 10242, 10497.0f);
            GlStateManager.func_187403_b(3553, 10243, 10497.0f);
            GlStateManager.func_179140_f();
            GlStateManager.func_179129_p();
            OpenGlHelper.func_148821_a(770, 1, 1, 0);
            final float f2 = ClientEventHandler.elapsedTicks + partialTicks;
            final float f3 = -f2 * 0.2f - MathHelper.func_76141_d(-f2 * 0.1f);
            GlStateManager.func_179147_l();
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            GlStateManager.func_179132_a(false);
            final double size = 0.699999988079071;
            final double d30 = 0.2 - size;
            final double d31 = 0.2 - size;
            final double d32 = 0.8 + size;
            final double d33 = 0.2 - size;
            final double d34 = 0.2 - size;
            final double d35 = 0.8 + size;
            final double d36 = 0.8 + size;
            final double d37 = 0.8 + size;
            final double d38 = 10.0;
            final double d39 = 0.0;
            final double d40 = 1.0;
            final double d41 = -1.0f + f3;
            final double d42 = d38 + d41;
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b(x + d30, y + d38, z + d31).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d30, y, z + d31).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d32, y, z + d33).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d32, y + d38, z + d33).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d36, y + d38, z + d37).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d36, y, z + d37).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d34, y, z + d35).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d34, y + d38, z + d35).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d32, y + d38, z + d33).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d32, y, z + d33).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d36, y, z + d37).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d36, y + d38, z + d37).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d34, y + d38, z + d35).func_187315_a(d40, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d34, y, z + d35).func_187315_a(d40, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d30, y, z + d31).func_187315_a(d39, d41).func_181669_b(200, 0, 0, 62).func_181675_d();
            buffer.func_181662_b(x + d30, y + d38, z + d31).func_187315_a(d39, d42).func_181669_b(200, 0, 0, 62).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179145_e();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179121_F();
        }
    }
}
