// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.util.glu.Project;
import org.lwjgl.opengl.GL11;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import net.minecraft.util.ResourceLocation;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import net.minecraft.client.renderer.Tessellator;
import alexiil.mc.mod.load.baked.BakedRender;

public class BakedPanoramaRender extends BakedRender
{
    private static final int TESS_INT_COUNT = 64;
    private final Tessellator tess;
    private double actualAngle;
    private final IExpressionNode.INodeDouble angleFunc;
    private final ResourceLocation[] cubeSides;
    
    public BakedPanoramaRender(final IExpressionNode.INodeDouble angle, final String resourceLocation) {
        this.tess = new Tessellator(64);
        final String[] strings = new String[6];
        for (int i = 0; i < 6; ++i) {
            strings[i] = resourceLocation.replace("_x", "_" + i);
        }
        this.cubeSides = new ResourceLocation[6];
        for (int i = 0; i < 6; ++i) {
            this.cubeSides[i] = new ResourceLocation(strings[i]);
        }
        this.angleFunc = angle;
    }
    
    @Override
    public void preLoad(final MinecraftDisplayerRenderer renderer) {
        super.preLoad(renderer);
        for (final ResourceLocation resourceLocation : this.cubeSides) {}
    }
    
    @Override
    public void evaluateVariables(final MinecraftDisplayerRenderer renderer) {
    }
    
    @Override
    public void render(final MinecraftDisplayerRenderer renderer) {
        this.actualAngle = this.angleFunc.evaluate();
        this.drawPanorama(renderer);
    }
    
    private void drawPanorama(final MinecraftDisplayerRenderer renderer) {
        final BufferBuilder vb = this.tess.func_178180_c();
        GL11.glMatrixMode(5889);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        Project.gluPerspective(120.0f, 1.0f, 0.05f, 10.0f);
        GL11.glMatrixMode(5888);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        GL11.glDisable(6406);
        final byte b0 = 8;
        for (int k = 0; k < b0 * b0; ++k) {
            GL11.glPushMatrix();
            final float f1 = (k % b0 / (float)b0 - 0.5f) / 64.0f;
            final float f2 = (k / b0 / (float)b0 - 0.5f) / 64.0f;
            final float f3 = 0.0f;
            GL11.glTranslatef(f1, f2, f3);
            GL11.glRotatef(MathHelper.func_76126_a((float)this.actualAngle / 400.0f) * 25.0f + 20.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(-(float)this.actualAngle * 0.1f, 0.0f, 1.0f, 0.0f);
            for (int l = 0; l < 6; ++l) {
                GL11.glPushMatrix();
                if (l == 1) {
                    GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (l == 2) {
                    GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                }
                if (l == 3) {
                    GL11.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
                }
                if (l == 4) {
                    GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (l == 5) {
                    GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                }
                renderer.textureManager.func_110577_a(this.cubeSides[l]);
                vb.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                final int rgb = 255;
                final int alpha = 255 / (k + 1);
                final float f4 = 0.0f;
                vb.func_181662_b(-1.0, -1.0, 1.0).func_187315_a((double)(0.0f + f4), (double)(0.0f + f4)).func_181669_b(rgb, rgb, rgb, alpha).func_181675_d();
                vb.func_181662_b(1.0, -1.0, 1.0).func_187315_a((double)(1.0f - f4), (double)(0.0f + f4)).func_181669_b(rgb, rgb, rgb, alpha).func_181675_d();
                vb.func_181662_b(1.0, 1.0, 1.0).func_187315_a((double)(1.0f - f4), (double)(1.0f - f4)).func_181669_b(rgb, rgb, rgb, alpha).func_181675_d();
                vb.func_181662_b(-1.0, 1.0, 1.0).func_187315_a((double)(0.0f + f4), (double)(1.0f - f4)).func_181669_b(rgb, rgb, rgb, alpha).func_181675_d();
                this.tess.func_78381_a();
                GL11.glPopMatrix();
            }
            GL11.glPopMatrix();
            GL11.glColorMask(true, true, true, false);
        }
        vb.func_178969_c(0.0, 0.0, 0.0);
        GL11.glColorMask(true, true, true, true);
        GL11.glRotatef(-180.0f, 1.0f, 0.0f, 0.0f);
        GL11.glMatrixMode(5889);
        GL11.glPopMatrix();
        GL11.glMatrixMode(5888);
        GL11.glPopMatrix();
        GL11.glEnable(6406);
    }
    
    @Override
    public String getLocation() {
        return null;
    }
}
