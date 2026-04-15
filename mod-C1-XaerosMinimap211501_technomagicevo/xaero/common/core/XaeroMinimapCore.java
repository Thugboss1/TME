// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.core;

import xaero.common.minimap.render.radar.EntityIconPrerenderer;
import net.minecraft.client.model.ModelRenderer;
import xaero.common.interfaces.pushbox.IBossHealthPushBox;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.entity.player.EntityPlayer;
import xaero.common.patreon.Patreon;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.network.play.server.SPacketMultiBlockChange;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.world.chunk.Chunk;
import java.lang.reflect.Method;
import xaero.common.XaeroMinimapSession;
import java.lang.reflect.Field;
import xaero.common.IXaeroMinimap;

public class XaeroMinimapCore
{
    public static IXaeroMinimap modMain;
    public static Field chunkCleanField;
    public static XaeroMinimapSession currentSession;
    public static Method setupCameraTransformMethod;
    
    public static void ensureField() {
        if (XaeroMinimapCore.chunkCleanField == null) {
            try {
                XaeroMinimapCore.chunkCleanField = Chunk.class.getDeclaredField("xaero_chunkClean");
            }
            catch (final NoSuchFieldException | SecurityException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public static void chunkUpdateCallback(final int chunkX, final int chunkZ) {
        ensureField();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world != null) {
            try {
                for (int x = chunkX - 1; x < chunkX + 2; ++x) {
                    for (int z = chunkZ - 1; z < chunkZ + 2; ++z) {
                        final Chunk chunk = world.func_72964_e(x, z);
                        if (chunk != null) {
                            XaeroMinimapCore.chunkCleanField.set(chunk, false);
                        }
                    }
                }
            }
            catch (final IllegalArgumentException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    public static void onChunkData(final SPacketChunkData packetIn) {
        chunkUpdateCallback(packetIn.func_149273_e(), packetIn.func_149271_f());
    }
    
    public static void onBlockChange(final SPacketBlockChange packetIn) {
        chunkUpdateCallback(packetIn.func_179827_b().func_177958_n() >> 4, packetIn.func_179827_b().func_177952_p() >> 4);
    }
    
    public static void onMultiBlockChange(final SPacketMultiBlockChange packetIn) {
        chunkUpdateCallback(packetIn.func_179844_a()[0].func_180090_a().func_177958_n() >> 4, packetIn.func_179844_a()[0].func_180090_a().func_177952_p() >> 4);
    }
    
    public static ResourceLocation getPlayerCape(final AbstractClientPlayer player) {
        return Patreon.getPlayerCape(XaeroMinimapCore.modMain.getFileLayoutID(), player);
    }
    
    public static Boolean isWearing(final EntityPlayer player, final EnumPlayerModelParts part) {
        if (part != EnumPlayerModelParts.CAPE || !(player instanceof AbstractClientPlayer)) {
            return null;
        }
        return Patreon.isWearingCape(XaeroMinimapCore.modMain.getFileLayoutID(), (AbstractClientPlayer)player);
    }
    
    public static void onPlayNetHandler(final NetHandlerPlayClient netHandler) {
        try {
            final IXaeroMinimapClientPlayNetHandler netHandlerAccess = (IXaeroMinimapClientPlayNetHandler)netHandler;
            if (netHandlerAccess.getXaero_minimapSession() != null) {
                return;
            }
            if (XaeroMinimapCore.currentSession != null) {
                System.out.println("Previous minimap session still active. Probably using MenuMobs. Forcing it to end...");
                cleanupCurrentSession();
            }
            final XaeroMinimapSession minimapSession = XaeroMinimapCore.modMain.createSession();
            (XaeroMinimapCore.currentSession = minimapSession).init();
            netHandlerAccess.setXaero_minimapSession(minimapSession);
        }
        catch (final Throwable e) {
            if (XaeroMinimapCore.currentSession != null) {
                cleanupCurrentSession();
            }
            final RuntimeException wrappedException = new RuntimeException("Exception initializing Xaero's Minimap! ", e);
            XaeroMinimapCore.modMain.getInterfaces().getMinimapInterface().setCrashedWith(wrappedException);
            Minecraft.func_71410_x().field_71441_e.func_72882_A();
        }
    }
    
    private static void cleanupCurrentSession() {
        try {
            XaeroMinimapCore.currentSession.cleanup();
        }
        catch (final Throwable supressed) {
            supressed.printStackTrace();
        }
        finally {
            XaeroMinimapCore.currentSession = null;
        }
    }
    
    public static void onPlayNetHandlerCleanup(final NetHandlerPlayClient netHandler) {
        try {
            final XaeroMinimapSession netHandlerSession = ((IXaeroMinimapClientPlayNetHandler)netHandler).getXaero_minimapSession();
            if (netHandlerSession == null) {
                return;
            }
            try {
                netHandlerSession.cleanup();
            }
            finally {
                if (netHandlerSession == XaeroMinimapCore.currentSession) {
                    XaeroMinimapCore.currentSession = null;
                }
                ((IXaeroMinimapClientPlayNetHandler)netHandler).setXaero_minimapSession(null);
            }
        }
        catch (final Throwable e) {
            final RuntimeException wrappedException = new RuntimeException("Exception finalizing Xaero's Minimap! ", e);
            XaeroMinimapCore.modMain.getInterfaces().getMinimapInterface().setCrashedWith(wrappedException);
        }
    }
    
    public static void beforeRespawn(final EntityPlayer player) {
        if (player == Minecraft.func_71410_x().field_71439_g) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            minimapSession.getWaypointsManager().createDeathpoint(player);
        }
    }
    
    public static void beforeIngameGuiRender(final float partialTicks) {
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        if (minimapSession != null && Minecraft.func_71410_x().field_71441_e == minimapSession.getMinimapProcessor().mainWorld) {
            GlStateManager.func_179128_n(5889);
            ensureCameraMethod();
            try {
                final boolean cameraMethodBU = XaeroMinimapCore.setupCameraTransformMethod.isAccessible();
                XaeroMinimapCore.setupCameraTransformMethod.setAccessible(true);
                XaeroMinimapCore.setupCameraTransformMethod.invoke(Minecraft.func_71410_x().field_71460_t, partialTicks, 0);
                XaeroMinimapCore.setupCameraTransformMethod.setAccessible(cameraMethodBU);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
            GlStateManager.func_179128_n(5888);
            XaeroMinimapCore.modMain.getInterfaces().getMinimapInterface().getWaypointsIngameRenderer().render(minimapSession, partialTicks, minimapSession.getMinimapProcessor());
            GlStateManager.func_179128_n(5889);
            Minecraft.func_71410_x().field_71460_t.func_78478_c();
            GlStateManager.func_179128_n(5888);
        }
    }
    
    private static void ensureCameraMethod() {
        if (XaeroMinimapCore.setupCameraTransformMethod == null) {
            try {
                XaeroMinimapCore.setupCameraTransformMethod = EntityRenderer.class.getDeclaredMethod("func_78479_a", Float.TYPE, Integer.TYPE);
            }
            catch (final NoSuchMethodException | SecurityException e) {
                try {
                    XaeroMinimapCore.setupCameraTransformMethod = EntityRenderer.class.getDeclaredMethod("setupCameraTransform", Float.TYPE, Integer.TYPE);
                }
                catch (final NoSuchMethodException | SecurityException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
    }
    
    public static void onBossHealthRender(final int h) {
        final IBossHealthPushBox bossHealthPushBox = XaeroMinimapCore.modMain.getInterfaces().getBossHealthPushBox();
        if (bossHealthPushBox != null) {
            bossHealthPushBox.setActive(true);
            bossHealthPushBox.setLastBossHealthHeight(h);
        }
    }
    
    public static void onEntityIconsModelPartRenderDetection(final ModelRenderer modelRenderer) {
        if (!EntityIconPrerenderer.DETECTING_MODEL_RENDERS || !modelRenderer.field_78806_j || modelRenderer.field_78807_k) {
            return;
        }
        XaeroMinimapCore.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().onEntityIconsModelPartRenderDetection(modelRenderer);
    }
    
    static {
        XaeroMinimapCore.chunkCleanField = null;
        XaeroMinimapCore.setupCameraTransformMethod = null;
    }
}
