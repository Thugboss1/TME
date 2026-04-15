// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common;

import xaero.common.core.IXaeroMinimapClientPlayNetHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import xaero.common.core.XaeroMinimapCore;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import java.util.Iterator;
import java.util.HashMap;
import xaero.common.minimap.MinimapRadar;
import xaero.common.minimap.write.MinimapWriter;
import xaero.common.interfaces.InterfaceInstance;
import xaero.common.interfaces.Interface;
import java.util.Map;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.minimap.waypoints.render.WaypointsIngameRenderer;
import xaero.common.minimap.waypoints.render.WaypointsGuiRenderer;
import xaero.common.controls.event.KeyEventHandler;
import xaero.common.controls.ControlsHandler;
import xaero.common.minimap.waypoints.WaypointSharingHandler;
import xaero.common.minimap.waypoints.WaypointsManager;

public class XaeroMinimapSession
{
    protected IXaeroMinimap modMain;
    protected WaypointsManager waypointsManager;
    protected WaypointSharingHandler waypointSharing;
    protected ControlsHandler controls;
    protected KeyEventHandler keyEventHandler;
    protected WaypointsGuiRenderer waypointsGuiRenderer;
    protected WaypointsIngameRenderer waypointsIngameRenderer;
    protected MinimapProcessor minimap;
    protected Map<Interface, InterfaceInstance> interfaceInstances;
    private boolean usable;
    
    public XaeroMinimapSession(final IXaeroMinimap modMain) {
        this.modMain = modMain;
    }
    
    public void init() throws IOException {
        this.waypointsManager = new WaypointsManager(this.modMain, this);
        this.modMain.getSettings().loadWaypointsFromAllSources(this.waypointsManager);
        this.waypointSharing = new WaypointSharingHandler(this.modMain, this);
        this.keyEventHandler = new KeyEventHandler();
        final MinimapWriter minimapWriter = new MinimapWriter(this.modMain, this);
        final MinimapRadar entityRadar = new MinimapRadar(this.modMain, this);
        this.minimap = new MinimapProcessor(this.modMain, this, minimapWriter, entityRadar);
        this.interfaceInstances = new HashMap<Interface, InterfaceInstance>();
        final Iterator<Interface> interfaces = this.modMain.getInterfaces().getInterfaceIterator();
        while (interfaces.hasNext()) {
            final Interface inter = interfaces.next();
            this.interfaceInstances.put(inter, inter.createInterfaceInstance(this));
        }
        this.usable = true;
        System.out.println("New minimap session initialized!");
    }
    
    public void cleanup() {
        this.minimap.cleanup();
        final Iterator<Interface> interfaces = this.modMain.getInterfaces().getInterfaceIterator();
        while (interfaces.hasNext()) {
            final Interface inter = interfaces.next();
            this.interfaceInstances.get(inter).cleanup();
        }
        this.usable = false;
        System.out.println("Minimap session finalized.");
    }
    
    public WaypointsManager getWaypointsManager() {
        return this.waypointsManager;
    }
    
    public WaypointSharingHandler getWaypointSharing() {
        return this.waypointSharing;
    }
    
    public ControlsHandler getControls() {
        return this.controls;
    }
    
    public KeyEventHandler getKeyEventHandler() {
        return this.keyEventHandler;
    }
    
    public MinimapProcessor getMinimapProcessor() {
        return this.minimap;
    }
    
    public Map<Interface, InterfaceInstance> getInterfaceInstances() {
        return this.interfaceInstances;
    }
    
    public static XaeroMinimapSession getCurrentSession() {
        XaeroMinimapSession session = getForPlayer(Minecraft.func_71410_x().field_71439_g);
        if (session == null && XaeroMinimapCore.currentSession != null && XaeroMinimapCore.currentSession.usable) {
            session = XaeroMinimapCore.currentSession;
        }
        return session;
    }
    
    public static XaeroMinimapSession getForPlayer(final EntityPlayerSP player) {
        if (player == null || player.field_71174_a == null) {
            return null;
        }
        return ((IXaeroMinimapClientPlayNetHandler)player.field_71174_a).getXaero_minimapSession();
    }
}
