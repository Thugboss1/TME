// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.seal;

import java.util.ArrayList;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.thaumicadditions.entity.EntitySealViewer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.settings.GameSettings;
import com.zeitheron.thaumicadditions.client.util.GLDownloader;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import java.util.Arrays;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import thaumcraft.api.aspects.Aspect;
import com.zeitheron.hammercore.client.render.vertex.SimpleBlockRendering;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.util.EnumFacing;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.config.ConfigsTAR;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.thaumicadditions.seals.magic.SealPortal;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TARSealRenders
{
    public static List<SealPortal> rendered;
    public static SealPortal saveRender;
    
    public static void renderNone(final TileSeal seal, final double x, final double y, final double z, final float partialTicks) {
    }
    
    public static void renderPortal(final TileSeal seal, final double x, final double y, final double z, final float partialTicks) {
        final SealPortal portal = (SealPortal)Cast.cast((Object)seal.instance, (Class)SealPortal.class);
        if (portal == null) {
            return;
        }
        final float size = (portal.holeSize + Math.min(Math.max(-partialTicks, (float)(portal.targetHoleSize - portal.holeSize)), partialTicks)) / 5.0f;
        if (portal.holeSize <= 0) {
            return;
        }
        GlStateManager.func_179140_f();
        if (portal.txRender == null) {
            portal.txRender = new PortalRenderer();
        }
        final PortalRenderer pr = (PortalRenderer)portal.txRender;
        if (!TARSealRenders.rendered.contains(portal)) {
            TARSealRenders.rendered.add(portal);
        }
        final SimpleBlockRendering sbr = RenderBlocks.forMod("thaumadditions").simpleRenderer;
        if (ConfigsTAR.portalGfx && portal.txRender != null && PortalRenderer.renderRecursion < 2 && portal.viewer != null) {
            GL11.glPushMatrix();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179144_i(pr.portalTexture);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GL11.glDepthMask(false);
            GL11.glEnable(3042);
            GL11.glPushMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.125, 0.0);
            GL11.glScaled(size / 1.2, size / 1.2, size / 1.2);
            GL11.glTranslated(-0.5, -0.5, 0.0);
            GL11.glTranslated(0.5, 0.5, -0.65);
            GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
            GL11.glRotated((seal.orientation == EnumFacing.WEST) ? 270.0 : ((seal.orientation == EnumFacing.EAST) ? 90.0 : ((seal.orientation == EnumFacing.NORTH) ? 0.0 : 180.0)), 0.0, 0.0, 1.0);
            GL11.glRotated(180.0, 0.0, 1.0, 0.0);
            GL11.glTranslated(-0.5, -0.5, -0.6);
            GL11.glBegin(7);
            GL11.glTexCoord2d(0.0, 0.0);
            GL11.glVertex3d(0.0, 0.0, 0.0);
            GL11.glTexCoord2d(0.0, 1.0);
            GL11.glVertex3d(1.0, 0.0, 0.0);
            GL11.glTexCoord2d(-1.0, 1.0);
            GL11.glVertex3d(1.0, 1.0, 0.0);
            GL11.glTexCoord2d(-1.0, 0.0);
            GL11.glVertex3d(0.0, 1.0, 0.0);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
        UtilsFX.bindTexture("thaumadditions", "textures/misc/portal" + ((portal.viewer != null && pr != null && ConfigsTAR.portalGfx) ? "2" : "") + ".png");
        GL11.glDepthMask(false);
        GlStateManager.func_179098_w();
        for (int count = 6, i = 0; i < count; ++i) {
            if (i == 3) {
                final Aspect a = seal.getSymbol(2);
                if (a != null) {
                    ColorHelper.gl(0xFF000000 | a.getColor());
                    UtilsFX.bindTexture("thaumadditions", "textures/misc/portal2_nc.png");
                }
            }
            else if (i == 4) {
                UtilsFX.bindTexture("thaumadditions", "textures/misc/portal2.png");
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            }
            final double ascale = i / 5.0;
            final float scale = (float)(size + ascale);
            GL11.glPushMatrix();
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.13, -0.04 - i / 100.0);
            GL11.glScaled((double)size, (double)size, (double)size);
            GL11.glBlendFunc(770, (i % 2 == 0) ? 1 : 771);
            final float sx = scale;
            final float sy = scale;
            double rotation = (seal.func_145831_w().func_82737_E() + partialTicks + i * scale * 14.0f) % 360.0;
            if (i % 2 == 0) {
                rotation = 360.0 - rotation;
            }
            final double rot = Math.toRadians(rotation);
            final double rot2 = Math.toRadians(rotation + 90.0);
            final double rot3 = Math.toRadians(rotation + 180.0);
            final double rot4 = Math.toRadians(rotation + 270.0);
            final float x2 = (float)Math.cos(rot) * sx;
            final float y2 = (float)Math.sin(rot) * sy;
            final float x3 = (float)Math.cos(rot2) * sx;
            final float y3 = (float)Math.sin(rot2) * sy;
            final float x4 = (float)Math.cos(rot3) * sx;
            final float y4 = (float)Math.sin(rot3) * sy;
            final float x5 = (float)Math.cos(rot4) * sx;
            final float y5 = (float)Math.sin(rot4) * sy;
            GL11.glBegin(7);
            GL11.glTexCoord2f(0.0f, 0.0f);
            GL11.glVertex3f(-x2, y2, 0.0f);
            GL11.glTexCoord2f(1.0f, 0.0f);
            GL11.glVertex3f(-x3, y3, 0.0f);
            GL11.glTexCoord2f(1.0f, 1.0f);
            GL11.glVertex3f(-x4, y4, 0.0f);
            GL11.glTexCoord2f(0.0f, 1.0f);
            GL11.glVertex3f(-x5, y5, 0.0f);
            GL11.glEnd();
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
        GL11.glDepthMask(true);
        GL11.glBlendFunc(770, 771);
        GlStateManager.func_179145_e();
    }
    
    public static void renderStandart(final TileSeal seal, final double x, final double y, final double z, float partialTicks, final int index) {
        if (seal.getLocation().getRedstone() > 0) {
            partialTicks = 0.0f;
        }
        final Aspect symb = seal.getSymbol(index);
        final int color = ItemSealSymbol.getColorMultiplier(symb, seal, index);
        final boolean rotates = ItemSealSymbol.doesRotate(symb, seal, index);
        final ResourceLocation tex = ItemSealSymbol.getTexture(symb, seal, index);
        GlStateManager.func_179098_w();
        final SimpleBlockRendering sbr = RenderBlocks.forMod("thaumadditions").simpleRenderer;
        sbr.rb.renderFromInside = false;
        sbr.rb.renderAlpha = 1.0f;
        sbr.begin();
        sbr.setRenderBounds(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        sbr.setBrightness(sbr.rb.setLighting(seal.func_145831_w(), seal.func_174877_v()));
        Arrays.fill(sbr.rgb, color);
        sbr.disableFaces();
        sbr.enableFace(EnumFacing.NORTH);
        sbr.setSprite((TextureAtlasSprite)TextureAtlasSpriteFull.sprite);
        sbr.drawBlock(0.0, 0.0, 0.0);
        final int mult = (index == 2) ? -1 : 1;
        final float speed = 0.25f;
        GL11.glPushMatrix();
        GL11.glTranslated(x - 0.5, y - 0.375, z - 0.01 * (index + 1));
        GL11.glTranslated(0.5, 0.5, 0.5);
        GL11.glRotated((double)(index * 120 * mult), 0.0, 0.0, 1.0);
        if (rotates) {
            float f = (float)((seal.ticksExisted + partialTicks) * (speed * 20.0f) % 360.0);
            f = (float)((Math.sin(Math.toRadians(f)) + 1.0) / 2.0);
            GlStateManager.func_179109_b(0.0f, 0.0f, f * -0.01f);
            GL11.glRotated((seal.ticksExisted + partialTicks) * speed % 360.0 * mult, 0.0, 0.0, 1.0);
        }
        GL11.glTranslated(-0.5, -0.5, -0.5);
        UtilsFX.bindTexture(tex);
        Tessellator.func_178181_a().func_78381_a();
        GL11.glPopMatrix();
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.RenderTickEvent event) {
        if (event.phase.equals((Object)TickEvent.Phase.END)) {
            return;
        }
        if (!ConfigsTAR.portalGfx) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        ++PortalRenderer.renderRecursion;
        if (TARSealRenders.saveRender != null) {
            TARSealRenders.rendered.add(TARSealRenders.saveRender);
        }
        if (PortalRenderer.renderRecursion < 2) {
            for (int i = 0; i < TARSealRenders.rendered.size(); ++i) {
                final SealPortal portal = TARSealRenders.rendered.get(i);
                final TileSeal rr = portal.seal;
                final PortalRenderer pr = (PortalRenderer)Cast.cast(portal.txRender, (Class)PortalRenderer.class);
                if (pr != null) {
                    if (portal.holeSize > 0) {
                        final boolean save = TARSealRenders.saveRender == portal;
                        final GameSettings settings = mc.field_71474_y;
                        final RenderGlobal renderBackup = mc.field_71438_f;
                        final Entity entityBackup = mc.func_175606_aa();
                        final int thirdPersonBackup = settings.field_74320_O;
                        final boolean hideGuiBackup = settings.field_74319_N;
                        final int mipmapBackup = settings.field_151442_I;
                        final float fovBackup = settings.field_74334_X;
                        final int widthBackup = mc.field_71443_c;
                        final int heightBackup = mc.field_71440_d;
                        final int clouds = settings.field_74345_l;
                        final int size = 512;
                        final EntitySealViewer esv = portal.viewer;
                        mc.func_175607_a((Entity)esv);
                        settings.field_74320_O = 0;
                        settings.field_74319_N = true;
                        settings.field_151442_I = 3;
                        settings.field_74345_l = 0;
                        mc.field_71443_c = size;
                        mc.field_71440_d = size;
                        if (mc.field_71441_e != null) {
                            try {
                                mc.field_71460_t.func_78471_a(event.renderTickTime, 0L);
                            }
                            catch (final Throwable err) {
                                err.printStackTrace();
                            }
                        }
                        GlStateManager.func_179144_i(pr.portalTexture);
                        GL11.glCopyTexImage2D(3553, 0, 6407, 0, 0, size, size, 0);
                        if (save) {
                            pr.texture = GLDownloader.toByteBuffer(pr.portalTexture);
                        }
                        mc.func_175607_a(entityBackup);
                        settings.field_74334_X = fovBackup;
                        settings.field_74320_O = thirdPersonBackup;
                        settings.field_74319_N = hideGuiBackup;
                        settings.field_74345_l = clouds;
                        settings.field_151442_I = mipmapBackup;
                        mc.field_71443_c = widthBackup;
                        mc.field_71440_d = heightBackup;
                    }
                }
            }
        }
        --PortalRenderer.renderRecursion;
        TARSealRenders.rendered.clear();
        TARSealRenders.saveRender = null;
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)new TARSealRenders());
        TARSealRenders.rendered = new ArrayList<SealPortal>();
    }
}
