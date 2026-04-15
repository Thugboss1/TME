// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.world;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IRenderHandler;

public class SkyblockSkyRenderer extends IRenderHandler
{
    private static final ResourceLocation textureSkybox;
    private static final ResourceLocation textureRainbow;
    private static final ResourceLocation MOON_PHASES_TEXTURES;
    private static final ResourceLocation SUN_TEXTURES;
    private static final ResourceLocation[] planetTextures;
    
    public void render(final float partialTicks, final WorldClient world, final Minecraft mc) {
        final int glSkyList = mc.field_71438_f.field_72771_w;
        final VertexBuffer skyVBO = mc.field_71438_f.field_175012_t;
        GlStateManager.func_179090_x();
        final Vec3d vec3d = world.func_72833_a(mc.func_175606_aa(), partialTicks);
        float f = (float)vec3d.field_72450_a;
        float f2 = (float)vec3d.field_72448_b;
        float f3 = (float)vec3d.field_72449_c;
        float insideVoid = 0.0f;
        if (mc.field_71439_g.field_70163_u <= -2.0) {
            insideVoid = (float)Math.min(1.0, -(mc.field_71439_g.field_70163_u + 2.0) / 30.0);
        }
        f = Math.max(0.0f, f - insideVoid);
        f2 = Math.max(0.0f, f2 - insideVoid);
        f3 = Math.max(0.0f, f3 - insideVoid);
        GlStateManager.func_179124_c(f, f2, f3);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179127_m();
        GlStateManager.func_179124_c(f, f2, f3);
        if (OpenGlHelper.func_176075_f()) {
            skyVBO.func_177359_a();
            GlStateManager.func_187410_q(32884);
            GlStateManager.func_187420_d(3, 5126, 12, 0);
            skyVBO.func_177358_a(7);
            skyVBO.func_177361_b();
            GlStateManager.func_187429_p(32884);
        }
        else {
            GlStateManager.func_179148_o(glSkyList);
        }
        GlStateManager.func_179106_n();
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        RenderHelper.func_74518_a();
        final float[] afloat = world.field_73011_w.func_76560_a(world.func_72826_c(partialTicks), partialTicks);
        if (afloat != null) {
            GlStateManager.func_179090_x();
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b((MathHelper.func_76126_a(world.func_72929_e(partialTicks)) < 0.0f) ? 180.0f : 0.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
            final float f4 = afloat[0];
            final float f5 = afloat[1];
            final float f6 = afloat[2];
            BufferBuilder.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            BufferBuilder.func_181662_b(0.0, 100.0, 0.0).func_181666_a(f4, f5, f6, afloat[3] * (1.0f - insideVoid)).func_181675_d();
            for (int l = 0; l <= 16; ++l) {
                final float f7 = l * 6.2831855f / 16.0f;
                final float f8 = MathHelper.func_76126_a(f7);
                final float f9 = MathHelper.func_76134_b(f7);
                BufferBuilder.func_181662_b((double)(f8 * 120.0f), (double)(f9 * 120.0f), (double)(-f9 * 40.0f * afloat[3])).func_181666_a(afloat[0], afloat[1], afloat[2], 0.0f).func_181675_d();
            }
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
            GlStateManager.func_179103_j(7424);
        }
        GlStateManager.func_179098_w();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179094_E();
        float f10 = 1.0f - world.func_72867_j(partialTicks);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f10);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        float effCelAng;
        final float celAng = effCelAng = world.func_72826_c(partialTicks);
        if (celAng > 0.5) {
            effCelAng = 0.5f - (celAng - 0.5f);
        }
        float f11 = 20.0f;
        final float lowA = Math.max(0.0f, effCelAng - 0.3f) * f10;
        float a = Math.max(0.1f, lowA);
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a * 4.0f * (1.0f - insideVoid));
        GlStateManager.func_179114_b(90.0f, 0.5f, 0.5f, 0.0f);
        for (int p = 0; p < SkyblockSkyRenderer.planetTextures.length; ++p) {
            mc.field_71446_o.func_110577_a(SkyblockSkyRenderer.planetTextures[p]);
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
            tessellator.func_178180_c().func_181662_b((double)(-f11), 100.0, (double)(-f11)).func_187315_a(0.0, 0.0).func_181675_d();
            tessellator.func_178180_c().func_181662_b((double)f11, 100.0, (double)(-f11)).func_187315_a(1.0, 0.0).func_181675_d();
            tessellator.func_178180_c().func_181662_b((double)f11, 100.0, (double)f11).func_187315_a(1.0, 1.0).func_181675_d();
            tessellator.func_178180_c().func_181662_b((double)(-f11), 100.0, (double)f11).func_187315_a(0.0, 1.0).func_181675_d();
            tessellator.func_78381_a();
            switch (p) {
                case 0: {
                    GlStateManager.func_179114_b(70.0f, 1.0f, 0.0f, 0.0f);
                    f11 = 12.0f;
                    break;
                }
                case 1: {
                    GlStateManager.func_179114_b(120.0f, 0.0f, 0.0f, 1.0f);
                    f11 = 15.0f;
                    break;
                }
                case 2: {
                    GlStateManager.func_179114_b(80.0f, 1.0f, 0.0f, 1.0f);
                    f11 = 25.0f;
                    break;
                }
                case 3: {
                    GlStateManager.func_179114_b(100.0f, 0.0f, 0.0f, 1.0f);
                    f11 = 10.0f;
                    break;
                }
                case 4: {
                    GlStateManager.func_179114_b(-60.0f, 1.0f, 0.0f, 0.5f);
                    f11 = 40.0f;
                    break;
                }
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
        mc.field_71446_o.func_110577_a(SkyblockSkyRenderer.textureSkybox);
        f11 = 20.0f;
        a = lowA;
        GlStateManager.func_179094_E();
        GlStateManager.func_179120_a(770, 1, 1, 0);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(220.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        final int angles = 90;
        final float y = 2.0f;
        final float y2 = 0.0f;
        final float uPer = 0.0027777778f;
        final float anglePer = 360.0f / angles;
        double fuzzPer = 31.41592653589793 / angles;
        float rotSpeed = 1.0f;
        final float rotSpeedMod = 0.4f;
        for (int p2 = 0; p2 < 3; ++p2) {
            final float baseAngle = rotSpeed * rotSpeedMod * (ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks);
            GlStateManager.func_179114_b((ClientTickHandler.ticksInGame + ClientTickHandler.partialTicks) * 0.25f * rotSpeed * rotSpeedMod, 0.0f, 1.0f, 0.0f);
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
            for (int i = 0; i < angles; ++i) {
                int j = i;
                if (i % 2 == 0) {
                    --j;
                }
                final float ang = j * anglePer + baseAngle;
                final double xp = Math.cos(ang * 3.141592653589793 / 180.0) * f11;
                final double zp = Math.sin(ang * 3.141592653589793 / 180.0) * f11;
                final double yo = Math.sin(fuzzPer * j) * 1.0;
                final float ut = ang * uPer;
                if (i % 2 == 0) {
                    tessellator.func_178180_c().func_181662_b(xp, yo + y2 + y, zp).func_187315_a((double)ut, 1.0).func_181675_d();
                    tessellator.func_178180_c().func_181662_b(xp, yo + y2, zp).func_187315_a((double)ut, 0.0).func_181675_d();
                }
                else {
                    tessellator.func_178180_c().func_181662_b(xp, yo + y2, zp).func_187315_a((double)ut, 0.0).func_181675_d();
                    tessellator.func_178180_c().func_181662_b(xp, yo + y2 + y, zp).func_187315_a((double)ut, 1.0).func_181675_d();
                }
            }
            tessellator.func_78381_a();
            switch (p2) {
                case 0: {
                    GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179131_c(1.0f, 0.4f, 0.4f, a);
                    fuzzPer = 43.982297150257104 / angles;
                    rotSpeed = 0.2f;
                    break;
                }
                case 1: {
                    GlStateManager.func_179114_b(50.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179131_c(0.4f, 1.0f, 0.7f, a);
                    fuzzPer = 18.84955592153876 / angles;
                    rotSpeed = 2.0f;
                    break;
                }
            }
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        mc.field_71446_o.func_110577_a(SkyblockSkyRenderer.textureRainbow);
        f11 = 10.0f;
        float effCelAng2 = celAng;
        if (effCelAng2 > 0.25f) {
            effCelAng2 = 1.0f - effCelAng2;
        }
        effCelAng2 = 0.25f - Math.min(0.25f, effCelAng2);
        final long time = world.func_72820_D() + 1000L;
        final int day = (int)(time / 24000L);
        final Random rand = new Random(day * 255);
        final float angle1 = rand.nextFloat() * 360.0f;
        final float angle2 = rand.nextFloat() * 360.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, effCelAng2 * (1.0f - insideVoid));
        GlStateManager.func_179114_b(angle1, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(angle2, 0.0f, 0.0f, 1.0f);
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181707_g);
        for (int k = 0; k < angles; ++k) {
            int m = k;
            if (k % 2 == 0) {
                --m;
            }
            final float ang2 = m * anglePer;
            final double xp2 = Math.cos(ang2 * 3.141592653589793 / 180.0) * f11;
            final double zp2 = Math.sin(ang2 * 3.141592653589793 / 180.0) * f11;
            final double yo2 = 0.0;
            final float ut2 = ang2 * uPer;
            if (k % 2 == 0) {
                tessellator.func_178180_c().func_181662_b(xp2, yo2 + y2 + y, zp2).func_187315_a((double)ut2, 1.0).func_181675_d();
                tessellator.func_178180_c().func_181662_b(xp2, yo2 + y2, zp2).func_187315_a((double)ut2, 0.0).func_181675_d();
            }
            else {
                tessellator.func_178180_c().func_181662_b(xp2, yo2 + y2, zp2).func_187315_a((double)ut2, 0.0).func_181675_d();
                tessellator.func_178180_c().func_181662_b(xp2, yo2 + y2 + y, zp2).func_187315_a((double)ut2, 1.0).func_181675_d();
            }
        }
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f - insideVoid);
        GlStateManager.func_179120_a(770, 1, 1, 0);
        GlStateManager.func_179114_b(world.func_72826_c(partialTicks) * 360.0f, 1.0f, 0.0f, 0.0f);
        f11 = 60.0f;
        mc.field_71446_o.func_110577_a(SkyblockSkyRenderer.SUN_TEXTURES);
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        BufferBuilder.func_181662_b((double)(-f11), 100.0, (double)(-f11)).func_187315_a(0.0, 0.0).func_181675_d();
        BufferBuilder.func_181662_b((double)f11, 100.0, (double)(-f11)).func_187315_a(1.0, 0.0).func_181675_d();
        BufferBuilder.func_181662_b((double)f11, 100.0, (double)f11).func_187315_a(1.0, 1.0).func_181675_d();
        BufferBuilder.func_181662_b((double)(-f11), 100.0, (double)f11).func_187315_a(0.0, 1.0).func_181675_d();
        tessellator.func_78381_a();
        f11 = 60.0f;
        mc.field_71446_o.func_110577_a(SkyblockSkyRenderer.MOON_PHASES_TEXTURES);
        int k = world.func_72853_d();
        final int k2 = k % 4;
        final int i2 = k / 4 % 2;
        final float f12 = (k2 + 0) / 4.0f;
        final float f13 = (i2 + 0) / 2.0f;
        final float f14 = (k2 + 1) / 4.0f;
        final float f15 = (i2 + 1) / 2.0f;
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        BufferBuilder.func_181662_b((double)(-f11), -100.0, (double)f11).func_187315_a((double)f14, (double)f15).func_181675_d();
        BufferBuilder.func_181662_b((double)f11, -100.0, (double)f11).func_187315_a((double)f12, (double)f15).func_181675_d();
        BufferBuilder.func_181662_b((double)f11, -100.0, (double)(-f11)).func_187315_a((double)f12, (double)f13).func_181675_d();
        BufferBuilder.func_181662_b((double)(-f11), -100.0, (double)(-f11)).func_187315_a((double)f14, (double)f13).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179090_x();
        f10 *= Math.max(0.1f, effCelAng * 2.0f);
        this.renderStars(mc, f10, partialTicks);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179127_m();
        GlStateManager.func_179121_F();
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(true);
    }
    
    private void renderStars(final Minecraft mc, final float alpha, final float partialTicks) {
        final int starGLCallList = mc.field_71438_f.field_72772_v;
        final VertexBuffer starVBO = mc.field_71438_f.field_175013_s;
        final float t = (ClientTickHandler.ticksInGame + partialTicks + 2000.0f) * 0.005f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t * 3.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179131_c(0.5f, 1.0f, 1.0f, alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t * 2.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179131_c(1.0f, 0.75f, 0.75f, alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t * 3.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.25f * alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179131_c(0.5f, 1.0f, 1.0f, 0.25f * alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(t * 2.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179131_c(1.0f, 0.75f, 0.75f, 0.25f * alpha);
        this.drawVboOrList(starVBO, starGLCallList);
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
    
    private void drawVboOrList(final VertexBuffer vbo, final int displayList) {
        if (OpenGlHelper.func_176075_f()) {
            vbo.func_177359_a();
            GlStateManager.func_187410_q(32884);
            GlStateManager.func_187420_d(3, 5126, 12, 0);
            vbo.func_177358_a(7);
            vbo.func_177361_b();
            GlStateManager.func_187429_p(32884);
        }
        else {
            GlStateManager.func_179148_o(displayList);
        }
    }
    
    static {
        textureSkybox = new ResourceLocation("botania:textures/misc/skybox.png");
        textureRainbow = new ResourceLocation("botania:textures/misc/rainbow.png");
        MOON_PHASES_TEXTURES = new ResourceLocation("textures/environment/moon_phases.png");
        SUN_TEXTURES = new ResourceLocation("textures/environment/sun.png");
        planetTextures = new ResourceLocation[] { new ResourceLocation("botania:textures/misc/planet0.png"), new ResourceLocation("botania:textures/misc/planet1.png"), new ResourceLocation("botania:textures/misc/planet2.png"), new ResourceLocation("botania:textures/misc/planet3.png"), new ResourceLocation("botania:textures/misc/planet4.png"), new ResourceLocation("botania:textures/misc/planet5.png") };
    }
}
