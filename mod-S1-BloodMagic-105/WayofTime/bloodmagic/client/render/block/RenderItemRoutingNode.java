// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import java.util.List;
import WayofTime.bloodmagic.client.helper.ShaderHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.iface.INodeRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.tile.routing.TileRoutingNode;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderItemRoutingNode extends TileEntitySpecialRenderer<TileRoutingNode>
{
    private static final ResourceLocation beamTexture;
    private static final Minecraft mc;
    
    public void render(final TileRoutingNode tileNode, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (RenderItemRoutingNode.mc.field_71439_g.func_184614_ca().func_77973_b() instanceof INodeRenderer || ConfigHandler.client.alwaysRenderRoutingLines) {
            final List<BlockPos> connectionList = tileNode.getConnected();
            for (final BlockPos wantedPos : connectionList) {
                final BlockPos offsetPos = wantedPos.func_177973_b((Vec3i)tileNode.func_174877_v());
                final int xd = offsetPos.func_177958_n();
                final int yd = offsetPos.func_177956_o();
                final int zd = offsetPos.func_177952_p();
                final double distance = Math.sqrt(xd * xd + yd * yd + zd * zd);
                final double subLength = MathHelper.func_76129_c((float)(xd * xd + zd * zd));
                final float rotYaw = -(float)(Math.atan2(zd, xd) * 180.0 / 3.141592653589793);
                final float rotPitch = (float)(Math.atan2(yd, subLength) * 180.0 / 3.141592653589793);
                GlStateManager.func_179094_E();
                final float f1 = 1.0f;
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder wr = tessellator.func_178180_c();
                this.func_147499_a(RenderItemRoutingNode.beamTexture);
                GL11.glTexParameterf(3553, 10242, 10497.0f);
                GL11.glTexParameterf(3553, 10243, 10497.0f);
                GlStateManager.func_179140_f();
                GlStateManager.func_179129_p();
                final float f2 = 0.0f;
                final float f3 = -f2 * 0.2f - MathHelper.func_76141_d(-f2 * 0.1f);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                final double width = 0.06;
                final float test = (tileNode.func_145831_w().func_82737_E() + partialTicks) / 5.0f;
                final double d18 = -width / 2.0;
                final double d19 = -width / 2.0;
                final double d20 = width / 2.0;
                final double d21 = -width / 2.0;
                final double d22 = -width / 2.0;
                final double d23 = width / 2.0;
                final double d24 = width / 2.0;
                final double d25 = width / 2.0;
                final double d26 = distance * f1;
                final double d27 = 0.0;
                final double d28 = 1.0;
                final double d29 = f3 + (double)test;
                final double d30 = distance * f1 + d29;
                GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
                GlStateManager.func_179114_b(rotYaw, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(rotPitch, 0.0f, 0.0f, 1.0f);
                wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                wr.func_181662_b(d26, d18, d19).func_187315_a(d28, d30).func_181675_d();
                wr.func_181662_b(0.0, d18, d19).func_187315_a(d28, d29).func_181675_d();
                wr.func_181662_b(0.0, d20, d21).func_187315_a(d27, d29).func_181675_d();
                wr.func_181662_b(d26, d20, d21).func_187315_a(d27, d30).func_181675_d();
                wr.func_181662_b(d26, d24, d25).func_187315_a(d28, d30).func_181675_d();
                wr.func_181662_b(0.0, d24, d25).func_187315_a(d28, d29).func_181675_d();
                wr.func_181662_b(0.0, d22, d23).func_187315_a(d27, d29).func_181675_d();
                wr.func_181662_b(d26, d22, d23).func_187315_a(d27, d30).func_181675_d();
                wr.func_181662_b(d26, d20, d21).func_187315_a(d28, d30).func_181675_d();
                wr.func_181662_b(0.0, d20, d21).func_187315_a(d28, d29).func_181675_d();
                wr.func_181662_b(0.0, d24, d25).func_187315_a(d27, d29).func_181675_d();
                wr.func_181662_b(d26, d24, d25).func_187315_a(d27, d30).func_181675_d();
                wr.func_181662_b(d26, d22, d23).func_187315_a(d28, d30).func_181675_d();
                wr.func_181662_b(0.0, d22, d23).func_187315_a(d28, d29).func_181675_d();
                wr.func_181662_b(0.0, d18, d19).func_187315_a(d27, d29).func_181675_d();
                wr.func_181662_b(d26, d18, d19).func_187315_a(d27, d30).func_181675_d();
                ShaderHelper.useShader(ShaderHelper.psiBar, (int)tileNode.func_145831_w().func_82737_E());
                tessellator.func_78381_a();
                ShaderHelper.releaseShader();
                GlStateManager.func_179145_e();
                GlStateManager.func_179098_w();
                GlStateManager.func_179121_F();
            }
        }
    }
    
    static {
        beamTexture = new ResourceLocation("bloodmagic", "textures/entities/nodeBeam.png");
        mc = Minecraft.func_71410_x();
    }
}
