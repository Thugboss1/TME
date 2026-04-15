// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import java.awt.Color;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.GLAllocation;
import java.nio.FloatBuffer;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileStarfield;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileStarfield extends TileEntitySpecialRenderer<TileStarfield>
{
    private static final ResourceLocation END_SKY_TEXTURE;
    private static final ResourceLocation END_PORTAL_TEXTURE;
    private static final Random RANDOM;
    private static final FloatBuffer MODELVIEW;
    private static final FloatBuffer PROJECTION;
    private FloatBuffer buffer;
    
    public RenderTileStarfield() {
        this.buffer = GLAllocation.func_74529_h(16);
    }
    
    public void render(@Nonnull final TileStarfield starfield, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float unused) {
        GlStateManager.func_179140_f();
        RenderTileStarfield.RANDOM.setSeed(31100L);
        GlStateManager.func_179111_a(2982, RenderTileStarfield.MODELVIEW);
        GlStateManager.func_179111_a(2983, RenderTileStarfield.PROJECTION);
        final double d0 = x * x + y * y + z * z;
        final int i = this.getPasses(d0);
        final float f = this.getOffset();
        boolean flag = false;
        for (int j = 0; j < i; ++j) {
            GlStateManager.func_179094_E();
            float f2 = 2.0f / (18 - j);
            if (j == 0) {
                this.func_147499_a(RenderTileStarfield.END_SKY_TEXTURE);
                f2 = 0.15f;
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            }
            if (j >= 1) {
                this.func_147499_a(RenderTileStarfield.END_PORTAL_TEXTURE);
                flag = true;
                Minecraft.func_71410_x().field_71460_t.func_191514_d(true);
            }
            if (j == 1) {
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
            }
            GlStateManager.func_179149_a(GlStateManager.TexGen.S, 9216);
            GlStateManager.func_179149_a(GlStateManager.TexGen.T, 9216);
            GlStateManager.func_179149_a(GlStateManager.TexGen.R, 9216);
            GlStateManager.func_179105_a(GlStateManager.TexGen.S, 9474, this.getBuffer(1.0f, 0.0f, 0.0f, 0.0f));
            GlStateManager.func_179105_a(GlStateManager.TexGen.T, 9474, this.getBuffer(0.0f, 1.0f, 0.0f, 0.0f));
            GlStateManager.func_179105_a(GlStateManager.TexGen.R, 9474, this.getBuffer(0.0f, 0.0f, 1.0f, 0.0f));
            GlStateManager.func_179087_a(GlStateManager.TexGen.S);
            GlStateManager.func_179087_a(GlStateManager.TexGen.T);
            GlStateManager.func_179087_a(GlStateManager.TexGen.R);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179096_D();
            GlStateManager.func_179109_b(0.5f, 0.5f, 0.0f);
            GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
            final float f3 = (float)(j + 1);
            GlStateManager.func_179109_b(17.0f / f3, (2.0f + f3 / 1.5f) * (Minecraft.func_71386_F() % 800000.0f / 800000.0f), 0.0f);
            GlStateManager.func_179114_b((f3 * f3 * 4321.0f + f3 * 9.0f) * 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179152_a(4.5f - f3 / 4.0f, 4.5f - f3 / 4.0f, 1.0f);
            GlStateManager.func_179110_a(RenderTileStarfield.PROJECTION);
            GlStateManager.func_179110_a(RenderTileStarfield.MODELVIEW);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder BufferBuilder = tessellator.func_178180_c();
            BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            float f4 = (RenderTileStarfield.RANDOM.nextFloat() * 0.5f + 0.1f) * f2;
            float f5 = (RenderTileStarfield.RANDOM.nextFloat() * 0.5f + 0.4f) * f2;
            float f6 = (RenderTileStarfield.RANDOM.nextFloat() * 0.5f + 0.5f) * f2;
            final Color color = Color.getHSBColor(Minecraft.func_71386_F() / 20.0f % 360.0f / 360.0f, 1.0f, 1.0f);
            f4 = color.getRed() / 255.0f;
            f5 = color.getGreen() / 255.0f;
            f6 = color.getBlue() / 255.0f;
            f4 *= f2;
            f5 *= f2;
            f6 *= f2;
            BufferBuilder.func_181662_b(x, y + f, z + 1.0).func_181666_a(f4, f5, f6, 1.0f).func_181675_d();
            BufferBuilder.func_181662_b(x + 1.0, y + f, z + 1.0).func_181666_a(f4, f5, f6, 1.0f).func_181675_d();
            BufferBuilder.func_181662_b(x + 1.0, y + f, z).func_181666_a(f4, f5, f6, 1.0f).func_181675_d();
            BufferBuilder.func_181662_b(x, y + f, z).func_181666_a(f4, f5, f6, 1.0f).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
            this.func_147499_a(RenderTileStarfield.END_SKY_TEXTURE);
        }
        GlStateManager.func_179084_k();
        GlStateManager.func_179100_b(GlStateManager.TexGen.S);
        GlStateManager.func_179100_b(GlStateManager.TexGen.T);
        GlStateManager.func_179100_b(GlStateManager.TexGen.R);
        GlStateManager.func_179145_e();
        if (flag) {
            Minecraft.func_71410_x().field_71460_t.func_191514_d(false);
        }
    }
    
    private int getPasses(final double p_191286_1_) {
        int i;
        if (p_191286_1_ > 36864.0) {
            i = 1;
        }
        else if (p_191286_1_ > 25600.0) {
            i = 3;
        }
        else if (p_191286_1_ > 16384.0) {
            i = 5;
        }
        else if (p_191286_1_ > 9216.0) {
            i = 7;
        }
        else if (p_191286_1_ > 4096.0) {
            i = 9;
        }
        else if (p_191286_1_ > 1024.0) {
            i = 11;
        }
        else if (p_191286_1_ > 576.0) {
            i = 13;
        }
        else if (p_191286_1_ > 256.0) {
            i = 14;
        }
        else {
            i = 15;
        }
        return i;
    }
    
    private float getOffset() {
        return 0.24f;
    }
    
    private FloatBuffer getBuffer(final float p_147525_1_, final float p_147525_2_, final float p_147525_3_, final float p_147525_4_) {
        this.buffer.clear();
        this.buffer.put(p_147525_1_).put(p_147525_2_).put(p_147525_3_).put(p_147525_4_);
        this.buffer.flip();
        return this.buffer;
    }
    
    static {
        END_SKY_TEXTURE = new ResourceLocation("textures/environment/end_sky.png");
        END_PORTAL_TEXTURE = new ResourceLocation("textures/entity/end_portal.png");
        RANDOM = new Random(31100L);
        MODELVIEW = GLAllocation.func_74529_h(16);
        PROJECTION = GLAllocation.func_74529_h(16);
    }
}
