// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.entity;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import thaumcraft.client.lib.UtilsFX;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.entities.EntityVoidPortal;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderVoidPortal extends Render<EntityVoidPortal>
{
    private static final ResourceLocation TEXTURE;
    
    public RenderVoidPortal(final RenderManager renderManager) {
        super(renderManager);
        this.field_76989_e = 0.0f;
        this.field_76987_f = 0.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityVoidPortal entity) {
        return RenderVoidPortal.TEXTURE;
    }
    
    public void doRender(final EntityVoidPortal portal, final double x, double y, final double z, final float entityYaw, final float partialTicks) {
        final long nt = System.nanoTime();
        final long time = nt / 50000000L;
        float scaley = 1.4f;
        final int e = (int)Math.min(50.0f, portal.field_70173_aa + partialTicks);
        float scale = e / 50.0f * 1.25f;
        y += portal.field_70131_O / 2.0f;
        final float stability = portal.getGeneratorStability();
        final float m = (1.0f - MathHelper.func_76131_a((stability + 100.0f) / 100.0f, 0.0f, 1.0f)) / 3.0f;
        final float bobY = MathHelper.func_76126_a(portal.field_70173_aa / (5.0f - 12.0f * m)) * m + m;
        final float bobXZ = MathHelper.func_76126_a(portal.field_70173_aa / (6.0f - 15.0f * m)) * m + m;
        final float alpha = 1.0f - bobY;
        scaley -= bobY / 4.0f;
        scale -= bobXZ / 3.0f;
        this.func_110776_a(RenderVoidPortal.TEXTURE);
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, alpha);
        if (Minecraft.func_71410_x().func_175606_aa() instanceof EntityPlayer) {
            GL11.glDepthMask(false);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final float arX = ActiveRenderInfo.func_178808_b();
            final float arZ = ActiveRenderInfo.func_178803_d();
            final float arYZ = ActiveRenderInfo.func_178805_e();
            final float arXY = ActiveRenderInfo.func_178807_f();
            final float arXZ = ActiveRenderInfo.func_178809_c();
            tessellator.func_178180_c().func_181668_a(7, UtilsFX.VERTEXFORMAT_POS_TEX_CO_LM_NO);
            final Vec3d v1 = new Vec3d((double)(-arX - arYZ), (double)(-arXZ), (double)(-arZ - arXY));
            final Vec3d v2 = new Vec3d((double)(-arX + arYZ), (double)arXZ, (double)(-arZ + arXY));
            final Vec3d v3 = new Vec3d((double)(arX + arYZ), (double)arXZ, (double)(arZ + arXY));
            final Vec3d v4 = new Vec3d((double)(arX - arYZ), (double)(-arXZ), (double)(arZ - arXY));
            final int frame = 15 - (int)time % 16;
            final float f2 = frame / 16.0f;
            final float f3 = f2 + 0.0625f;
            final float f4 = 0.0f;
            final float f5 = 1.0f;
            final int i = 220;
            final int j = i >> 16 & 0xFFFF;
            final int k = i & 0xFFFF;
            tessellator.func_178180_c().func_181662_b(x + v1.field_72450_a * scale, y + v1.field_72448_b * scaley, z + v1.field_72449_c * scale).func_187315_a((double)f3, (double)f4).func_181666_a(1.0f, 1.0f, 1.0f, alpha).func_187314_a(j, k).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
            tessellator.func_178180_c().func_181662_b(x + v2.field_72450_a * scale, y + v2.field_72448_b * scaley, z + v2.field_72449_c * scale).func_187315_a((double)f3, (double)f5).func_181666_a(1.0f, 1.0f, 1.0f, alpha).func_187314_a(j, k).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
            tessellator.func_178180_c().func_181662_b(x + v3.field_72450_a * scale, y + v3.field_72448_b * scaley, z + v3.field_72449_c * scale).func_187315_a((double)f2, (double)f5).func_181666_a(1.0f, 1.0f, 1.0f, alpha).func_187314_a(j, k).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
            tessellator.func_178180_c().func_181662_b(x + v4.field_72450_a * scale, y + v4.field_72448_b * scaley, z + v4.field_72449_c * scale).func_187315_a((double)f2, (double)f4).func_181666_a(1.0f, 1.0f, 1.0f, alpha).func_187314_a(j, k).func_181663_c(0.0f, 0.0f, -1.0f).func_181675_d();
            tessellator.func_78381_a();
            GL11.glDepthMask(true);
        }
        GL11.glDisable(32826);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumcraft", "textures/misc/eldritch_portal.png");
    }
}
