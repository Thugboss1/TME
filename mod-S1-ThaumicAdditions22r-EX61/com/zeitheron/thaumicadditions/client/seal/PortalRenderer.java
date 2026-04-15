// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.seal;

import org.lwjgl.BufferUtils;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.texture.TexLocUploader;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import java.nio.ByteBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PortalRenderer
{
    public int frameBuffer;
    public static int renderRecursion;
    public int portalTexture;
    public boolean doRender;
    public ByteBuffer texture;
    
    public static void createPortalView(final PortalRenderer portalRenderer, final TileSeal current, final TileSeal target) {
        if (!ConfigsTAR.portalGfx) {
            return;
        }
        ++PortalRenderer.renderRecursion;
        final Minecraft mc = Minecraft.func_71410_x();
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        EXTFramebufferObject.glBindFramebufferEXT(36160, portalRenderer.frameBuffer);
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 1);
        GL11.glStencilOp(7680, 7680, 7681);
        GL11.glViewport(0, 0, 512, 512);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glDisable(3553);
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        GL11.glBegin(6);
        GL11.glVertex2f(0.0f, 0.0f);
        for (int oh = 0; oh <= 10; ++oh) {
            final double aa = 6.283185307179586 * oh / 10.0;
            GL11.glVertex2f((float)Math.cos(aa), (float)Math.sin(aa));
        }
        GL11.glEnd();
        GL11.glStencilFunc(514, 1, 1);
        GL11.glStencilOp(7680, 7680, 7680);
        GL11.glEnable(3553);
        final EntityPlayerSP player = mc.field_71439_g;
        final Entity rve = mc.func_175606_aa();
        mc.func_175607_a((Entity)new EntityPlayer(mc.field_71441_e, mc.func_110432_I().func_148256_e()) {
            public boolean func_175149_v() {
                return true;
            }
            
            public boolean func_184812_l_() {
                return false;
            }
        });
        float yaw = 0.0f;
        float pitch = 0.0f;
        switch (target.orientation.ordinal()) {
            case 0: {
                pitch = 90.0f;
                break;
            }
            case 1: {
                pitch = -90.0f;
                break;
            }
            case 2: {
                yaw = 180.0f;
                break;
            }
            case 3: {
                yaw = 0.0f;
                break;
            }
            case 4: {
                yaw = 90.0f;
                break;
            }
            case 5: {
                yaw = 270.0f;
                break;
            }
        }
        int xm = 0;
        int zm = 0;
        int ym = 0;
        switch (target.orientation.ordinal()) {
            case 0: {
                ym = -1;
                break;
            }
            case 1: {
                ym = 1;
                break;
            }
            case 2: {
                zm = -1;
                break;
            }
            case 3: {
                zm = 1;
                break;
            }
            case 4: {
                xm = -1;
                break;
            }
            case 5: {
                xm = 1;
                break;
            }
        }
        mc.func_175606_aa().func_70080_a(target.func_174877_v().func_177958_n() + 0.5 + xm, (double)(target.func_174877_v().func_177956_o() - 0.5f + ym), target.func_174877_v().func_177952_p() + 0.5 + zm, yaw, pitch);
        final boolean di = mc.field_71474_y.field_74330_P;
        mc.field_71474_y.field_74330_P = false;
        final float fov = mc.field_71474_y.field_74334_X;
        final int width = mc.field_71443_c;
        final int height = mc.field_71440_d;
        final int tpv = mc.field_71474_y.field_74320_O;
        mc.field_71443_c = 512;
        mc.field_71440_d = 512;
        mc.field_71474_y.field_74320_O = 0;
        mc.field_71474_y.field_74334_X = 1.0f;
        mc.func_175606_aa().field_70177_z = yaw;
        mc.func_175606_aa().field_70125_A = pitch;
        final boolean hg = mc.field_71474_y.field_74319_N;
        mc.field_71474_y.field_74319_N = true;
        mc.field_71460_t.func_78471_a(1.0f, 0L);
        mc.func_175607_a(rve);
        mc.field_71443_c = width;
        mc.field_71440_d = height;
        mc.field_71474_y.field_74330_P = di;
        mc.field_71474_y.field_74319_N = hg;
        mc.field_71474_y.field_74334_X = fov;
        mc.field_71474_y.field_74320_O = tpv;
        GL11.glViewport(0, 0, mc.field_71443_c, mc.field_71440_d);
        EXTFramebufferObject.glBindFramebufferEXT(36160, 0);
        GL11.glPopMatrix();
        GL11.glDisable(2960);
        --PortalRenderer.renderRecursion;
    }
    
    public PortalRenderer() {
        this.doRender = false;
        if (!ConfigsTAR.portalGfx) {
            return;
        }
        try {
            final int newTextureId = GL11.glGenTextures();
            TexLocUploader.cleanCallbacks.add(() -> GL11.glDeleteTextures(newTextureId));
            GlStateManager.func_179144_i(newTextureId);
            final int quality = 512;
            GL11.glTexImage2D(3553, 0, 6407, quality, quality, 0, 6407, 5121, BufferUtils.createByteBuffer(3 * quality * quality));
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10241, 9728);
            this.portalTexture = newTextureId;
        }
        catch (final IllegalStateException e) {
            System.out.println("[TAR] Error found with see-through portals. Disabling them this session.");
            ConfigsTAR.portalGfx = false;
        }
    }
}
