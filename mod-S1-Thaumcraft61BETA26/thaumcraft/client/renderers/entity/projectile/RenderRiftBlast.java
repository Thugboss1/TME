// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.renderers.entity.projectile;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import thaumcraft.client.lib.ender.ShaderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import thaumcraft.common.entities.projectile.EntityRiftBlast;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import com.sasmaster.glelwjgl.java.CoreGLE;
import net.minecraft.util.ResourceLocation;
import thaumcraft.client.lib.ender.ShaderCallback;
import net.minecraft.client.renderer.entity.Render;

public class RenderRiftBlast extends Render
{
    private final ShaderCallback shaderCallback;
    private static final ResourceLocation starsTexture;
    CoreGLE gle;
    
    public RenderRiftBlast(final RenderManager rm) {
        super(rm);
        this.gle = new CoreGLE();
        this.field_76989_e = 0.0f;
        this.shaderCallback = new ShaderCallback() {
            @Override
            public void call(final int shader) {
                final Minecraft mc = Minecraft.func_71410_x();
                final int x = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"yaw");
                ARBShaderObjects.glUniform1fARB(x, (float)(mc.field_71439_g.field_70177_z * 2.0f * 3.141592653589793 / 360.0));
                final int z = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"pitch");
                ARBShaderObjects.glUniform1fARB(z, -(float)(mc.field_71439_g.field_70125_A * 2.0f * 3.141592653589793 / 360.0));
            }
        };
    }
    
    public void renderEntityAt(final EntityRiftBlast entity, final double x, final double y, final double z, final float fq, final float pticks) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        final float xx = (float)(entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * pticks);
        final float yy = (float)(entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * pticks);
        final float zz = (float)(entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * pticks);
        GL11.glTranslated((double)(-xx), (double)(-yy), (double)(-zz));
        GL11.glEnable(3042);
        for (int q = 0; q <= 1; ++q) {
            if (q < 1) {
                GlStateManager.func_179132_a(false);
            }
            GL11.glBlendFunc(770, (q < 1) ? 1 : 771);
            if (entity.points != null && entity.points.length > 2) {
                Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderRiftBlast.starsTexture);
                ShaderHelper.useShader(ShaderHelper.endShader, this.shaderCallback);
                final double[] r2 = new double[entity.radii.length];
                int ri = 0;
                final float m = (1.5f - q) / 1.0f;
                for (final double d : entity.radii) {
                    r2[ri] = entity.radii[ri] * m;
                    ++ri;
                }
                this.gle.set_POLYCYL_TESS(3);
                this.gle.set__ROUND_TESS_PIECES(1);
                this.gle.gleSetJoinStyle(1042);
                this.gle.glePolyCone(entity.points.length, entity.points, entity.colours, r2, 1.0f / entity.points.length, 0.0f);
                ShaderHelper.releaseShader();
            }
            if (q < 1) {
                GlStateManager.func_179132_a(true);
            }
        }
        GL11.glDisable(3042);
        GL11.glDisable(32826);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }
    
    public void func_76986_a(final Entity entity, final double d, final double d1, final double d2, final float f, final float f1) {
        this.renderEntityAt((EntityRiftBlast)entity, d, d1, d2, f, f1);
    }
    
    protected ResourceLocation func_110775_a(final Entity entity) {
        return TextureMap.field_110575_b;
    }
    
    static {
        starsTexture = new ResourceLocation("textures/entity/end_portal.png");
    }
}
