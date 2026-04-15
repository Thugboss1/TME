// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import thaumcraft.common.lib.utils.EntityUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import thaumcraft.common.items.tools.ItemThaumometer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.common.tile.TileAltar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderAltar extends TileEntitySpecialRenderer<TileAltar>
{
    protected boolean hasThaumometer(final Entity e) {
        if (e instanceof EntityLivingBase) {
            ItemStack held = ((EntityLivingBase)e).func_184614_ca();
            if (held.func_77973_b() instanceof ItemThaumometer) {
                return true;
            }
            held = ((EntityLivingBase)e).func_184592_cb();
            if (held.func_77973_b() instanceof ItemThaumometer) {
                return true;
            }
        }
        return false;
    }
    
    public void render(final TileAltar te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        Entity rv = Minecraft.func_71410_x().func_175606_aa();
        if (rv == null) {
            rv = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        if (te.isOpen() || EntityUtils.hasRevealer(rv) || this.hasThaumometer(rv)) {
            final int open = te.isOpen() ? Math.min(280 - te.getOpenTicks(), 100) : 0;
            final double jitter = (!te.isOpen() || te.getOpenTicks() > 180) ? 0.0 : (Math.sin(rv.field_70173_aa + partialTicks) / 4.0 * Math.min(180 - te.getOpenTicks(), 100) / 100.0);
            final double scaleX = (int)Math.min(30.0, open + partialTicks) / 30.0 + 0.1 + jitter;
            final double scaleY = (int)Math.min(5.0, open + partialTicks) / 5.0 + 0.075 + jitter;
            this.func_147499_a(TATextures.ELDRITCH_PORTAL);
            GlStateManager.func_179094_E();
            GlStateManager.func_179140_f();
            GlStateManager.func_179137_b(x + 0.5, y + 1.5, z + 0.5);
            GlStateManager.func_179114_b(-Minecraft.func_71410_x().func_175598_ae().field_78735_i, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final Tessellator t = Tessellator.func_178181_a();
            final BufferBuilder buffer = t.func_178180_c();
            final float ticks = rv.field_70173_aa % 16 / 16.0f;
            buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            buffer.func_181662_b(scaleX, -scaleY, 0.0).func_187315_a((double)ticks, 1.0).func_181675_d();
            buffer.func_181662_b(-scaleX, -scaleY, 0.0).func_187315_a(ticks + 0.0625, 1.0).func_181675_d();
            buffer.func_181662_b(-scaleX, scaleY, 0.0).func_187315_a(ticks + 0.0625, 0.0).func_181675_d();
            buffer.func_181662_b(scaleX, scaleY, 0.0).func_187315_a((double)ticks, 0.0).func_181675_d();
            t.func_78381_a();
            GlStateManager.func_179084_k();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
        }
    }
}
