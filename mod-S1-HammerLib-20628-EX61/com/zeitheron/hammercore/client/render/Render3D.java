// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render;

import java.util.HashSet;
import java.util.ArrayList;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.color.Color;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.math.MathHelper;
import com.zeitheron.hammercore.ServerHCClientPlayerData;
import net.minecraft.client.gui.ChatLine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.RenderGlobal;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.hammercore.client.render.player.PlayerRenderingManager;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import com.zeitheron.hammercore.client.particle.api.ParticleList;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.client.HCClientOptions;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.internal.opts.PacketCHCOpts;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.proxy.RenderProxy_Client;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.event.client.ClientLoadedInEvent;
import java.util.Set;
import com.zeitheron.hammercore.client.render.world.PositionRenderer;
import java.util.List;
import com.zeitheron.hammercore.HammerCore;

public class Render3D
{
    private static final HammerCore.HCAuthor[] AUTHORS;
    public static int ticks;
    private static final List<PositionRenderer> renders;
    private static final List<PositionRenderer> renderQueue;
    private static int sneakTime;
    public static int sneakTicks;
    public static final Set<String> loadedPlayers;
    static final int alpha = 855638016;
    public static int chatX;
    public static int chatY;
    
    public static void registerPositionRender(final PositionRenderer render) {
        if (!Render3D.renders.contains(render) && !Render3D.renderQueue.contains(render)) {
            Render3D.renderQueue.add(render);
        }
    }
    
    @SubscribeEvent
    public void clientReady(final ClientLoadedInEvent e) {
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void renderWorld(final RenderWorldLastEvent evt) {
        while (!Render3D.renderQueue.isEmpty()) {
            Render3D.renders.add(Render3D.renderQueue.remove(0));
        }
        if (RenderProxy_Client.needsClConfigSync) {
            RenderProxy_Client.needsClConfigSync = false;
            HCNet.INSTANCE.sendToServer(new PacketCHCOpts().setPlayer((EntityPlayer)Minecraft.func_71410_x().field_71439_g).setOpts(HCClientOptions.getOptions()));
        }
        for (int i = 0; i < Render3D.renders.size(); ++i) {
            final PositionRenderer render = Render3D.renders.get(i);
            if (render.isDead()) {
                Render3D.renders.remove(i);
            }
            else if (render.canRender((EntityPlayer)Minecraft.func_71410_x().field_71439_g)) {
                render.render((EntityPlayer)Minecraft.func_71410_x().field_71439_g, render.calcX(), render.calcY(), render.calcZ());
            }
        }
        ParticleList.renderExtendedParticles(evt);
    }
    
    @SubscribeEvent
    public void renderSpecial(final RenderPlayerEvent.Post e) {
        final EntityPlayer player = e.getEntityPlayer();
        PlayerRenderingManager.get(player.func_146103_bH().getName()).render((RenderPlayerEvent)e);
    }
    
    public static void renderFilledBlockOverlay(final AxisAlignedBB aabb, final Vec3d pos, final float partialTicks, final int argb) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        GL11.glPushMatrix();
        GL11.glTranslated(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        final double d0 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double d2 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double d3 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        RenderGlobal.func_189696_b(aabb.func_72317_d(-d0, -d2, -d3), ColorHelper.getRed(argb), ColorHelper.getGreen(argb), ColorHelper.getBlue(argb), ColorHelper.getAlpha(argb));
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GL11.glPopMatrix();
    }
    
    public static void renderFilledBlockOverlay(final AxisAlignedBB aabb, final BlockPos pos, final float partialTicks, final int argb) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        GL11.glPushMatrix();
        GL11.glTranslated((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a(false);
        final double d0 = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double d2 = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double d3 = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        RenderGlobal.func_189696_b(aabb.func_72317_d(-d0, -d2, -d3), ColorHelper.getRed(argb), ColorHelper.getGreen(argb), ColorHelper.getBlue(argb), ColorHelper.getAlpha(argb));
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GL11.glPopMatrix();
    }
    
    @SubscribeEvent
    public void cpe(final RenderGameOverlayEvent.Chat event) {
        Render3D.chatX = event.getPosX();
        Render3D.chatY = event.getPosY();
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onTick(final TickEvent.ClientTickEvent event) {
        if (event.side == Side.CLIENT && event.phase == TickEvent.Phase.START) {
            ++Render3D.ticks;
            HammerCore.client_ticks = Render3D.ticks;
            if (Minecraft.func_71410_x().field_71439_g != null) {
                if (Minecraft.func_71410_x().field_71439_g.func_70093_af()) {
                    if (Render3D.sneakTime < 10) {
                        ++Render3D.sneakTime;
                    }
                    if (Render3D.sneakTicks < 20) {
                        ++Render3D.sneakTicks;
                    }
                }
                else {
                    if (Render3D.sneakTime > 0) {
                        --Render3D.sneakTime;
                    }
                    if (Render3D.sneakTicks > 0) {
                        --Render3D.sneakTicks;
                    }
                }
            }
            else {
                Render3D.sneakTime = 0;
                Render3D.sneakTicks = 0;
            }
        }
    }
    
    @SubscribeEvent
    public void rne(final RenderGameOverlayEvent.Post event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.CHAT) {
            try {
                final GuiNewChat c = Minecraft.func_71410_x().field_71456_v.func_146158_b();
                final List<ChatLine> chatLines = c.field_146253_i;
                final int updateCounter = Minecraft.func_71410_x().field_71456_v.field_73837_f;
                for (int i = 0; (c.func_146241_e() && i < chatLines.size()) || (!c.func_146241_e() && i < chatLines.size() && i < 10); ++i) {
                    final ChatLine l = chatLines.get(i);
                    final String s = l.func_151461_a().func_150260_c();
                    for (int j = 0; j < s.length(); ++j) {
                        for (final HammerCore.HCAuthor au : Render3D.AUTHORS) {
                            if ((j < s.length() - au.getDisplayName().length() && s.substring(j, j + au.getDisplayName().length()).equals(au.getDisplayName())) | (j < s.length() - au.getUsername().length() && s.substring(j, j + au.getUsername().length()).equals(au.getUsername()))) {
                                final HCClientOptions opts = ServerHCClientPlayerData.DATAS.get(Side.CLIENT).opts(au.getUsername());
                                final NBTTagCompound data = (opts == null) ? null : opts.getCustomData();
                                if (data == null || !data.func_74764_b("SUsername") || data.func_74767_n("SUsername")) {
                                    final String before = s.substring(0, j);
                                    final float f = Minecraft.func_71410_x().field_71474_y.field_74357_r * 0.9f + 0.1f;
                                    final int j2 = updateCounter - l.func_74540_b();
                                    if (j2 < 200 || c.func_146241_e()) {
                                        double d0 = j2 / 200.0;
                                        d0 = 1.0 - d0;
                                        d0 *= 10.0;
                                        d0 = MathHelper.func_151237_a(d0, 0.0, 1.0);
                                        d0 *= d0;
                                        int l2 = (int)(255.0 * d0);
                                        if (c.func_146241_e()) {
                                            l2 = 255;
                                        }
                                        l2 *= (int)f;
                                        if (20 * l2 / 255 > 3) {
                                            GlStateManager.func_179141_d();
                                            GlStateManager.func_179147_l();
                                            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
                                            final int dfunc = GL11.glGetInteger(2932);
                                            GlStateManager.func_179143_c(515);
                                            final int func = GL11.glGetInteger(3009);
                                            final float ref = GL11.glGetFloat(3010);
                                            GlStateManager.func_179092_a(519, 0.0f);
                                            GlStateManager.func_179132_a(false);
                                            GL11.glTranslated(0.25, 0.0, 0.0);
                                            drawTextGlowingAuraTransparent(Minecraft.func_71410_x().field_71466_p, au.getUsername(), Render3D.chatX + 2 + Minecraft.func_71410_x().field_71466_p.func_78256_a(before), Render3D.chatY - Minecraft.func_71410_x().field_71466_p.field_78288_b * i, l2, au.getColor().get());
                                            GL11.glTranslated(-0.25, 0.0, 0.0);
                                            GlStateManager.func_179132_a(true);
                                            GlStateManager.func_179092_a(func, ref);
                                            GlStateManager.func_179143_c(dfunc);
                                            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                                            GlStateManager.func_179084_k();
                                            GlStateManager.func_179118_c();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            catch (final Throwable t) {}
        }
    }
    
    public static void drawTextGlowingAuraTransparent(final FontRenderer font, final String s, final int x, final int y, final int a, final int rgb) {
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        final int r = (int)(ColorHelper.getRed(rgb) * 255.0f);
        final int g = (int)(ColorHelper.getGreen(rgb) * 255.0f);
        final int b = (int)(ColorHelper.getBlue(rgb) * 255.0f);
        font.func_78276_b(s, x, y, Color.packARGB(r, g, b, a));
        RenderUtil.drawTextRGBA(font, s, x - 1, y, r, g, b, 40 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x + 1, y, r, g, b, 40 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x, y - 1, r, g, b, 40 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x, y + 1, r, g, b, 40 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x - 2, y, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x + 2, y, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x, y - 2, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x, y + 2, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x - 1, y + 1, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x + 1, y - 1, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x - 1, y - 1, r, g, b, 20 * a / 255);
        RenderUtil.drawTextRGBA(font, s, x + 1, y + 1, r, g, b, 20 * a / 255);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    }
    
    static {
        AUTHORS = HammerCore.getHCAuthors();
        Render3D.ticks = 0;
        renders = new ArrayList<PositionRenderer>();
        renderQueue = new ArrayList<PositionRenderer>();
        Render3D.sneakTime = 0;
        Render3D.sneakTicks = 0;
        loadedPlayers = new HashSet<String>();
        Render3D.chatX = 0;
        Render3D.chatY = 0;
    }
}
