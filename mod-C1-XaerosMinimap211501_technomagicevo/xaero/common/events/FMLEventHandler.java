// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.events;

import net.minecraftforge.fml.common.gameevent.InputEvent;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.minimap.waypoints.WaypointSet;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.XaeroMinimapSession;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xaero.common.IXaeroMinimap;

public class FMLEventHandler
{
    private IXaeroMinimap modMain;
    
    public FMLEventHandler(final IXaeroMinimap modMain) {
        this.modMain = modMain;
    }
    
    @SubscribeEvent
    public void handleClientTickEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null) {
                final MinimapProcessor minimap = minimapSession.getMinimapProcessor();
                minimap.onClientTick();
            }
        }
    }
    
    @SubscribeEvent
    public void handlePlayerTickEvent(final TickEvent.PlayerTickEvent event) {
        if (event.side == Side.CLIENT && event.player == Minecraft.func_71410_x().field_71439_g) {
            try {
                final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
                if (minimapSession != null && event.phase == TickEvent.Phase.START) {
                    final MinimapProcessor minimap = minimapSession.getMinimapProcessor();
                    final WaypointsManager waypointsManager = minimapSession.getWaypointsManager();
                    waypointsManager.updateWorldIds();
                    minimap.onPlayerTick();
                    if (this.modMain.getSettings() != null && (this.modMain.getSettings().getDeathpoints() || this.modMain.getSettings().getShowWaypoints() || this.modMain.getSettings().getShowIngameWaypoints() || (this.modMain.getSupportMods().worldmap() && this.modMain.getSupportMods().worldmapSupport.getWorldMapWaypoints()))) {
                        waypointsManager.updateWaypoints();
                    }
                    else if (waypointsManager.getWaypoints() != null) {
                        waypointsManager.setWaypoints(null);
                    }
                    final Minecraft mc = Minecraft.func_71410_x();
                    minimapSession.getKeyEventHandler().handleEvents(mc, minimapSession);
                    this.playerTickPostOverridable(minimapSession);
                }
            }
            catch (final Throwable t) {
                this.modMain.getInterfaces().getMinimapInterface().setCrashedWith(t);
            }
        }
    }
    
    protected void playerTickPostOverridable(final XaeroMinimapSession minimapSession) {
    }
    
    @SubscribeEvent
    public void handleInputEvent(final InputEvent event) {
        if (Minecraft.func_71410_x().field_71439_g != null) {
            final Minecraft mc = Minecraft.func_71410_x();
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            if (minimapSession != null && mc.field_71462_r == null) {
                minimapSession.getKeyEventHandler().onKeyInput(mc, this.modMain, minimapSession);
            }
        }
    }
    
    @SubscribeEvent
    public void handleRenderTickEvent(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            this.modMain.getInterfaces().getMinimapInterface().checkCrashes();
            if (Minecraft.func_71410_x().field_71439_g != null) {
                final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
                if (minimapSession != null) {
                    final MinimapProcessor minimap = minimapSession.getMinimapProcessor();
                    minimap.setMainValues();
                    minimap.getMinimapWriter().onRender();
                }
            }
        }
    }
}
