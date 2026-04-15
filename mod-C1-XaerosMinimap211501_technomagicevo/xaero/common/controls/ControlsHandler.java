// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.controls;

import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.misc.OptimizedMath;
import xaero.common.gui.GuiSlimeSeed;
import java.io.IOException;
import xaero.common.settings.ModOptions;
import xaero.common.effect.Effects;
import xaero.common.gui.GuiWaypoints;
import xaero.common.gui.ScreenBase;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.gui.GuiAddWaypoint;
import xaero.common.minimap.waypoints.Waypoint;
import java.util.ArrayList;
import xaero.common.settings.ModSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class ControlsHandler
{
    protected IXaeroMinimap modMain;
    protected XaeroMinimapSession minimapSession;
    protected WaypointsManager waypointsManager;
    protected MinimapProcessor minimap;
    
    public ControlsHandler(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.waypointsManager = minimapSession.getWaypointsManager();
        this.minimap = minimapSession.getMinimapProcessor();
    }
    
    public void setKeyState(final KeyBinding kb, final boolean pressed) {
        KeyBinding.func_74510_a(kb.func_151463_i(), pressed);
    }
    
    public boolean isDown(final KeyBinding kb) {
        return GameSettings.func_100015_a(kb);
    }
    
    public void keyDownPre(final KeyBinding kb) {
    }
    
    public void keyDownPost(final KeyBinding kb) {
    }
    
    public void keyDown(final KeyBinding kb, final boolean tickEnd, final boolean isRepeat) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (!tickEnd) {
            this.keyDownPre(kb);
            if (kb == ModSettings.newWaypoint && this.modMain.getSettings().waypointsGUI(this.waypointsManager)) {
                mc.func_147108_a((GuiScreen)new GuiAddWaypoint(this.modMain, this.waypointsManager, null, new ArrayList<Waypoint>(), this.waypointsManager.getCurrentContainerID().split("/")[0], this.waypointsManager.getCurrentWorld(), true));
            }
            if (kb == ModSettings.keyWaypoints && this.modMain.getSettings().waypointsGUI(this.waypointsManager)) {
                final GuiScreen current = mc.field_71462_r;
                final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
                mc.func_147108_a((GuiScreen)new GuiWaypoints(this.modMain, this.minimapSession, current, currentEscScreen));
            }
            if (kb == ModSettings.keyLargeMap) {
                this.minimapSession.getMinimapProcessor().setEnlargedMap(true);
                this.minimap.setToResetImage(true);
                this.minimap.instantZoom();
            }
            if (kb == ModSettings.keyToggleMap && !mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP) && !mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP_BENEFICIAL) && !mc.field_71439_g.func_70644_a(Effects.NO_MINIMAP_HARMFUL)) {
                try {
                    this.modMain.getSettings().setOptionValue(ModOptions.MINIMAP, 0);
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyToggleWaypoints) {
                try {
                    this.modMain.getSettings().setOptionValue(ModOptions.INGAME_WAYPOINTS, 0);
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyToggleMapWaypoints) {
                try {
                    this.modMain.getSettings().setOptionValue(ModOptions.WAYPOINTS, 0);
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyToggleSlimes) {
                try {
                    if (this.modMain.getSettings().customSlimeSeedNeeded(this.minimapSession) && this.modMain.getSettings().getBooleanValue(ModOptions.OPEN_SLIME_SETTINGS)) {
                        final GuiScreen current = mc.field_71462_r;
                        final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
                        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiSlimeSeed(this.modMain, this.waypointsManager, current, currentEscScreen));
                    }
                    else {
                        this.modMain.getSettings().slimeChunks = !this.modMain.getSettings().slimeChunks;
                        this.modMain.getSettings().saveSettings();
                    }
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyToggleGrid) {
                try {
                    this.modMain.getSettings().chunkGrid = -this.modMain.getSettings().chunkGrid - 1;
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyInstantWaypoint && !mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS) && !mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_BENEFICIAL) && !mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_HARMFUL)) {
                this.waypointsManager.createTemporaryWaypoints(this.waypointsManager.getCurrentWorld(), OptimizedMath.myFloor(mc.field_71439_g.field_70165_t), OptimizedMath.myFloor(mc.field_71439_g.field_70163_u), OptimizedMath.myFloor(mc.field_71439_g.field_70161_v));
            }
            if (kb == ModSettings.keySwitchSet) {
                final WaypointWorld currentWorld = this.waypointsManager.getCurrentWorld();
                if (currentWorld != null) {
                    final String[] keys = currentWorld.getSets().keySet().toArray(new String[0]);
                    for (int i = 0; i < keys.length; ++i) {
                        if (keys[i] != null && keys[i].equals(currentWorld.getCurrent())) {
                            currentWorld.setCurrent(keys[(i + 1) % keys.length]);
                            break;
                        }
                    }
                    this.waypointsManager.updateWaypoints();
                    this.waypointsManager.setChanged = System.currentTimeMillis();
                    try {
                        this.modMain.getSettings().saveWaypoints(currentWorld);
                    }
                    catch (final IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            if (kb == ModSettings.keyAllSets) {
                try {
                    this.modMain.getSettings().setOptionValue(ModOptions.WAYPOINTS_ALL_SETS, 0);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (kb == ModSettings.keyLightOverlay) {
                if (this.modMain.getSettings().lightOverlayType == 0) {
                    this.modMain.getSettings().lightOverlayType = 1;
                }
                else {
                    final ModSettings settings = this.modMain.getSettings();
                    settings.lightOverlayType *= -1;
                }
                try {
                    this.modMain.getSettings().saveSettings();
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            if (!this.minimapSession.getMinimapProcessor().isEnlargedMap() || !this.modMain.getSettings().zoomedOutEnlarged) {
                if (kb == ModSettings.keyBindZoom) {
                    try {
                        this.modMain.getSettings().setOptionValue(ModOptions.ZOOM, 1);
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
                if (kb == ModSettings.keyBindZoom1) {
                    final ModSettings settings2 = this.modMain.getSettings();
                    --settings2.zoom;
                    if (this.modMain.getSettings().zoom == -1) {
                        this.modMain.getSettings().zoom = this.modMain.getSettings().zooms.length - 1;
                    }
                    try {
                        this.modMain.getSettings().saveSettings();
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            this.keyDownPost(kb);
        }
    }
    
    public void keyUpPre(final KeyBinding kb) {
    }
    
    public void keyUpPost(final KeyBinding kb) {
    }
    
    public void keyUp(final KeyBinding kb, final boolean tickEnd) {
        if (!tickEnd) {
            this.keyUpPre(kb);
            if (kb == ModSettings.keyLargeMap) {
                this.minimapSession.getMinimapProcessor().setEnlargedMap(false);
                this.minimap.setToResetImage(true);
                this.minimap.instantZoom();
            }
            this.keyUpPost(kb);
        }
    }
}
