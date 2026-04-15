// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints.render;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import xaero.common.interfaces.render.InterfaceRenderer;
import xaero.common.settings.ModSettings;
import net.minecraft.client.renderer.entity.RenderManager;
import org.lwjgl.opengl.GL11;
import xaero.common.gui.GuiMisc;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.Hashtable;
import xaero.common.minimap.waypoints.WaypointsManager;
import java.util.Collection;
import xaero.common.minimap.waypoints.WaypointSet;
import java.util.Map;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.ActiveRenderInfo;
import xaero.common.effect.Effects;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.XaeroMinimapSession;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import java.util.function.Predicate;
import xaero.common.minimap.waypoints.Waypoint;
import java.util.List;
import xaero.common.IXaeroMinimap;

public class WaypointsIngameRenderer
{
    public static final float DEFAULT_SCALE = 0.8f;
    public static final float MINECRAFT_SCALE = 0.02666667f;
    private IXaeroMinimap modMain;
    private List<Waypoint> sortingList;
    private WaypointFilterParams filterParams;
    private Predicate<Waypoint> filter;
    
    public WaypointsIngameRenderer(final IXaeroMinimap modMain, final Minecraft mc) {
        this.modMain = modMain;
        this.sortingList = new ArrayList<Waypoint>();
        this.filterParams = new WaypointFilterParams();
        this.filter = new Predicate<Waypoint>() {
            @Override
            public boolean test(final Waypoint w) {
                final WaypointFilterParams filterParams = WaypointsIngameRenderer.this.filterParams;
                final boolean deathpoints = filterParams.deathpoints;
                if (w.isDisabled() || (w.getType() == 1 && !deathpoints)) {
                    return false;
                }
                final double wpRenderX = w.getX(filterParams.dimDiv) + 0.5 - filterParams.actualEntityX;
                double wpRenderY = w.getY() + 1.0 - filterParams.actualEntityY;
                if (!w.isYIncluded()) {
                    wpRenderY = (float)(filterParams.playerY - filterParams.actualEntityY) + 1.0f;
                }
                final double wpRenderZ = w.getZ(filterParams.dimDiv) + 0.5 - filterParams.actualEntityZ;
                final float offX = (float)(wpRenderX - filterParams.cameraX);
                final float offY = (float)(wpRenderY - filterParams.cameraY);
                final float offZ = (float)(wpRenderZ - filterParams.cameraZ);
                final double depth = offX * filterParams.lookVector.field_72450_a + offY * filterParams.lookVector.field_72448_b + offZ * filterParams.lookVector.field_72449_c;
                if (depth < 0.0) {
                    return false;
                }
                final double distance2D = Math.sqrt(offX * offX + offZ * offZ);
                final double waypointsDistance = filterParams.waypointsDistance;
                final double waypointsDistanceMin = filterParams.waypointsDistanceMin;
                return (w.getType() != 0 || w.isGlobal() || waypointsDistance == 0.0 || distance2D <= waypointsDistance) && (waypointsDistanceMin == 0.0 || distance2D >= waypointsDistanceMin);
            }
        };
    }
    
    public void render(final XaeroMinimapSession minimapSession, final float partial, final MinimapProcessor minimap) {
        if (this.modMain.getSettings().getShowIngameWaypoints()) {
            final Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS) || mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_BENEFICIAL) || mc.field_71439_g.func_70644_a(Effects.NO_WAYPOINTS_HARMFUL)) {
                return;
            }
            final FontRenderer fontrenderer = Minecraft.func_71410_x().field_71466_p;
            if (fontrenderer == null) {
                return;
            }
            final WaypointsManager waypointsManager = minimapSession.getWaypointsManager();
            final Entity entity = mc.func_175606_aa();
            final double actualEntityX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partial;
            final double actualEntityY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partial;
            final double actualEntityZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partial;
            final double smoothEntityY = minimap.getEntityRadar().getEntityY(entity, partial);
            final Vec3d cameraPos = ActiveRenderInfo.getCameraPosition();
            Waypoint.RENDER_SORTING_POS = cameraPos.func_72441_c(actualEntityX, actualEntityY, actualEntityZ);
            final double d3 = cameraPos.field_72450_a;
            final double d4 = cameraPos.field_72448_b;
            final double d5 = cameraPos.field_72449_c;
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder bufferbuilder = tessellator.func_178180_c();
            final boolean lookingBack = mc.field_71474_y.field_74320_O == 2;
            final float yaw = (lookingBack ? 0 : 180) + (float)(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * (double)partial);
            final float pitch = (lookingBack ? -1 : 1) * (float)(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * (double)partial);
            final double fov = mc.field_71474_y.field_74334_X;
            final int screenHeight = mc.field_71440_d;
            final float cameraAngleYaw = MathHelper.func_76142_g(yaw - 180.0f);
            final float cameraAnglePitch = MathHelper.func_76142_g(pitch);
            Vec3d lookVector = entity.func_70040_Z();
            if (lookingBack) {
                lookVector = lookVector.func_186678_a(-1.0);
            }
            final double clampDepth = this.modMain.getSettings().getWaypointsClampDepth(fov, screenHeight);
            final double dimDiv = waypointsManager.getDimensionDivision(waypointsManager.getCurrentContainerID());
            final List<Waypoint> sortingList = this.sortingList;
            sortingList.clear();
            if (waypointsManager.getWaypoints() != null) {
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
            if (!customWaypoints.isEmpty()) {
                for (final Hashtable<Integer, Waypoint> modCustomWaypoints : customWaypoints.values()) {
                    sortingList.addAll(modCustomWaypoints.values());
                }
            }
            if (!sortingList.isEmpty()) {
                this.filterParams.setParams(d3, d4, d5, actualEntityX, actualEntityY, actualEntityZ, lookVector, dimDiv, this.modMain.getSettings().getDeathpoints(), this.modMain.getSettings().getMaxWaypointsDistance(), this.modMain.getSettings().waypointsDistanceMin, smoothEntityY);
                final Stream<Waypoint> waypointStream = sortingList.stream().filter(this.filter).sorted();
                this.renderWaypointsIterator(waypointStream.iterator(), d3, d4, d5, entity, bufferbuilder, tessellator, dimDiv, actualEntityX, actualEntityY, actualEntityZ, smoothEntityY, fov, screenHeight, cameraAngleYaw, cameraAnglePitch, lookVector, clampDepth, fontrenderer);
            }
            RenderHelper.func_74520_c();
            RenderHelper.func_74518_a();
            GlStateManager.func_179126_j();
            GlStateManager.func_179132_a(true);
        }
    }
    
    private void renderWaypointsIterator(final Iterator<Waypoint> iter, final double d3, final double d4, final double d5, final Entity entity, final BufferBuilder bufferbuilder, final Tessellator tessellator, final double dimDiv, final double actualEntityX, final double actualEntityY, final double actualEntityZ, final double smoothEntityY, final double fov, final int screenHeight, final float cameraAngleYaw, final float cameraAnglePitch, final Vec3d lookVector, final double clampDepth, final FontRenderer fontrenderer) {
        while (iter.hasNext()) {
            final Waypoint w = iter.next();
            this.renderWaypointIngame(cameraAngleYaw, cameraAnglePitch, lookVector, w, this.modMain, clampDepth, d3, d4, d5, entity, bufferbuilder, tessellator, dimDiv, actualEntityX, actualEntityY, actualEntityZ, smoothEntityY, fontrenderer);
        }
    }
    
    private void renderWaypointIngame(final float cameraAngleYaw, final float cameraAnglePitch, final Vec3d lookVector, final Waypoint w, final IXaeroMinimap modMain, final double depthClamp, final double d3, final double d4, final double d5, final Entity entity, final BufferBuilder bufferBuilder, final Tessellator tessellator, final double dimDiv, final double actualEntityX, final double actualEntityY, final double actualEntityZ, final double smoothEntityY, final FontRenderer fontrenderer) {
        final double wpRenderX = w.getX(dimDiv) + 0.5 - actualEntityX;
        double wpRenderY = w.getY() + 1.0 - actualEntityY;
        if (!w.isYIncluded()) {
            wpRenderY = (float)(smoothEntityY - actualEntityY) + 1.0f;
        }
        final double wpRenderZ = w.getZ(dimDiv) + 0.5 - actualEntityZ;
        float offX = (float)(wpRenderX - d3);
        float offY = (float)(wpRenderY - d4);
        float offZ = (float)(wpRenderZ - d5);
        final double depth = offX * lookVector.field_72450_a + offY * lookVector.field_72448_b + offZ * lookVector.field_72449_c;
        final double correctOffX = wpRenderX;
        double correctOffY = actualEntityY - w.getY();
        if (!w.isYIncluded()) {
            correctOffY = 0.0;
        }
        final double correctOffZ = wpRenderZ;
        final double correctDistance = Math.sqrt(correctOffX * correctOffX + correctOffY * correctOffY + correctOffZ * correctOffZ);
        final double distance2D = Math.sqrt(offX * offX + offZ * offZ);
        final float originalOffY = offY;
        GlStateManager.func_179094_E();
        final float textSize = 1.0f;
        String name = w.getLocalizedName();
        String distanceText = "";
        boolean showDistance = false;
        float zoomer2 = 1.0f;
        if (depth > depthClamp) {
            final double maxDistance;
            final double renderDistance = maxDistance = Minecraft.func_71410_x().field_71474_y.field_151451_c * 16.0;
            if (depth > maxDistance) {
                zoomer2 = (float)(maxDistance / depthClamp);
                final float zoomer3 = (float)(maxDistance / depth);
                offX *= zoomer3;
                offY *= zoomer3;
                offY += entity.func_70047_e() * (1.0f - zoomer3);
                offZ *= zoomer3;
            }
            else {
                zoomer2 = (float)(depth / depthClamp);
            }
        }
        if (correctDistance > 20.0 || modMain.getSettings().alwaysShowDistance) {
            if (modMain.getSettings().distance == 1) {
                final float Z = (float)((offZ == 0.0f) ? 0.001 : offZ);
                float angle = (float)Math.toDegrees(Math.atan(-offX / Z));
                if (offZ < 0.0f) {
                    if (offX < 0.0f) {
                        angle += 180.0f;
                    }
                    else {
                        angle -= 180.0f;
                    }
                }
                final float offset = MathHelper.func_76142_g(angle - cameraAngleYaw);
                showDistance = (Math.abs(offset) < modMain.getSettings().lookingAtAngle);
                if (modMain.getSettings().lookingAtAngleVertical != 180) {
                    final float verticalAngle = (float)Math.toDegrees(Math.atan(-originalOffY / ((distance2D == 0.0) ? 1.0E-5 : distance2D)));
                    showDistance = (showDistance && Math.abs(verticalAngle - cameraAnglePitch) < modMain.getSettings().lookingAtAngleVertical);
                }
            }
            else if (modMain.getSettings().distance == 2) {
                showDistance = true;
            }
            if (showDistance) {
                distanceText = GuiMisc.simpleFormat.format(correctDistance) + "m";
                if (!modMain.getSettings().keepWaypointNames) {
                    name = "";
                }
            }
            else {
                name = "";
            }
        }
        GlStateManager.func_179137_b(d3 + offX, d4 + offY, d5 + offZ);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        final RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
        GlStateManager.func_179114_b(-renderManager.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(renderManager.field_78732_j * ((Minecraft.func_71410_x().field_71474_y.field_74320_O == 2) ? -1 : 1), 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(-0.02666667f, -0.02666667f, 1.0f);
        GlStateManager.func_179152_a(zoomer2, zoomer2, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179152_a(0.8f, 0.8f, 1.0f);
        this.drawIconInWorld(w, modMain.getSettings(), bufferBuilder, tessellator, fontrenderer, name, distanceText, textSize, showDistance);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    public void drawIconInWorld(final Waypoint w, final ModSettings settings, final BufferBuilder vertexBuffer, final Tessellator tessellator, final FontRenderer fontrenderer, String name, final String distance, float textSize, final boolean showDistance) {
        final double ingameScale = settings.waypointsIngameScale;
        final double distanceScale = settings.waypointsDistanceScale;
        final double nameScale = settings.waypointsNameScale;
        final int ingameOpacity = settings.waypointOpacityIngame;
        GlStateManager.func_179139_a(ingameScale, ingameScale, 1.0);
        int addedFrame = 0;
        if (Minecraft.func_71410_x().func_152349_b()) {
            textSize *= 1.5f;
        }
        final int c = ModSettings.COLORS[w.getColor()];
        final float l = (c >> 16 & 0xFF) / 255.0f;
        final float i1 = (c >> 8 & 0xFF) / 255.0f;
        final float j1 = (c & 0xFF) / 255.0f;
        if (w.getType() == 0) {
            GlStateManager.func_179152_a(textSize, textSize, textSize);
            final int s = fontrenderer.func_78256_a(w.getSymbol()) / 2;
            GlStateManager.func_179090_x();
            GlStateManager.func_179131_c(l, i1, j1, 133.3f * (ingameOpacity / 100.0f) / 255.0f);
            addedFrame = this.renderColorBackground(vertexBuffer, tessellator, addedFrame, s);
            GlStateManager.func_179098_w();
            fontrenderer.func_78276_b(w.getSymbol(), -s, -8, -1);
        }
        else if (w.getType() == 1) {
            GlStateManager.func_179131_c(l, i1, j1, 133.3f * (ingameOpacity / 100.0f) / 255.0f);
            GlStateManager.func_179090_x();
            addedFrame = this.renderColorBackground(vertexBuffer, tessellator, addedFrame, 4);
            GlStateManager.func_179098_w();
            Minecraft.func_71410_x().func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
            GlStateManager.func_179131_c(0.9882f, 0.9882f, 0.9882f, 1.0f);
            this.renderTexturedIcon(vertexBuffer, tessellator, addedFrame, 0, 78);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (!showDistance) {
                name = w.getLocalizedName();
            }
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        final boolean showingName = name.length() > 0;
        GlStateManager.func_179109_b(0.0f, (float)(1 + addedFrame), 0.0f);
        if (w.getType() != 0) {
            GlStateManager.func_179152_a(textSize, textSize, 1.0f);
        }
        if (showingName) {
            GlStateManager.func_179139_a(nameScale, nameScale, 1.0);
            final int t = fontrenderer.func_78256_a(name) / 2;
            fontrenderer.func_78276_b(name, -t, 0, -1);
            GlStateManager.func_179109_b(0.0f, 10.0f, 0.0f);
            GlStateManager.func_179139_a(1.0 / nameScale, 1.0 / nameScale, 1.0);
            GlStateManager.func_179147_l();
        }
        if (distance.length() > 0) {
            GlStateManager.func_179139_a(distanceScale, distanceScale, 1.0);
            final int t = fontrenderer.func_78256_a(distance) / 2;
            GlStateManager.func_179090_x();
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.3529412f);
            vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
            vertexBuffer.func_181662_b(-t - 2.0, 0.0, 0.0).func_181675_d();
            vertexBuffer.func_181662_b(-t - 2.0, 9.0, 0.0).func_181675_d();
            vertexBuffer.func_181662_b(t + 1.0, 9.0, 0.0).func_181675_d();
            vertexBuffer.func_181662_b(t + 1.0, 0.0, 0.0).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
            fontrenderer.func_78276_b(distance, -t, 1, -1);
        }
    }
    
    private int renderColorBackground(final BufferBuilder vertexBuffer, final Tessellator tessellator, int addedFrame, final int s) {
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        if (s > 4) {
            addedFrame = s - 4;
        }
        vertexBuffer.func_181662_b(-5.0 - addedFrame, -9.0 - addedFrame, 0.0).func_181675_d();
        vertexBuffer.func_181662_b(-5.0 - addedFrame, (double)addedFrame, 0.0).func_181675_d();
        vertexBuffer.func_181662_b(4.0 + addedFrame, (double)addedFrame, 0.0).func_181675_d();
        vertexBuffer.func_181662_b(4.0 + addedFrame, -9.0 - addedFrame, 0.0).func_181675_d();
        tessellator.func_78381_a();
        return addedFrame;
    }
    
    private void renderTexturedIcon(final BufferBuilder vertexBuffer, final Tessellator tessellator, final int addedFrame, final int textureX, final int textureY) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexBuffer.func_181662_b(-5.0 - addedFrame, -9.0 - addedFrame, 0.0).func_187315_a((double)(textureX * f), (double)(textureY * f2)).func_181675_d();
        vertexBuffer.func_181662_b(-5.0 - addedFrame, (double)addedFrame, 0.0).func_187315_a((double)(textureX * f), (double)((textureY + 9 + addedFrame * 2) * f2)).func_181675_d();
        vertexBuffer.func_181662_b(4.0 + addedFrame, (double)addedFrame, 0.0).func_187315_a((double)((textureX + 9 + addedFrame * 2) * f), (double)((textureY + 9 + addedFrame * 2) * f2)).func_181675_d();
        vertexBuffer.func_181662_b(4.0 + addedFrame, -9.0 - addedFrame, 0.0).func_187315_a((double)((textureX + 9 + addedFrame * 2) * f), (double)(textureY * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
}
