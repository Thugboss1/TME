// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap;

import xaero.common.interfaces.InterfaceInstance;
import xaero.common.XaeroMinimapSession;
import xaero.common.settings.ModOptions;
import xaero.common.interfaces.InterfaceManager;
import xaero.common.minimap.render.MinimapSafeModeRenderer;
import xaero.common.minimap.render.MinimapFBORenderer;
import xaero.common.minimap.waypoints.render.WaypointsIngameRenderer;
import xaero.common.minimap.waypoints.render.WaypointsGuiRenderer;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;
import xaero.common.interfaces.Interface;

public class MinimapInterface extends Interface
{
    private IXaeroMinimap modMain;
    private Minecraft mc;
    private WaypointsGuiRenderer waypointsGuiRenderer;
    private WaypointsIngameRenderer waypointsIngameRenderer;
    private MinimapFBORenderer minimapFBORenderer;
    private Throwable crashedWith;
    private MinimapSafeModeRenderer minimapSafeModeRenderer;
    
    public MinimapInterface(final IXaeroMinimap modMain, final int id, final InterfaceManager interfaces) {
        super(interfaces, "gui.xaero_minimap", id, 128, 128, ModOptions.MINIMAP);
        this.mc = Minecraft.func_71410_x();
        this.modMain = modMain;
        this.waypointsGuiRenderer = new WaypointsGuiRenderer(modMain, this.mc);
        this.waypointsIngameRenderer = new WaypointsIngameRenderer(modMain, this.mc);
        this.minimapFBORenderer = new MinimapFBORenderer(modMain, this.mc, this.waypointsGuiRenderer, this);
        this.minimapSafeModeRenderer = new MinimapSafeModeRenderer(modMain, this.mc, this.waypointsGuiRenderer, this);
    }
    
    public Throwable getCrashedWith() {
        return this.crashedWith;
    }
    
    public void setCrashedWith(final Throwable crashedWith) {
        if (this.crashedWith == null) {
            this.crashedWith = crashedWith;
        }
    }
    
    public void checkCrashes() {
        if (this.crashedWith != null) {
            final Throwable crash = this.crashedWith;
            this.crashedWith = null;
            throw new RuntimeException("Xaero's Minimap (" + this.modMain.getVersionID() + ") has crashed! Please report here: bit.ly/XaeroMMIssues", crash);
        }
    }
    
    @Override
    public InterfaceInstance createInterfaceInstance(final XaeroMinimapSession minimapSession) {
        return new MinimapInterfaceInstance(this, this.modMain, minimapSession);
    }
    
    public WaypointsGuiRenderer getWaypointsGuiRenderer() {
        return this.waypointsGuiRenderer;
    }
    
    public WaypointsIngameRenderer getWaypointsIngameRenderer() {
        return this.waypointsIngameRenderer;
    }
    
    public MinimapFBORenderer getMinimapFBORenderer() {
        return this.minimapFBORenderer;
    }
    
    public MinimapSafeModeRenderer getMinimapSafeModeRenderer() {
        return this.minimapSafeModeRenderer;
    }
    
    public boolean usingFBO() {
        return this.getMinimapFBORenderer().isLoadedFBO() && !this.modMain.getSettings().mapSafeMode;
    }
}
