// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.gui.FontRenderer;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.items.tools.Dislocator;
import com.brandon3055.draconicevolution.items.tools.DislocatorAdvanced;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.ModelUtils;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorPedestal;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileDislocatorPedestal extends TESRBase<TileDislocatorPedestal>
{
    public static List<BakedQuad> modelQuads;
    
    public void render(final TileDislocatorPedestal te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (RenderTileDislocatorPedestal.modelQuads == null) {
            RenderTileDislocatorPedestal.modelQuads = Minecraft.func_71410_x().func_175602_ab().func_184389_a(DEFeatures.dislocatorPedestal.func_176223_P()).func_188616_a(DEFeatures.dislocatorPedestal.func_176223_P(), (EnumFacing)null, 0L);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y, z + 0.5);
        if (!te.func_70301_a(0).func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
            this.drawNameString(te.func_70301_a(0), 0.0f, te, partialTicks);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179114_b(-te.rotation.value * 22.5f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(-0.5, 0.0, -0.5);
        TextureUtils.bindBlockTexture();
        ModelUtils.renderQuads((List)RenderTileDislocatorPedestal.modelQuads);
        if (!te.func_70301_a(0).func_190926_b()) {
            GlStateManager.func_179137_b(0.5, 0.79, 0.52);
            GlStateManager.func_179114_b(-67.5f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            this.renderItem(te.func_70301_a(0));
        }
        GlStateManager.func_179121_F();
    }
    
    private void drawNameString(final ItemStack item, final float rotation, final TileDislocatorPedestal te, final float f) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        final RayTraceResult mop = player.func_174822_a(10.0, f);
        final boolean isCursorOver = mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK && mop.func_178782_a().equals((Object)te.func_174877_v());
        final boolean isSneaking = player.func_70093_af();
        if (!isCursorOver && isSneaking != DEConfig.invertDPDSB) {
            return;
        }
        String s = item.func_82837_s() ? item.func_82833_r() : "";
        if (item.func_77973_b() instanceof DislocatorAdvanced) {
            final Teleporter.TeleportLocation location = ((Dislocator)item.func_77973_b()).getLocation(item, te.func_145831_w());
            if (location != null) {
                s = location.getName();
            }
        }
        if (s.isEmpty()) {
            return;
        }
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final Tessellator tess = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(0.02f, 0.02f, 0.02f);
        GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, -55.0f, 0.0f);
        final double xDiff = player.field_70165_t - (te.func_174877_v().func_177958_n() + 0.5);
        final double yDiff = player.field_70163_u + player.eyeHeight - (te.func_174877_v().func_177956_o() + 0.5);
        final double zDiff = player.field_70161_v - (te.func_174877_v().func_177952_p() + 0.5);
        final double yawAngle = Math.toDegrees(Math.atan2(zDiff, xDiff));
        final double pitchAngle = Math.toDegrees(Math.atan2(yDiff, Utils.getDistanceAtoB(player.field_70165_t, player.field_70163_u, player.field_70161_v, te.func_174877_v().func_177958_n() + 0.5, te.func_174877_v().func_177956_o() + 0.5, te.func_174877_v().func_177952_p() + 0.5)));
        GlStateManager.func_179114_b((float)yawAngle + 90.0f - rotation, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)(-pitchAngle), 1.0f, 0.0f, 0.0f);
        final int xmin = -1 - fontRenderer.func_78256_a(s) / 2;
        final int xmax = 1 + fontRenderer.func_78256_a(s) / 2;
        final int ymin = -1;
        final int ymax = fontRenderer.field_78288_b;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.5f);
        GlStateManager.func_179090_x();
        final BufferBuilder buffer = tess.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)xmin, (double)ymax, 0.0).func_187315_a((double)(xmin / 64), 1.0).func_181675_d();
        buffer.func_181662_b((double)xmax, (double)ymax, 0.0).func_187315_a((double)(xmax / 64), 1.0).func_181675_d();
        buffer.func_181662_b((double)xmax, (double)ymin, 0.0).func_187315_a((double)(xmax / 64), 0.75).func_181675_d();
        buffer.func_181662_b((double)xmin, (double)ymin, 0.0).func_187315_a((double)(xmin / 64), 0.75).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GlStateManager.func_179137_b(0.0, 0.0, -0.1);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179140_f();
        fontRenderer.func_78276_b(s, -fontRenderer.func_78256_a(s) / 2, 0, 16777215);
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderTileDislocatorPedestal.modelQuads = null;
    }
}
