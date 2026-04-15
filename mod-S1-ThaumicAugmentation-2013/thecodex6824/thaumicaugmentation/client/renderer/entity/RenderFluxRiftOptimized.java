// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import java.util.Arrays;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.client.shader.TAShaderManager;
import thecodex6824.thaumicaugmentation.client.shader.TAShaders;
import net.minecraft.client.renderer.GlStateManager;
import thaumcraft.common.lib.utils.EntityUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import com.sasmaster.glelwjgl.java.CoreGLE;
import net.minecraft.util.ResourceLocation;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraft.client.renderer.entity.Render;

public class RenderFluxRiftOptimized extends Render<EntityFluxRift>
{
    protected static final ResourceLocation TEXTURE;
    protected static final CoreGLE GLE;
    protected static double[][] POINT_BUFFER;
    protected static float[][] COLOR_BUFFER;
    protected static double[] RADIUS_BUFFER;
    
    public RenderFluxRiftOptimized(final RenderManager rm) {
        super(rm);
        this.field_76989_e = 0.0f;
    }
    
    public void doRender(final EntityFluxRift rift, final double x, final double y, final double z, final float yaw, final float pt) {
        if (Minecraft.func_71410_x().field_71424_I.field_76327_a) {
            Minecraft.func_71410_x().field_71424_I.func_76320_a("fluxrift");
        }
        if (rift.points.size() > 2) {
            Entity rv = Minecraft.func_71410_x().func_175606_aa();
            if (rv == null) {
                rv = (Entity)Minecraft.func_71410_x().field_71439_g;
            }
            final boolean goggles = EntityUtils.hasGoggles(rv);
            GlStateManager.func_179094_E();
            this.func_110776_a(RenderFluxRiftOptimized.TEXTURE);
            TAShaderManager.enableShader(TAShaders.FLUX_RIFT, TAShaders.SHADER_CALLBACK_GENERIC_SPHERE);
            final float amp = 1.0f;
            final float stab = MathHelper.func_76131_a(1.0f - rift.getRiftStability() / 50.0f, 0.0f, 1.5f);
            GlStateManager.func_179147_l();
            for (int layer = 0; layer < 4; ++layer) {
                if (layer < 3) {
                    GlStateManager.func_179132_a(false);
                    if (layer == 0 && goggles) {
                        GlStateManager.func_179097_i();
                    }
                }
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, (layer != 3) ? GlStateManager.DestFactor.ONE : GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179094_E();
                if (rift.points.size() > RenderFluxRiftOptimized.POINT_BUFFER.length) {
                    RenderFluxRiftOptimized.POINT_BUFFER = new double[rift.points.size()][3];
                    RenderFluxRiftOptimized.COLOR_BUFFER = new float[rift.points.size()][4];
                    for (final float[] arr : RenderFluxRiftOptimized.COLOR_BUFFER) {
                        Arrays.fill(arr, 1.0f);
                    }
                    RenderFluxRiftOptimized.RADIUS_BUFFER = new double[rift.points.size()];
                }
                for (int i = 0; i < rift.points.size(); ++i) {
                    float var = rift.field_70173_aa + pt;
                    if (i > rift.points.size() / 2) {
                        var -= i * 10;
                    }
                    else if (i < rift.points.size() / 2) {
                        var += i * 10;
                    }
                    RenderFluxRiftOptimized.POINT_BUFFER[i][0] = rift.points.get(i).field_72450_a + x + MathHelper.func_76126_a(var / 50.0f * amp) * 0.10000000149011612 * stab;
                    RenderFluxRiftOptimized.POINT_BUFFER[i][1] = rift.points.get(i).field_72448_b + y + MathHelper.func_76126_a(var / 60.0f * amp) * 0.10000000149011612 * stab;
                    RenderFluxRiftOptimized.POINT_BUFFER[i][2] = rift.points.get(i).field_72449_c + z + MathHelper.func_76126_a(var / 70.0f * amp) * 0.10000000149011612 * stab;
                    final double width = 1.0 - MathHelper.func_76126_a(var / 8.0f * amp) * 0.10000000149011612 * stab;
                    RenderFluxRiftOptimized.RADIUS_BUFFER[i] = rift.pointsWidth.get(i) * width * ((layer != 3) ? (1.25f + 0.5f * layer) : 1.0f);
                }
                RenderFluxRiftOptimized.GLE.glePolyCone(rift.points.size(), RenderFluxRiftOptimized.POINT_BUFFER, RenderFluxRiftOptimized.COLOR_BUFFER, RenderFluxRiftOptimized.RADIUS_BUFFER, 1.0f, 0.0f);
                GlStateManager.func_179121_F();
                if (layer < 3) {
                    GlStateManager.func_179132_a(true);
                    if (layer == 0 && goggles) {
                        GlStateManager.func_179126_j();
                    }
                }
            }
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179084_k();
            TAShaderManager.disableShader();
            GlStateManager.func_179121_F();
        }
        if (Minecraft.func_71410_x().field_71424_I.field_76327_a) {
            Minecraft.func_71410_x().field_71424_I.func_76319_b();
        }
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityFluxRift entity) {
        return null;
    }
    
    static {
        TEXTURE = TATextures.RIFT;
        GLE = new CoreGLE();
        RenderFluxRiftOptimized.POINT_BUFFER = new double[0][0];
        RenderFluxRiftOptimized.COLOR_BUFFER = new float[0][0];
        RenderFluxRiftOptimized.RADIUS_BUFFER = new double[0];
        RenderFluxRiftOptimized.GLE.set_POLYCYL_TESS(6);
        RenderFluxRiftOptimized.GLE.gleSetJoinStyle(2);
    }
}
