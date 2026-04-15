// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints.render;

import net.minecraft.client.gui.ScaledResolution;
import xaero.common.interfaces.render.InterfaceRenderer;
import net.minecraft.client.gui.Gui;
import xaero.common.settings.ModSettings;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraft.util.math.Vec3d;
import java.util.Hashtable;
import java.util.Collection;
import xaero.common.minimap.waypoints.WaypointSet;
import java.util.Map;
import xaero.common.effect.Effects;
import xaero.common.minimap.waypoints.WaypointsManager;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.minimap.render.MinimapRendererHelper;
import xaero.common.XaeroMinimapSession;
import java.util.ArrayList;
import java.util.function.Predicate;
import xaero.common.minimap.waypoints.Waypoint;
import java.util.List;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;

public class WaypointsGuiRenderer
{
    private IXaeroMinimap modMain;
    private Minecraft mc;
    private List<Waypoint> sortingList;
    private WaypointFilterParams filterParams;
    private Predicate<Waypoint> filter;
    
    public WaypointsGuiRenderer(final IXaeroMinimap modMain, final Minecraft mc) {
        this.modMain = modMain;
        this.mc = mc;
        this.sortingList = new ArrayList<Waypoint>();
        this.filterParams = new WaypointFilterParams();
        this.filter = new Predicate<Waypoint>() {
            @Override
            public boolean test(final Waypoint w) {
                final WaypointFilterParams filterParams = WaypointsGuiRenderer.this.filterParams;
                final boolean deathpoints = filterParams.deathpoints;
                if (w.isDisabled() || (w.getType() == 1 && !deathpoints)) {
                    return false;
                }
                final double offx = w.getX(filterParams.dimDiv) + 0.5 - filterParams.cameraX;
                final double offz = w.getZ(filterParams.dimDiv) + 0.5 - filterParams.cameraZ;
                final double distance = Math.sqrt(offx * offx + offz * offz);
                final double waypointsDistance = filterParams.waypointsDistance;
                return w.getType() != 0 || w.isGlobal() || waypointsDistance == 0.0 || distance <= waypointsDistance;
            }
        };
    }
    
    public void render(final XaeroMinimapSession minimapSession, final MinimapRendererHelper rendererHelper, final double playerX, final double playerY, final double playerZ, final int specW, final int specH, final double ps, final double pc, final float partial, final double zoom, final boolean circle, final float minimapScale, final boolean safeMode) {
        final WaypointsManager waypointsManager = minimapSession.getWaypointsManager();
        final double dimDiv = waypointsManager.getDimensionDivision(waypointsManager.getCurrentContainerID());
        GlStateManager.func_179097_i();
        GlStateManager.func_179141_d();
        Waypoint.RENDER_SORTING_POS = ActiveRenderInfo.getCameraPosition().func_72441_c(playerX, playerY, playerZ);
        if (this.modMain.getSettings().compassOverWaypoints) {
            this.drawWaypoints(rendererHelper, waypointsManager, playerX, playerZ, specW, specH, ps, pc, partial, dimDiv, zoom, circle, minimapScale);
            if (this.modMain.getSettings().compassLocation == 2 || safeMode) {
                this.drawCompass(rendererHelper, specW, specH, ps, pc, zoom, circle, minimapScale, false);
            }
        }
        else {
            if (this.modMain.getSettings().compassLocation == 2 || safeMode) {
                this.drawCompass(rendererHelper, specW, specH, ps, pc, zoom, circle, minimapScale, false);
            }
            this.drawWaypoints(rendererHelper, waypointsManager, playerX, playerZ, specW, specH, ps, pc, partial, dimDiv, zoom, circle, minimapScale);
        }
    }
    
    private void drawWaypoints(final MinimapRendererHelper rendererHelper, final WaypointsManager waypointsManager, final double playerX, final double playerZ, final int specW, final int specH, final double ps, final double pc, final float partial, final double dimDiv, final double zoom, final boolean circle, final float minimapScale) {
        if (this.mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS) || this.mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_BENEFICIAL) || this.mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_HARMFUL)) {
            return;
        }
        final List<Waypoint> sortingList = this.sortingList;
        sortingList.clear();
        if (this.modMain.getSettings().getShowWaypoints() && waypointsManager.getWaypoints() != null) {
            if (this.modMain.getSettings().renderAllSets) {
                final HashMap<String, WaypointSet> sets = waypointsManager.getCurrentWorld().getSets();
                for (final Map.Entry<String, WaypointSet> setEntry : sets.entrySet()) {
                    sortingList.addAll(setEntry.getValue().getList());
                }
            }
            else {
                sortingList.addAll(waypointsManager.getWaypoints().getList());
            }
        }
        final Hashtable<String, Hashtable<Integer, Waypoint>> customWaypoints = WaypointsManager.customWaypoints;
        if (this.modMain.getSettings().getShowWaypoints() && !customWaypoints.isEmpty()) {
            for (final Hashtable<Integer, Waypoint> modCustomWaypoints : customWaypoints.values()) {
                sortingList.addAll(modCustomWaypoints.values());
            }
        }
        this.filterParams.setParams(playerX, 0.0, playerZ, 0.0, 0.0, 0.0, null, dimDiv, this.modMain.getSettings().getDeathpoints(), this.modMain.getSettings().getMaxWaypointsDistance(), this.modMain.getSettings().waypointsDistanceMin, 0.0);
        final Iterator<Waypoint> iterator = sortingList.stream().filter((Predicate<? super Object>)this.filter).sorted().iterator();
        this.renderWaypointsIterator(iterator, playerX, playerZ, specW, specH, ps, pc, dimDiv, zoom, circle, minimapScale);
    }
    
    private void renderWaypointsIterator(final Iterator<Waypoint> iter, final double playerX, final double playerZ, final int specW, final int specH, final double ps, final double pc, final double dimDiv, final double zoom, final boolean circle, final float minimapScale) {
        while (iter.hasNext()) {
            final Waypoint w = iter.next();
            final double offx = w.getX(dimDiv) + 0.5 - playerX;
            final double offz = w.getZ(dimDiv) + 0.5 - playerZ;
            this.translatePosition(specW, specH, ps, pc, offx, offz, zoom, circle);
            GlStateManager.func_179152_a(minimapScale, minimapScale, 1.0f);
            this.drawIconOnGUI(w, this.modMain.getSettings(), 0, 0);
            GlStateManager.func_179121_F();
        }
    }
    
    public void drawCompass(final MinimapRendererHelper rendererHelper, final int specW, final int specH, final double ps, final double pc, final double zoom, final boolean circle, final float minimapScale, final boolean background) {
        if (this.modMain.getSettings().compassLocation == 0) {
            return;
        }
        final String[] nesw = { I18n.func_135052_a("gui.xaero_compass_north", new Object[0]), I18n.func_135052_a("gui.xaero_compass_east", new Object[0]), I18n.func_135052_a("gui.xaero_compass_south", new Object[0]), I18n.func_135052_a("gui.xaero_compass_west", new Object[0]) };
        final int color = ModSettings.COLORS[this.modMain.getSettings().compassColor];
        for (int i = 0; i < 4; ++i) {
            final double offx = (i == 0 || i == 2) ? 0.0 : ((i == 1) ? 10000 : -10000);
            final double offy = (i == 1 || i == 3) ? 0.0 : ((i == 2) ? 10000 : -10000);
            this.translatePosition(specW, specH, ps, pc, offx, offy, zoom, circle);
            GlStateManager.func_179152_a(minimapScale, minimapScale, 1.0f);
            GlStateManager.func_179097_i();
            final int halfW = this.mc.field_71466_p.func_78256_a(nesw[i]) / 2 - 1;
            if (background) {
                GlStateManager.func_179090_x();
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE);
                final int addedFrame = (halfW > 3) ? (halfW - 3) : 0;
                rendererHelper.drawMyColoredRect((float)(-4 - addedFrame), (float)(-4 - addedFrame), (float)(5 + addedFrame), (float)(5 + addedFrame), 0x90000000 | (color & 0xFFFFFF));
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                GlStateManager.func_179098_w();
            }
            Minecraft.func_71410_x().field_71466_p.func_78276_b(nesw[i], -halfW + 1, -2, color);
            Minecraft.func_71410_x().field_71466_p.func_78276_b(nesw[i], -halfW, -3, -1);
            GlStateManager.func_179121_F();
        }
    }
    
    public void translatePosition(final int specW, final int specH, final double ps, final double pc, final double offx, final double offy, final double zoom, final boolean circle) {
        final double Y = (pc * offx + ps * offy) * zoom;
        double borderedX;
        final double X = borderedX = (ps * offx - pc * offy) * zoom;
        double borderedY = Y;
        if (!circle) {
            if (borderedX > specW) {
                borderedX = specW;
                borderedY = Y * specW / X;
            }
            else if (borderedX < -specW) {
                borderedX = -specW;
                borderedY = -Y * specW / X;
            }
            if (borderedY > specH) {
                borderedY = specH;
                borderedX = X * specH / Y;
            }
            else if (borderedY < -specH) {
                borderedY = -specH;
                borderedX = -X * specH / Y;
            }
        }
        else {
            final double distSquared = borderedX * borderedX + borderedY * borderedY;
            final double maxDistSquared = specW * specW;
            if (distSquared > maxDistSquared) {
                final double scaleDown = Math.sqrt(maxDistSquared / distSquared);
                borderedX *= scaleDown;
                borderedY *= scaleDown;
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(Math.round(borderedX) - 1L), (float)(Math.round(borderedY) - 1L), 0.0f);
    }
    
    public void drawIconOnGUI(final Waypoint w, final ModSettings settings, final int drawX, final int drawY) {
        int c = ModSettings.COLORS[w.getColor()];
        final int r = c >> 16 & 0xFF;
        final int g = c >> 8 & 0xFF;
        final int b = c & 0xFF;
        final int a = (int)(255.0f * (settings.waypointOpacityMap / 100.0f));
        c = (a << 24 | r << 16 | g << 8 | b);
        final int j = (w.getType() == 1) ? 4 : (Minecraft.func_71410_x().field_71466_p.func_78256_a(w.getSymbol()) / 2);
        final int addedFrame = (j > 4) ? (j - 4) : 0;
        final int rectX1 = drawX - 4 - addedFrame;
        final int rectY1 = drawY - 4 - addedFrame;
        final int rectX2 = drawX + 5 + addedFrame;
        final int rectY2 = drawY + 5 + addedFrame;
        Gui.func_73734_a(rectX1, rectY1, rectX2, rectY2, c);
        if (w.getType() == 0) {
            GlStateManager.func_179097_i();
            Minecraft.func_71410_x().field_71466_p.func_175063_a(w.getSymbol(), (float)(drawX + 1 - j), (float)(drawY - 3), -1);
        }
        else if (w.getType() == 1) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
            GlStateManager.func_179131_c(0.2431f, 0.2431f, 0.2431f, 1.0f);
            Minecraft.func_71410_x().field_71456_v.func_73729_b(rectX1 + 1, rectY1 + 1, 0, 78, 9, 9);
            GlStateManager.func_179131_c(0.9882f, 0.9882f, 0.9882f, 1.0f);
            Minecraft.func_71410_x().field_71456_v.func_73729_b(rectX1, rectY1, 0, 78, 9, 9);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public void drawSetChange(final WaypointsManager waypointsManager, final ScaledResolution res) {
        if (waypointsManager.getWaypoints() != null && waypointsManager.setChanged != 0L) {
            final int passed = (int)(System.currentTimeMillis() - waypointsManager.setChanged);
            if (passed < 1500) {
                final int fadeTime = 300;
                final boolean fading = passed > 1500 - fadeTime;
                final int alpha = 3 + (int)(252.0f * (fading ? ((1500 - passed) / (float)fadeTime) : 1.0f));
                final int c = 0xFFFFFF | alpha << 24;
                GlStateManager.func_179097_i();
                Minecraft.func_71410_x().field_71456_v.func_73732_a(Minecraft.func_71410_x().field_71466_p, I18n.func_135052_a(waypointsManager.getWaypoints().getName(), new Object[0]), res.func_78326_a() / 2, res.func_78328_b() / 2 + 50, c);
                GlStateManager.func_179141_d();
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
            }
            else {
                waypointsManager.setChanged = 0L;
            }
        }
    }
}
