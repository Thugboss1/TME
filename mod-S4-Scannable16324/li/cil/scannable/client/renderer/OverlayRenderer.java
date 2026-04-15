// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.renderer;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import li.cil.scannable.common.init.Items;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.util.ResourceLocation;

public enum OverlayRenderer
{
    INSTANCE;
    
    private static final ResourceLocation PROGRESS;
    
    @SubscribeEvent
    public void onOverlayRender(final RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        final ItemStack stack = player.func_184607_cu();
        if (stack.func_190926_b()) {
            return;
        }
        if (!Items.isScanner(stack)) {
            return;
        }
        final int total = stack.func_77988_m();
        final int remaining = player.func_184605_cv();
        final float progress = MathHelper.func_76131_a(1.0f - (remaining - event.getPartialTicks()) / total, 0.0f, 1.0f);
        final ScaledResolution resolution = event.getResolution();
        final int screenWidth = resolution.func_78326_a();
        final int screenHeight = resolution.func_78328_b();
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(0.66f, 0.8f, 0.93f, 0.66f);
        mc.func_110434_K().func_110577_a(OverlayRenderer.PROGRESS);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(4, DefaultVertexFormats.field_181707_g);
        final int width = 64;
        final int height = 64;
        final int midX = screenWidth / 2;
        final int midY = screenHeight / 2;
        final int left = midX - 32;
        final int right = midX + 32;
        final int top = midY - 32;
        final int bottom = midY + 32;
        final float angle = (float)(progress * 3.141592653589793 * 2.0);
        final float tx = MathHelper.func_76126_a(angle);
        final float ty = MathHelper.func_76134_b(angle);
        buffer.func_181662_b((double)midX, (double)top, 0.0).func_187315_a(0.5, 1.0).func_181675_d();
        if (progress < 0.125) {
            buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
            final float x = tx / ty * 0.5f;
            buffer.func_181662_b((double)(midX + x * 64.0f), (double)top, 0.0).func_187315_a(0.5 + x, 1.0).func_181675_d();
        }
        else {
            buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
            buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            buffer.func_181662_b((double)right, (double)top, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
            if (progress < 0.375) {
                buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                final float y = Math.abs(ty / tx - 1.0f) * 0.5f;
                buffer.func_181662_b((double)right, (double)(top + y * 64.0f), 0.0).func_187315_a(1.0, (double)(1.0f - y)).func_181675_d();
            }
            else {
                buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
                buffer.func_181662_b((double)right, (double)bottom, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
                if (progress < 0.625) {
                    buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                    final float x = Math.abs(tx / ty - 1.0f) * 0.5f;
                    buffer.func_181662_b((double)(left + x * 64.0f), (double)bottom, 0.0).func_187315_a((double)x, 0.0).func_181675_d();
                }
                else {
                    buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                    buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
                    buffer.func_181662_b((double)left, (double)bottom, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
                    if (progress < 0.875) {
                        buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                        final float y = (ty / tx + 1.0f) * 0.5f;
                        buffer.func_181662_b((double)left, (double)(top + y * 64.0f), 0.0).func_187315_a(0.0, (double)(1.0f - y)).func_181675_d();
                    }
                    else {
                        buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
                        buffer.func_181662_b((double)left, (double)top, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
                        if (progress < 1.0f) {
                            buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                            final float x = Math.abs(tx / ty) * 0.5f;
                            buffer.func_181662_b((double)(midX - x * 64.0f), (double)top, 0.0).func_187315_a(0.5 - x, 1.0).func_181675_d();
                        }
                        else {
                            buffer.func_181662_b((double)midX, (double)midY, 0.0).func_187315_a(0.5, 0.5).func_181675_d();
                            buffer.func_181662_b((double)midX, (double)top, 0.0).func_187315_a(0.5, 1.0).func_181675_d();
                        }
                    }
                }
            }
        }
        tessellator.func_78381_a();
        mc.field_71466_p.func_175065_a(I18n.func_135052_a("gui.scannable.scanner.progress", new Object[] { MathHelper.func_76141_d(progress * 100.0f) }), (float)(right + 12), (float)(midY - mc.field_71466_p.field_78288_b / 2), -861221650, true);
        GlStateManager.func_179144_i(0);
    }
    
    static {
        PROGRESS = new ResourceLocation("scannable", "textures/gui/overlay/scanner_progress.png");
    }
}
