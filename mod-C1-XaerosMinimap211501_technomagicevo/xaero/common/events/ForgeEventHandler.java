// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.events;

import xaero.common.minimap.MinimapProcessor;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraftforge.event.entity.player.PlayerSetSpawnEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import xaero.common.gui.GuiWidgetUpdateAll;
import xaero.common.patreon.Patreon;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.ClientChatEvent;
import xaero.common.interfaces.pushbox.IPotionEffectsPushBox;
import xaero.common.gui.GuiEditMode;
import org.lwjgl.input.Keyboard;
import xaero.common.anim.OldAnimation;
import net.minecraftforge.client.GuiIngameForge;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xaero.common.effect.Effects;
import xaero.common.gui.GuiWaypoints;
import xaero.common.gui.GuiAddWaypoint;
import com.mojang.realmsclient.util.RealmsTasks;
import com.mojang.realmsclient.gui.screens.RealmsLongRunningMcoTaskScreen;
import net.minecraft.client.gui.GuiScreenRealmsProxy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiMainMenu;
import java.io.IOException;
import xaero.common.settings.ModSettings;
import net.minecraft.client.gui.GuiOptions;
import net.minecraftforge.client.event.GuiOpenEvent;
import com.mojang.realmsclient.dto.RealmsServer;
import java.lang.reflect.Field;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

public class ForgeEventHandler
{
    public static final RenderGameOverlayEvent.ElementType[] OVERLAY_LAYERS;
    private IXaeroMinimap modMain;
    private GuiScreen lastGuiOpen;
    private Field realmsTaskField;
    private Field realmsTaskServerField;
    private boolean crosshairDisabledByThisMod;
    public RealmsServer latestRealm;
    
    public ForgeEventHandler(final IXaeroMinimap modMain) {
        this.crosshairDisabledByThisMod = false;
        this.modMain = modMain;
    }
    
    @SubscribeEvent
    public void handleGuiOpenEvent(final GuiOpenEvent event) {
        if (event.getGui() instanceof GuiOptions) {
            if (!ModSettings.settingsButton) {
                return;
            }
            event.setGui((GuiScreen)this.modMain.getGuiHelper().getMyOptions());
            try {
                this.modMain.getSettings().saveSettings();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        if (event.getGui() instanceof GuiMainMenu || event.getGui() instanceof GuiMultiplayer) {
            this.modMain.getSettings().resetServerSettings();
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.getGui() instanceof GuiScreenRealmsProxy && ((GuiScreenRealmsProxy)event.getGui()).func_154321_a() instanceof RealmsLongRunningMcoTaskScreen) {
            try {
                if (this.realmsTaskField == null) {
                    (this.realmsTaskField = RealmsLongRunningMcoTaskScreen.class.getDeclaredField("task")).setAccessible(true);
                }
                if (this.realmsTaskServerField == null) {
                    (this.realmsTaskServerField = RealmsTasks.RealmsGetServerDetailsTask.class.getDeclaredField("server")).setAccessible(true);
                }
                final RealmsLongRunningMcoTaskScreen realmsTaskScreen = (RealmsLongRunningMcoTaskScreen)((GuiScreenRealmsProxy)event.getGui()).func_154321_a();
                final Object task = this.realmsTaskField.get(realmsTaskScreen);
                if (task instanceof RealmsTasks.RealmsGetServerDetailsTask) {
                    final RealmsTasks.RealmsGetServerDetailsTask realmsTask = (RealmsTasks.RealmsGetServerDetailsTask)task;
                    final RealmsServer realm = (RealmsServer)this.realmsTaskServerField.get(realmsTask);
                    if (realm != null && (this.latestRealm == null || realm.id != this.latestRealm.id)) {
                        this.latestRealm = realm;
                    }
                }
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        else if ((event.getGui() instanceof GuiAddWaypoint || event.getGui() instanceof GuiWaypoints) && (mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS) || mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_BENEFICIAL) || mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_HARMFUL))) {
            event.setGui((GuiScreen)null);
        }
        this.lastGuiOpen = event.getGui();
    }
    
    protected void handleRenderGameOverlayEventPreOverridable(final RenderGameOverlayEvent.Pre event) {
        if (event.getType() == ForgeEventHandler.OVERLAY_LAYERS[this.modMain.getSettings().renderLayerIndex]) {
            Minecraft.func_71410_x().field_71460_t.func_78478_c();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                this.modMain.getInterfaceRenderer().renderInterfaces(minimapSession, event.getPartialTicks());
                this.modMain.getInterfaces().getMinimapInterface().getWaypointsGuiRenderer().drawSetChange(minimapSession.getWaypointsManager(), event.getResolution());
                if (GuiIngameForge.renderCrosshairs && minimapSession.getMinimapProcessor().isEnlargedMap() && this.modMain.getSettings().centeredEnlarged) {
                    GuiIngameForge.renderCrosshairs = false;
                    this.crosshairDisabledByThisMod = true;
                }
            }
            OldAnimation.tick();
        }
    }
    
    @SubscribeEvent
    public void handleRenderGameOverlayEventPre(final RenderGameOverlayEvent.Pre event) {
        if (Keyboard.isKeyDown(1)) {
            GuiEditMode.cancel(this.modMain.getInterfaces());
        }
        this.handleRenderGameOverlayEventPreOverridable(event);
    }
    
    @SubscribeEvent
    protected void handleRenderGameOverlayEventPost(final RenderGameOverlayEvent.Post event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.POTION_ICONS) {
            final IPotionEffectsPushBox potionEffectsPushBox = this.modMain.getInterfaces().getPotionEffectPushBox();
            if (potionEffectsPushBox != null) {
                potionEffectsPushBox.setActive(true);
            }
        }
        if (event.getType() == RenderGameOverlayEvent.ElementType.ALL && this.crosshairDisabledByThisMod) {
            GuiIngameForge.renderCrosshairs = true;
            this.crosshairDisabledByThisMod = false;
        }
    }
    
    @SubscribeEvent
    public void handleClientSendChatEvent(final ClientChatEvent e) {
        if (e.getMessage().startsWith("xaero_waypoint_add:")) {
            final String[] args = e.getMessage().replaceAll("§.", "").split(":");
            e.setMessage("");
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            minimapSession.getWaypointSharing().onWaypointAdd(args);
        }
        else if (e.getMessage().equals("/xaero_tp_anyway")) {
            e.setMessage("");
            final XaeroMinimapSession minimapSession2 = XaeroMinimapSession.getCurrentSession();
            minimapSession2.getWaypointsManager().teleportAnyway();
        }
    }
    
    @SubscribeEvent
    public void handleClientChatReceivedEvent(final ClientChatReceivedEvent e) {
        if (e.getMessage() == null) {
            return;
        }
        final String text = e.getMessage().func_150254_d();
        if (text.contains("xaero_waypoint:") || text.contains("xaero-waypoint:")) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            minimapSession.getWaypointSharing().onWaypointReceived(text, e);
        }
        if (text.contains("§c §r§5 §r§1 §r§f")) {
            String code = text.substring(text.indexOf("f") + 1);
            code = code.replace("§", "").replace("r", "").replace(" ", "");
            this.modMain.getSettings().resetServerSettings();
            this.modMain.getSettings();
            ModSettings.serverSettings &= Integer.parseInt(code);
            System.out.println("Code: " + code);
        }
    }
    
    @SubscribeEvent
    public void handleDrawScreenEventPost(final GuiScreenEvent.DrawScreenEvent.Post event) {
        if (Patreon.needsNotification() && event.getGui() instanceof GuiMainMenu) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiWidgetUpdateAll(this.modMain));
        }
        else if (this.modMain.isOutdated()) {
            this.modMain.setOutdated(false);
        }
    }
    
    @SubscribeEvent
    public void handleTextureStitchEventPost(final TextureStitchEvent.Post event) {
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        if (minimapSession != null) {
            minimapSession.getMinimapProcessor().getMinimapWriter().setClearBlockColours(true);
        }
        this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().resetEntityIcons();
    }
    
    @SubscribeEvent
    public void onModelBakeEvent(final ModelBakeEvent event) {
        this.modMain.getInterfaces().getMinimapInterface().getMinimapFBORenderer().resetEntityIconsResources();
    }
    
    @SubscribeEvent
    public void handlePlayerSetSpawnEvent(final PlayerSetSpawnEvent event) {
        if (event.getEntityPlayer().field_70170_p instanceof WorldClient) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                minimapSession.getWaypointsManager().setCurrentSpawn(event.getNewSpawn());
            }
        }
    }
    
    public Object getLastGuiOpen() {
        return this.lastGuiOpen;
    }
    
    @SubscribeEvent
    public void worldUnload(final WorldEvent.Unload event) {
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        if (minimapSession != null) {
            final MinimapProcessor minimap = minimapSession.getMinimapProcessor();
            minimap.getEntityRadar().updateRadar(null, null, null, minimap);
        }
    }
    
    static {
        OVERLAY_LAYERS = new RenderGameOverlayEvent.ElementType[] { RenderGameOverlayEvent.ElementType.ALL, RenderGameOverlayEvent.ElementType.HELMET, RenderGameOverlayEvent.ElementType.HOTBAR, RenderGameOverlayEvent.ElementType.CROSSHAIRS, RenderGameOverlayEvent.ElementType.BOSSHEALTH, RenderGameOverlayEvent.ElementType.TEXT, RenderGameOverlayEvent.ElementType.POTION_ICONS, RenderGameOverlayEvent.ElementType.SUBTITLES, RenderGameOverlayEvent.ElementType.CHAT };
    }
}
