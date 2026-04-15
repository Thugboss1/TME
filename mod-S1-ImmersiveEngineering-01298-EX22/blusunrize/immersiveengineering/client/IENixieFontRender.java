// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.FontRenderer;

public class IENixieFontRender extends FontRenderer
{
    ResourceLocation tubeOverlay;
    public float c_red;
    public float c_green;
    public float c_blue;
    public float c_alpha;
    public boolean drawTube;
    
    public IENixieFontRender() {
        super(ClientUtils.mc().field_71474_y, new ResourceLocation("immersiveengineering:textures/misc/nixie_ascii.png"), ClientUtils.mc().field_71446_o, false);
        this.tubeOverlay = new ResourceLocation("immersiveengineering:textures/misc/nixie_tube.png");
        this.drawTube = true;
        if (Minecraft.func_71410_x().field_71474_y.field_74363_ab != null) {
            this.func_78264_a(ClientUtils.mc().func_135016_M().func_135042_a());
            this.func_78275_b(ClientUtils.mc().func_135016_M().func_135044_b());
        }
        ((IReloadableResourceManager)ClientUtils.mc().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this);
        this.field_78288_b = 12;
    }
    
    public int func_175065_a(final String s, final float x, final float y, final int colour, boolean shadow) {
        shadow = false;
        return super.func_175065_a(s, x, y, colour, shadow);
    }
    
    public int func_78263_a(final char ic) {
        if (ic == '§') {
            return -1;
        }
        if (ic == ' ') {
            return 4;
        }
        final int i = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8£\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1ªº¿®¬½¼¡«»\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261±\u2265\u2264\u2320\u2321\u00f7\u2248°\u2219·\u221a\u207f²\u25a0\u0000".indexOf(ic);
        if (ic > '\0' && i != -1 && !this.func_82883_a()) {
            return 10;
        }
        if (this.field_78287_e[ic] != 0) {
            return 6;
        }
        return 0;
    }
    
    protected void setColor(final float r, final float g, final float b, final float a) {
        GlStateManager.func_179131_c(this.c_red = r, this.c_green = g, this.c_blue = b, this.c_alpha = a);
    }
    
    protected float func_78266_a(final int ic, final boolean italic) {
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE);
        this.bindTexture(this.field_111273_g);
        final float italicOffset = italic ? 1.0f : 0.0f;
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder bb = tes.func_178180_c();
        this.drawBackground(bb, tes, italicOffset);
        super.func_78266_a(ic, italic);
        GlStateManager.func_179131_c(this.c_red * 0.875f, this.c_green * 0.875f, this.c_blue * 0.875f, this.c_alpha * 0.375f);
        this.field_78295_j -= 0.5f;
        this.field_78296_k -= 0.5f;
        super.func_78266_a(ic, italic);
        ++this.field_78295_j;
        ++this.field_78296_k;
        super.func_78266_a(ic, italic);
        this.field_78295_j -= 0.5f;
        this.field_78296_k -= 0.5f;
        if (this.drawTube) {
            this.drawTube(bb, tes, italicOffset);
        }
        GlStateManager.func_179131_c(this.c_red, this.c_green, this.c_blue, this.c_alpha);
        return 10.0f;
    }
    
    private void drawBackground(final BufferBuilder bb, final Tessellator tes, final float italicOffset) {
        bb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bb.func_181662_b((double)(this.field_78295_j + italicOffset), (double)this.field_78296_k, 0.0).func_187315_a(0.0, 0.125).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j - italicOffset), (double)(this.field_78296_k + 7.99f), 0.0).func_187315_a(0.0, 0.1873999983072281).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j + 9.0f - 1.0f - italicOffset), (double)(this.field_78296_k + 7.99f), 0.0).func_187315_a(0.0625, 0.1873999983072281).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j + 9.0f - 1.0f + italicOffset), (double)this.field_78296_k, 0.0).func_187315_a(0.0625, 0.125).func_181675_d();
        tes.func_78381_a();
    }
    
    private void drawTube(final BufferBuilder bb, final Tessellator tes, final float italicOffset) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.c_alpha);
        this.bindTexture(this.tubeOverlay);
        bb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bb.func_181662_b((double)(this.field_78295_j - 1.0f + italicOffset), (double)(this.field_78296_k - 3.0f), 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j - 1.0f - italicOffset), (double)(this.field_78296_k + 10.99f), 0.0).func_187315_a(0.0, 0.8740000128746033).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j + 9.0f - italicOffset), (double)(this.field_78296_k + 10.99f), 0.0).func_187315_a(0.625, 0.8740000128746033).func_181675_d();
        bb.func_181662_b((double)(this.field_78295_j + 9.0f + italicOffset), (double)(this.field_78296_k - 3.0f), 0.0).func_187315_a(0.625, 0.0).func_181675_d();
        tes.func_78381_a();
    }
    
    protected float func_78277_a(final char ic, final boolean italic) {
        GlStateManager.func_179147_l();
        OpenGlHelper.func_148821_a(770, 771, 0, 1);
        this.bindTexture(this.field_111273_g);
        final float italicOffset = italic ? 1.0f : 0.0f;
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder bb = tes.func_178180_c();
        this.drawBackground(bb, tes, italicOffset);
        super.func_78277_a(ic, italic);
        GlStateManager.func_179131_c(this.c_red * 0.875f, this.c_green * 0.875f, this.c_blue * 0.875f, this.c_alpha * 0.375f);
        this.field_78295_j -= 0.5f;
        this.field_78296_k -= 0.5f;
        super.func_78277_a(ic, italic);
        ++this.field_78295_j;
        ++this.field_78296_k;
        super.func_78277_a(ic, italic);
        this.field_78295_j -= 0.5f;
        this.field_78296_k -= 0.5f;
        if (this.drawTube) {
            this.drawTube(bb, tes, italicOffset);
        }
        GlStateManager.func_179131_c(this.c_red, this.c_green, this.c_blue, this.c_alpha);
        return 6.0f;
    }
    
    public void setDrawTubeFlag(final boolean flag) {
        this.drawTube = flag;
    }
}
