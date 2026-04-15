// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.DimensionType;
import net.minecraft.world.chunk.Chunk;
import xaero.common.minimap.MinimapRadar;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.client.resources.I18n;
import xaero.common.misc.OptimizedMath;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import xaero.common.interfaces.render.InterfaceRenderer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import xaero.common.settings.ModSettings;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.XaeroMinimapSession;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import xaero.common.minimap.waypoints.render.WaypointsGuiRenderer;
import xaero.common.minimap.MinimapInterface;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;

public abstract class MinimapRenderer
{
    public static final int black = -16777216;
    public static final int slime = -2142047936;
    protected IXaeroMinimap modMain;
    protected Minecraft mc;
    protected MinimapInterface minimapInterface;
    protected MinimapRendererHelper helper;
    protected WaypointsGuiRenderer waypointsGuiRenderer;
    private int lastMinimapSize;
    private ArrayList<String> underText;
    protected double zoom;
    private BlockPos.MutableBlockPos mutableBlockPos;
    
    public MinimapRenderer(final IXaeroMinimap modMain, final Minecraft mc, final WaypointsGuiRenderer waypointsGuiRenderer, final MinimapInterface minimapInterface) {
        this.zoom = 1.0;
        this.modMain = modMain;
        this.mc = mc;
        this.waypointsGuiRenderer = waypointsGuiRenderer;
        this.minimapInterface = minimapInterface;
        this.underText = new ArrayList<String>();
        this.helper = new MinimapRendererHelper();
        this.mutableBlockPos = new BlockPos.MutableBlockPos();
    }
    
    public float getEntityYaw(final Entity e, final float partial) {
        if (e == this.mc.field_71439_g) {
            return e.field_70177_z;
        }
        if (e instanceof EntityLivingBase) {
            return ((EntityLivingBase)e).field_70758_at + (((EntityLivingBase)e).field_70759_as - ((EntityLivingBase)e).field_70758_at) * partial;
        }
        return e.field_70126_B + (e.field_70177_z - e.field_70126_B) * partial;
    }
    
    public double getRenderAngle(final Entity player, final boolean lockedNorth, final float partial) {
        if (lockedNorth) {
            return 90.0;
        }
        return this.getActualAngle(player, partial);
    }
    
    public double getActualAngle(final Entity player, final float partial) {
        double rotation = this.getEntityYaw(player, partial);
        if (rotation < 0.0 || rotation > 360.0) {
            rotation %= 360.0;
        }
        double angle = 270.0 - rotation;
        if (angle < 0.0 || angle > 360.0) {
            angle %= 360.0;
        }
        return angle;
    }
    
    protected abstract void renderChunks(final XaeroMinimapSession p0, final MinimapProcessor p1, final int p2, final int p3, final float p4, final float p5, final int p6, final boolean p7, final boolean p8, final int p9, final double p10, final double p11, final boolean p12, final boolean p13, final ModSettings p14);
    
    public void renderMinimap(final XaeroMinimapSession minimapSession, final MinimapProcessor minimap, final int x, final int y, final int width, final int height, final int scale, final int size, final float partial) {
        final ModSettings settings = this.modMain.getSettings();
        if (settings.getMinimapSize(scale) != this.lastMinimapSize) {
            this.lastMinimapSize = settings.getMinimapSize(scale);
            minimap.setToResetImage(true);
        }
        minimap.getEntityRadar().setLastRenderViewEntity(this.mc.func_175606_aa());
        final ArrayList<String> underText = this.underText;
        final int mapSize = minimapSession.getMinimapProcessor().getMinimapSize(scale);
        int bufferSize = minimapSession.getMinimapProcessor().getMinimapBufferSize(mapSize);
        if (this.minimapInterface.usingFBO()) {
            bufferSize = minimap.getFBOBufferSize();
        }
        final float minimapScale = settings.getMinimapScale(scale);
        final float mapScale = scale / minimapScale;
        minimap.updateZoom();
        this.zoom = minimap.getMinimapZoom();
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_187425_g(3317, 4);
        GlStateManager.func_187425_g(3316, 0);
        GlStateManager.func_187425_g(3315, 0);
        GlStateManager.func_187425_g(3314, 0);
        float sizeFix = bufferSize / 512.0f;
        final int shape = settings.minimapShape;
        final boolean lockedNorth = settings.getLockNorth(mapSize / 2, shape);
        final double angle = Math.toRadians(this.getRenderAngle(this.mc.func_175606_aa(), lockedNorth, partial));
        final double ps = Math.sin(3.141592653589793 - angle);
        final double pc = Math.cos(3.141592653589793 - angle);
        final boolean useWorldMap = this.modMain.getSupportMods().shouldUseWorldMapChunks() && minimap.getMinimapWriter().getLoadedCaving() == -1 && minimap.getMinimapWriter().loadedLightOverlayType <= 0;
        final int lightLevel = (int)((1.0f - Math.min(1.0f, this.getSunBrightness())) * (minimap.getMinimapWriter().getLoadedLevels() - 1));
        final boolean cave = !useWorldMap && minimap.getMinimapWriter().getLoadedCaving() != -1;
        final boolean circleShape = shape == 1;
        this.renderChunks(minimapSession, minimap, mapSize, bufferSize, sizeFix, partial, lightLevel, useWorldMap, lockedNorth, shape, ps, pc, cave, circleShape, settings);
        if (this.minimapInterface.usingFBO()) {
            sizeFix = 1.0f;
        }
        GlStateManager.func_179098_w();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GL11.glScalef(1.0f / mapScale, 1.0f / mapScale, 1.0f);
        final int scaledX = (int)(x * mapScale);
        final int scaledY = (int)(y * mapScale);
        final int minimapFrameSize = (int)(mapSize / 2 / sizeFix);
        final int circleSides = Math.max(32, (int)Math.ceil(3.141592653589793 * (minimapFrameSize + 8) / 8.0));
        if (!circleShape) {
            this.getHelper().drawMyTexturedModalRect((float)(int)((scaledX + 9) / sizeFix), (float)(int)((scaledY + 9) / sizeFix), 0, 256 - minimapFrameSize, (float)minimapFrameSize, (float)minimapFrameSize, 256.0f);
        }
        else {
            this.getHelper().drawTexturedElipseInsideRectangle(circleSides, (float)(int)((scaledX + 9) / sizeFix), (float)(int)((scaledY + 9) / sizeFix), 0, 256 - minimapFrameSize, (float)minimapFrameSize, 256.0f);
        }
        if (!this.minimapInterface.usingFBO()) {
            GL11.glScalef(1.0f / sizeFix, 1.0f / sizeFix, 1.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        final int frameType = settings.minimapFrame;
        final boolean renderFrame = frameType < ModSettings.FRAME_OPTIONS.length - 1;
        final int frameTextureX = (frameType == 0) ? 0 : ((frameType == 1) ? 76 : 93);
        if (frameType > 0) {
            final int frameColor = ModSettings.COLORS[settings.minimapFrameColor];
            GlStateManager.func_179131_c((frameColor >> 16 & 0xFF) / 255.0f, (frameColor >> 8 & 0xFF) / 255.0f, (frameColor & 0xFF) / 255.0f, 1.0f);
        }
        final MinimapRendererHelper helper = this.getHelper();
        if (renderFrame && !circleShape) {
            final int rightCornerStartX = scaledX + 9 + mapSize / 2 + 4 - 17;
            final int bottomCornerStartY = scaledY + 9 + mapSize / 2 + 4 - 15;
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder vertexBuffer = tessellator.func_178180_c();
            vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)(scaledX + 9 - 4), (float)(scaledY + 9 - 4), frameTextureX, 0, 17, 15);
            helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)rightCornerStartX, (float)(scaledY + 9 - 4), frameTextureX, 15, 17, 15);
            helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)(scaledX + 9 - 4), (float)bottomCornerStartY, frameTextureX, 30, 17, 15);
            helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)rightCornerStartX, (float)bottomCornerStartY, frameTextureX, 45, 17, 15);
            final int horLineStartX = scaledX + 9 - 4 + 17;
            final int horLineWidth = rightCornerStartX - horLineStartX;
            for (int horLineLength = (int)Math.ceil(horLineWidth / 16.0), i = 0; i < horLineLength; ++i) {
                final int lineX = scaledX + 9 - 4 + 17 + i * 16;
                int lineW = 16;
                if (i == horLineLength - 1 && lineX + lineW > rightCornerStartX) {
                    lineW = rightCornerStartX - lineX;
                }
                helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)lineX, (float)(scaledY + 9 - 4), frameTextureX, 60, lineW, 4);
                helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)lineX, (float)(scaledY + 9 - 4 + mapSize / 2 + 9 - 5), frameTextureX, 64, lineW, 4);
            }
            final int verLineStartY = scaledY + 9 - 4 + 15;
            final int verLineHeight = bottomCornerStartY - verLineStartY;
            for (int vertLineLength = (int)Math.ceil(verLineHeight / 5.0), j = 0; j < vertLineLength; ++j) {
                final int lineY = scaledY + 9 - 4 + 15 + j * 5;
                int lineH = 5;
                if (j == vertLineLength - 1 && lineY + lineH > bottomCornerStartY) {
                    lineH = bottomCornerStartY - lineY;
                }
                helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)(scaledX + 9 - 4), (float)lineY, frameTextureX, 68, 4, lineH);
                helper.addTexturedRectToExistingBuffer(vertexBuffer, (float)(scaledX + 9 - 4 + mapSize / 2 + 9 - 5), (float)lineY, frameTextureX, 73, 4, lineH);
            }
            tessellator.func_78381_a();
        }
        else if (renderFrame) {
            helper.drawTexturedElipseInsideRectangleFrame(circleSides, 4.0f, (float)(scaledX + 9), (float)(scaledY + 9), frameTextureX + 1, 60, (float)(mapSize / 2), 4.0f, 256.0f);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(scaledX + 9), (float)(scaledY + 9), 0.0f);
        GlStateManager.func_179152_a(1.0f / minimapScale, 1.0f / minimapScale, 1.0f);
        final int halfFrame = (int)(mapSize * minimapScale / 2.0f / 2.0f);
        GlStateManager.func_179109_b((float)halfFrame, (float)halfFrame, 0.0f);
        final int specH;
        final int specW = specH = halfFrame + (int)(3.0f * minimapScale);
        final boolean safeMode = this instanceof MinimapSafeModeRenderer;
        final double playerX = minimap.getEntityRadar().getEntityX(this.mc.func_175606_aa(), partial);
        final double playerY = minimap.getEntityRadar().getEntityY(this.mc.func_175606_aa(), partial);
        final double playerZ = minimap.getEntityRadar().getEntityZ(this.mc.func_175606_aa(), partial);
        this.waypointsGuiRenderer.render(minimapSession, helper, playerX, playerY, playerZ, specW, specH, ps, pc, partial, this.zoom * minimapScale / 2.0, circleShape, minimapScale, safeMode);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179147_l();
        final boolean crosshairDisplayed = settings.mainEntityAs == 0 && !lockedNorth;
        if (crosshairDisplayed) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(scaledX + 9), (float)(scaledY + 9), 0.0f);
            GL11.glScalef(0.5f, 0.5f, 1.0f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179109_b((float)(mapSize / 2), (float)(mapSize / 2), 0.0f);
            GlStateManager.func_179120_a(775, 0, 1, 0);
            this.getHelper().drawMyColoredRect(-5.0f, -1.0f, 5.0f, 1.0f);
            this.getHelper().drawMyColoredRect(-1.0f, 3.0f, 1.0f, 5.0f);
            this.getHelper().drawMyColoredRect(-1.0f, -5.0f, 1.0f, -3.0f);
            GlStateManager.func_179112_b(770, 771);
            final int crosshairColor = minimap.getEntityRadar().getEntityColour((EntityPlayer)this.mc.field_71439_g, this.mc.func_175606_aa(), 0.0f, false, settings);
            GlStateManager.func_179131_c((crosshairColor >> 16 & 0xFF) / 255.0f, (crosshairColor >> 8 & 0xFF) / 255.0f, (crosshairColor & 0xFF) / 255.0f, 1.0f);
            this.getHelper().drawMyColoredRect(1.0f, -1.0f, 3.0f, 1.0f);
            this.getHelper().drawMyColoredRect(-3.0f, -1.0f, -1.0f, 1.0f);
            this.getHelper().drawMyColoredRect(-1.0f, 1.0f, 1.0f, 3.0f);
            this.getHelper().drawMyColoredRect(-1.0f, -3.0f, 1.0f, -1.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179098_w();
            GlStateManager.func_179147_l();
            GlStateManager.func_179121_F();
        }
        this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10241, 9729);
        final double centerX = 2 * scaledX + 18 + mapSize / 2;
        final double centerY = 2 * scaledY + 18 + mapSize / 2;
        GL11.glPushMatrix();
        GL11.glScalef(0.5f, 0.5f, 1.0f);
        GlStateManager.func_179137_b(centerX, centerY, 0.0);
        if (!safeMode && !crosshairDisplayed) {
            final Entity mainEntity = this.mc.func_175606_aa();
            final MinimapRadar radar = minimap.getEntityRadar();
            this.minimapInterface.getMinimapFBORenderer().renderMainEntityDot(minimap, (EntityPlayer)this.mc.field_71439_g, mainEntity, ps, pc, radar.getEntityX(mainEntity, partial), radar.getEntityZ(mainEntity, partial), partial, radar, lockedNorth, settings.getDotsStyle(), true, settings.debugEntityIcons, cave, settings.getDotNameScale(), settings);
        }
        GlStateManager.func_179147_l();
        if (lockedNorth || settings.mainEntityAs == 2) {
            final float arrowAngle = lockedNorth ? this.getEntityYaw(this.mc.func_175606_aa(), partial) : 180.0f;
            final float arrowOpacity = settings.playerArrowOpacity / 100.0f;
            if (arrowOpacity == 1.0f) {
                this.drawArrow(arrowAngle, 0.0, 1.0, 0.0f, 0.0f, 0.0f, 0.5f, settings);
            }
            float r;
            float g;
            float b;
            float a;
            if (settings.arrowColour != -1) {
                final float[] c = settings.arrowColours[settings.arrowColour];
                r = c[0];
                g = c[1];
                b = c[2];
                a = c[3];
            }
            else {
                final int rgb = minimap.getEntityRadar().getPlayerTeamColour((EntityPlayer)this.mc.field_71439_g);
                if (rgb != -1) {
                    r = (rgb >> 16 & 0xFF) / 255.0f;
                    g = (rgb >> 8 & 0xFF) / 255.0f;
                    b = (rgb & 0xFF) / 255.0f;
                    a = 1.0f;
                }
                else {
                    final float[] c2 = settings.arrowColours[0];
                    r = c2[0];
                    g = c2[1];
                    b = c2[2];
                    a = c2[3];
                }
            }
            a *= arrowOpacity;
            this.drawArrow(arrowAngle, 0.0, 0.0, r, g, b, a, settings);
        }
        GL11.glPopMatrix();
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10241, 9728);
        if (settings.getShowCoords()) {
            final int interfaceSize = size;
            String coords = OptimizedMath.myFloor(this.mc.func_175606_aa().field_70165_t) + ", " + OptimizedMath.myFloor(this.mc.func_175606_aa().field_70163_u) + ", " + OptimizedMath.myFloor(this.mc.func_175606_aa().field_70161_v);
            if (this.mc.field_71466_p.func_78256_a(coords) >= interfaceSize) {
                final String stringLevel = "" + OptimizedMath.myFloor(this.mc.func_175606_aa().field_70163_u);
                coords = OptimizedMath.myFloor(this.mc.func_175606_aa().field_70165_t) + ", " + OptimizedMath.myFloor(this.mc.func_175606_aa().field_70161_v);
                underText.add(coords);
                underText.add(stringLevel);
            }
            else {
                underText.add(coords);
            }
        }
        final int playerBlockX = OptimizedMath.myFloor(this.mc.func_175606_aa().field_70165_t);
        final int playerBlockY = OptimizedMath.myFloor(this.mc.func_175606_aa().func_174813_aQ().field_72338_b);
        final int playerBlockZ = OptimizedMath.myFloor(this.mc.func_175606_aa().field_70161_v);
        final BlockPos pos = (BlockPos)this.mutableBlockPos.func_181079_c(playerBlockX, playerBlockY, playerBlockZ);
        final Chunk chunk = this.mc.field_71441_e.func_175726_f(pos);
        if (settings.showDimensionName) {
            final int dimensionId = this.mc.field_71441_e.field_73011_w.getDimension();
            final DimensionType dimensionType = this.mc.field_71441_e.field_73011_w.func_186058_p();
            if (dimensionType != null) {
                final String dimensionName = String.format("%s (%d)", dimensionType.func_186065_b(), dimensionId);
                underText.add(dimensionName);
            }
        }
        if (settings.showBiome) {
            final Biome biome = chunk.func_177411_a(pos, this.mc.field_71441_e.func_72959_q());
            final String biomeText = (biome == null) ? I18n.func_135052_a("gui.xaero_unknown_biome", new Object[0]) : biome.func_185359_l();
            this.addLineWordsUnderMinimap(underText, size, biomeText);
        }
        if (settings.showLightLevel > 0) {
            int playerBlockLightLevel = 0;
            int playerSkyLightLevel = 0;
            final boolean lightFetchable = playerBlockY >= 0 && playerBlockY < 256;
            if (settings.showLightLevel == 1 || settings.showLightLevel == 3) {
                playerBlockLightLevel = (lightFetchable ? chunk.func_177413_a(EnumSkyBlock.BLOCK, pos) : 0);
            }
            if (settings.showLightLevel == 2 || settings.showLightLevel == 3) {
                playerSkyLightLevel = (lightFetchable ? chunk.func_177413_a(EnumSkyBlock.SKY, pos) : 15);
            }
            underText.add(I18n.func_135052_a("gui.xaero_light_value", new Object[] { Math.max(playerBlockLightLevel, playerSkyLightLevel) }));
        }
        if (settings.showTime != 0) {
            final long totalTime = 6000L + this.mc.field_71441_e.func_72820_D();
            final int dayNumber = (int)(totalTime / 24000L) + 1;
            final int dayTimeSinceMidnight = (int)(totalTime % 24000L);
            int timeHours = dayTimeSinceMidnight / 1000;
            final int minutes = (int)(dayTimeSinceMidnight % 1000 / 1000.0 * 60.0);
            if ((settings.showTime - 1) % 2 == 0) {
                if (settings.showTime < 3) {
                    underText.add(I18n.func_135052_a("gui.xaero_day", new Object[0]) + String.format(" %d, %02d:%02d", dayNumber, timeHours, minutes));
                }
                else {
                    underText.add(String.format("%02d:%02d", timeHours, minutes));
                }
            }
            else {
                String half = "AM";
                if (timeHours >= 12) {
                    timeHours -= 12;
                    half = "PM";
                }
                if (timeHours == 0) {
                    timeHours = 12;
                }
                if (settings.showTime < 3) {
                    underText.add(I18n.func_135052_a("gui.xaero_day", new Object[0]) + String.format(" %d, %02d:%02d %s", dayNumber, timeHours, minutes, half));
                }
                else {
                    underText.add(String.format("%02d:%02d %s", timeHours, minutes, half));
                }
            }
        }
        if (minimap.getMinimapWriter().debugTotalTime) {
            underText.add(String.format("Min Time %d", minimap.getMinimapWriter().minTimeDebug));
            underText.add(String.format("Average %d", minimap.getMinimapWriter().averageTimeDebug));
            underText.add(String.format("Max Time %d", minimap.getMinimapWriter().maxTimeDebug));
        }
        if (settings.showAngles) {
            underText.add(String.format("%.1f / %.1f", MathHelper.func_76142_g(this.mc.func_175606_aa().field_70177_z), MathHelper.func_76142_g(this.mc.func_175606_aa().field_70125_A)));
        }
        if (settings.lightOverlayType > 0) {
            underText.add(I18n.func_135052_a("gui.xaero_light_overlay_status", new Object[0]));
        }
        this.drawTextUnderMinimap(underText, scaledX, scaledY, height, size, mapScale, settings);
        GL11.glScalef(mapScale, mapScale, 1.0f);
    }
    
    private void addLineWordsUnderMinimap(final ArrayList<String> underText, final int size, final String line) {
        if (this.mc.field_71466_p.func_78256_a(line) <= size) {
            underText.add(line);
        }
        else {
            final String[] words = line.split(" ");
            final StringBuilder lineBuilder = new StringBuilder();
            for (int i = 0; i < words.length; ++i) {
                final int wordStart = lineBuilder.length();
                if (i > 0) {
                    lineBuilder.append(' ');
                }
                lineBuilder.append(words[i]);
                if (i != 0) {
                    final int lineWidth = this.mc.field_71466_p.func_78256_a(lineBuilder.toString());
                    if (lineWidth > size) {
                        lineBuilder.delete(wordStart, lineBuilder.length());
                        underText.add(lineBuilder.toString());
                        lineBuilder.delete(0, lineBuilder.length());
                        lineBuilder.append(words[i]);
                    }
                }
            }
            underText.add(lineBuilder.toString());
        }
    }
    
    private void drawArrow(final float angle, final double arrowX, final double arrowY, final float r, final float g, final float b, final float a, final ModSettings settings) {
        GL11.glPushMatrix();
        GL11.glTranslated(arrowX, arrowY, 0.0);
        GlStateManager.func_179114_b(angle, 0.0f, 0.0f, 1.0f);
        GL11.glScaled(0.5 * settings.arrowScale, 0.5 * settings.arrowScale, 1.0);
        final int offsetY = -6;
        final int h = 28;
        final int ty = 0;
        GL11.glTranslated(-13.0, (double)offsetY, 0.0);
        GlStateManager.func_179131_c(r, g, b, a);
        this.mc.field_71456_v.func_73729_b(0, 0, 49, ty, 26, h);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }
    
    public void drawTextUnderMinimap(final ArrayList<String> underText, final int scaledX, final int scaledY, final int height, final int size, final float mapScale, final ModSettings settings) {
        final int interfaceSize = size;
        final int scaledHeight = (int)(height * mapScale);
        GlStateManager.func_179097_i();
        final int align = settings.minimapTextAlign;
        for (int i = 0; i < underText.size(); ++i) {
            final String s = underText.get(i);
            final int stringWidth = this.mc.field_71466_p.func_78256_a(s);
            final boolean under = scaledY + interfaceSize / 2 < scaledHeight / 2;
            final int stringY = scaledY + (under ? interfaceSize : -9) + i * 10 * (under ? 1 : -1);
            final int stringX = scaledX + ((align == 0) ? (interfaceSize / 2 - stringWidth / 2) : ((align == 1) ? 6 : (interfaceSize - 6 - stringWidth)));
            Minecraft.func_71410_x().field_71466_p.func_175063_a(s, (float)stringX, (float)stringY, -1);
        }
        underText.clear();
    }
    
    public double getZoom() {
        return this.zoom;
    }
    
    public void setZoom(final double zoom) {
        this.zoom = zoom;
    }
    
    private float getSunBrightness() {
        return MathHelper.func_76131_a(this.mc.field_71441_e.getSunBrightnessFactor(1.0f), 0.0f, 1.0f);
    }
    
    public MinimapRendererHelper getHelper() {
        return this.helper;
    }
}
