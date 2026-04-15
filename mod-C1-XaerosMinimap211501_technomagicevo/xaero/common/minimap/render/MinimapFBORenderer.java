// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.shader.Framebuffer;
import java.util.Iterator;
import xaero.common.minimap.MinimapRadar;
import net.minecraft.client.renderer.BufferBuilder;
import xaero.common.minimap.region.MinimapChunk;
import xaero.common.misc.Misc;
import xaero.common.interfaces.render.InterfaceRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL14;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.opengl.GL11;
import xaero.common.misc.OptimizedMath;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import xaero.common.settings.ModSettings;
import xaero.common.XaeroMinimapSession;
import xaero.common.minimap.render.radar.EntityIconPrerenderer;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.minimap.MinimapInterface;
import xaero.common.minimap.waypoints.render.WaypointsGuiRenderer;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;
import xaero.common.minimap.render.radar.EntityIconManager;
import xaero.common.graphics.ImprovedFramebuffer;

public class MinimapFBORenderer extends MinimapRenderer
{
    private ImprovedFramebuffer scalingFramebuffer;
    private ImprovedFramebuffer rotationFramebuffer;
    private EntityIconManager entityIconManager;
    private boolean triedFBO;
    private boolean loadedFBO;
    private boolean[] usableBoolean;
    
    public MinimapFBORenderer(final IXaeroMinimap modMain, final Minecraft mc, final WaypointsGuiRenderer waypointsGuiRenderer, final MinimapInterface minimapInterface) {
        super(modMain, mc, waypointsGuiRenderer, minimapInterface);
        this.usableBoolean = new boolean[1];
    }
    
    public void loadFrameBuffer(final MinimapProcessor minimapProcessor) {
        if (!minimapProcessor.canUseFrameBuffer()) {
            System.out.println("FBO mode not supported! Using minimap safe mode.");
        }
        else {
            this.scalingFramebuffer = new ImprovedFramebuffer(512, 512, false);
            (this.rotationFramebuffer = new ImprovedFramebuffer(512, 512, false)).func_147607_a(9729);
            this.loadedFBO = (this.scalingFramebuffer.field_147616_f != -1 && this.rotationFramebuffer.field_147616_f != -1);
            this.entityIconManager = new EntityIconManager(new EntityIconPrerenderer());
        }
        this.triedFBO = true;
    }
    
    @Override
    protected void renderChunks(final XaeroMinimapSession minimapSession, final MinimapProcessor minimap, final int mapSize, final int bufferSize, final float sizeFix, final float partial, final int lightLevel, final boolean useWorldMap, final boolean lockedNorth, final int shape, final double ps, final double pc, final boolean cave, final boolean circle, final ModSettings settings) {
        synchronized (minimap.getMinimapWriter()) {
            this.renderChunksToFBO(minimapSession, minimap, (EntityPlayer)this.mc.field_71439_g, this.mc.func_175606_aa(), bufferSize, mapSize, sizeFix, partial, lightLevel, true, useWorldMap, lockedNorth, shape, ps, pc, cave, circle);
        }
        Minecraft.func_71410_x().func_147110_a().func_147610_a(false);
        GlStateManager.func_179083_b(0, 0, Minecraft.func_71410_x().func_147110_a().field_147621_c, Minecraft.func_71410_x().func_147110_a().field_147618_d);
        this.rotationFramebuffer.func_147612_c();
    }
    
    public void renderChunksToFBO(final XaeroMinimapSession minimapSession, final MinimapProcessor minimap, final EntityPlayer player, final Entity renderEntity, final int bufferSize, final int viewW, final float sizeFix, final float partial, final int level, final boolean retryIfError, final boolean useWorldMap, final boolean lockedNorth, final int shape, final double ps, final double pc, final boolean cave, final boolean circle) {
        final ScaledResolution scaledRes = new ScaledResolution(this.mc);
        final double maxVisibleLength = (lockedNorth || shape == 1) ? viewW : (viewW * Math.sqrt(2.0));
        final double halfMaxVisibleLength = maxVisibleLength / 2.0;
        final double radiusBlocks = maxVisibleLength / 2.0 / this.zoom;
        final double playerX = minimap.getEntityRadar().getEntityX(renderEntity, partial);
        final double playerZ = minimap.getEntityRadar().getEntityZ(renderEntity, partial);
        final int xFloored = OptimizedMath.myFloor(playerX);
        final int zFloored = OptimizedMath.myFloor(playerZ);
        final int playerChunkX = xFloored >> 6;
        final int playerChunkZ = zFloored >> 6;
        final int offsetX = xFloored & 0x3F;
        final int offsetZ = zFloored & 0x3F;
        final boolean zooming = (int)this.zoom != this.zoom;
        this.scalingFramebuffer.func_147610_a(true);
        GL11.glClear(16640);
        GlStateManager.func_179098_w();
        RenderHelper.func_74518_a();
        long before = System.currentTimeMillis();
        GlStateManager.func_179086_m(256);
        GlStateManager.func_179128_n(5889);
        this.helper.defaultOrtho();
        GlStateManager.func_179128_n(5888);
        GL11.glPushMatrix();
        GlStateManager.func_179096_D();
        before = System.currentTimeMillis();
        double xInsidePixel = minimap.getEntityRadar().getEntityX(renderEntity, partial) - xFloored;
        if (xInsidePixel < 0.0) {
            ++xInsidePixel;
        }
        double zInsidePixel = minimap.getEntityRadar().getEntityZ(renderEntity, partial) - zFloored;
        if (zInsidePixel < 0.0) {
            ++zInsidePixel;
        }
        final float halfWView = viewW / 2.0f;
        final float angle = (float)(90.0 - this.getRenderAngle(renderEntity, lockedNorth, partial));
        GlStateManager.func_179147_l();
        GlStateManager.func_179109_b(256.0f, 256.0f, -2000.0f);
        GlStateManager.func_179139_a(this.zoom, this.zoom, 1.0);
        Gui.func_73734_a(-256, -256, 256, 256, -16777216);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        float chunkGridAlphaMultiplier = 1.0f;
        int minX = playerChunkX + (int)Math.floor((offsetX - radiusBlocks) / 64.0);
        int minZ = playerChunkZ + (int)Math.floor((offsetZ - radiusBlocks) / 64.0);
        int maxX = playerChunkX + (int)Math.floor((offsetX + 1 + radiusBlocks) / 64.0);
        int maxZ = playerChunkZ + (int)Math.floor((offsetZ + 1 + radiusBlocks) / 64.0);
        if (useWorldMap) {
            chunkGridAlphaMultiplier = this.modMain.getSupportMods().worldmapSupport.getMinimapBrightness();
            this.modMain.getSupportMods().worldmapSupport.drawMinimap(minimapSession, this.helper, xFloored, zFloored, minX, minZ, maxX, maxZ, zooming, this.zoom);
        }
        else if (minimap.getMinimapWriter().getLoadedBlocks() != null && level >= 0) {
            final int loadedLevels = minimap.getMinimapWriter().getLoadedLevels();
            chunkGridAlphaMultiplier = ((loadedLevels <= 1) ? 1.0f : (0.375f + 0.625f * (1.0f - level / (float)(loadedLevels - 1))));
            final int loadedMapChunkX = minimap.getMinimapWriter().getLoadedMapChunkX();
            final int loadedMapChunkZ = minimap.getMinimapWriter().getLoadedMapChunkZ();
            final int loadedWidth = minimap.getMinimapWriter().getLoadedBlocks().length;
            final boolean slimeChunks = this.modMain.getSettings().getSlimeChunks(minimapSession.getWaypointsManager());
            minX = Math.max(minX, loadedMapChunkX);
            minZ = Math.max(minZ, loadedMapChunkZ);
            maxX = Math.min(maxX, loadedMapChunkX + loadedWidth - 1);
            maxZ = Math.min(maxZ, loadedMapChunkZ + loadedWidth - 1);
            for (int X = minX; X <= maxX; ++X) {
                final int canvasX = X - minimap.getMinimapWriter().getLoadedMapChunkX();
                for (int Z = minZ; Z <= maxZ; ++Z) {
                    final int canvasZ = Z - minimap.getMinimapWriter().getLoadedMapChunkZ();
                    final MinimapChunk mchunk = minimap.getMinimapWriter().getLoadedBlocks()[canvasX][canvasZ];
                    if (mchunk != null) {
                        mchunk.bindTexture(level);
                        if (mchunk.isHasSomething() && level < mchunk.getLevelsBuffered()) {
                            if (mchunk.getGlTexture(level) != 0) {
                                if (!zooming) {
                                    GL11.glTexParameteri(3553, 10240, 9728);
                                }
                                else {
                                    GL11.glTexParameteri(3553, 10240, 9729);
                                }
                                final int drawX = (X - playerChunkX) * 64 - offsetX;
                                final int drawZ = (Z - playerChunkZ) * 64 - offsetZ;
                                GlStateManager.func_179147_l();
                                GL14.glBlendFuncSeparate(770, 771, 1, 771);
                                this.helper.drawMyTexturedModalRect((float)drawX, (float)drawZ, 0, 64, 64.0f, 64.0f, -64.0f, 64.0f);
                                GL11.glTexParameteri(3553, 10240, 9728);
                                if (slimeChunks) {
                                    for (int t = 0; t < 16; ++t) {
                                        if (mchunk.getTile(t % 4, t / 4) != null && mchunk.getTile(t % 4, t / 4).isSlimeChunk()) {
                                            final int slimeDrawX = drawX + 16 * (t % 4);
                                            final int slimeDrawZ = drawZ + 16 * (t / 4);
                                            Gui.func_73734_a(slimeDrawX, slimeDrawZ, slimeDrawX + 16, slimeDrawZ + 16, -2142047936);
                                        }
                                    }
                                }
                                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            }
                        }
                    }
                }
            }
            GL14.glBlendFuncSeparate(770, 771, 1, 0);
        }
        if (this.modMain.getSettings().chunkGrid > -1) {
            GlStateManager.func_179120_a(770, 771, 1, 771);
            final int grid = ModSettings.COLORS[this.modMain.getSettings().chunkGrid];
            final int r = grid >> 16 & 0xFF;
            final int g = grid >> 8 & 0xFF;
            final int b = grid & 0xFF;
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder vertexBuffer = tessellator.func_178180_c();
            vertexBuffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            float red = r / 255.0f;
            float green = g / 255.0f;
            float blue = b / 255.0f;
            final float alpha = 0.8f;
            final float colorMultiplier = chunkGridAlphaMultiplier;
            red *= colorMultiplier;
            green *= colorMultiplier;
            blue *= colorMultiplier;
            GlStateManager.func_187441_d(1.0f);
            final int bias = (int)Math.ceil(this.zoom);
            for (int X2 = minX; X2 <= maxX; ++X2) {
                final int drawX2 = (X2 - playerChunkX + 1) * 64 - offsetX;
                for (int i = 0; i < 4; ++i) {
                    final float lineX = drawX2 + (float)(-16 * i);
                    this.helper.addColoredLineToExistingBuffer(vertexBuffer, lineX, -(float)halfMaxVisibleLength, lineX, (float)halfMaxVisibleLength + bias, red, green, blue, alpha);
                }
            }
            for (int Z2 = minZ; Z2 <= maxZ; ++Z2) {
                final int drawZ2 = (Z2 - playerChunkZ + 1) * 64 - offsetZ;
                for (int i = 0; i < 4; ++i) {
                    final float lineZ = drawZ2 + (float)(-16 * i - 1.0 / this.zoom);
                    this.helper.addColoredLineToExistingBuffer(vertexBuffer, -(float)halfMaxVisibleLength, lineZ, (float)halfMaxVisibleLength + bias, lineZ, red, green, blue, alpha);
                }
            }
            tessellator.func_78381_a();
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
            GlStateManager.func_179120_a(770, 771, 1, 0);
        }
        this.scalingFramebuffer.func_147609_e();
        this.rotationFramebuffer.func_147610_a(false);
        GL11.glClear(16640);
        this.scalingFramebuffer.func_147612_c();
        GlStateManager.func_179096_D();
        if (this.modMain.getSettings().getAntiAliasing()) {
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10241, 9729);
        }
        else {
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10241, 9728);
        }
        GlStateManager.func_179109_b(halfWView, halfWView, -2980.0f);
        GL11.glPushMatrix();
        if (!lockedNorth) {
            GL11.glRotatef(-angle, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179137_b(-xInsidePixel * this.zoom, -zInsidePixel * this.zoom, 0.0);
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, (float)(this.modMain.getSettings().minimapOpacity / 100.0));
        this.helper.drawMyTexturedModalRect(-256.0f, -256.0f, 0, 0, 512.0f, 512.0f, 512.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
        before = System.currentTimeMillis();
        GlStateManager.func_179118_c();
        GlStateManager.func_179092_a(516, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179120_a(770, 771, 1, 1);
        GlStateManager.func_179143_c(519);
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179144_i(1);
        GlStateManager.func_179144_i(0);
        this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        if (this.modMain.getSettings().getSmoothDots()) {
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10241, 9729);
        }
        else {
            GL11.glTexParameteri(3553, 10240, 9728);
            GL11.glTexParameteri(3553, 10241, 9728);
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 771);
        final EntityPlayer p = player;
        final ModSettings settings = this.modMain.getSettings();
        final boolean smoothDots = settings.getSmoothDots();
        final boolean debugEntityIcons = settings.debugEntityIcons;
        final boolean debugEntityVariantIds = settings.debugEntityVariantIds;
        final boolean displayNameWhenIconFails = settings.displayNameWhenIconFails;
        final int dotsStyle = settings.getDotsStyle();
        final double dotNameScale = settings.getDotNameScale();
        final MinimapRadar minimapRadar = minimap.getEntityRadar();
        this.entityIconManager.allowPrerender();
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getEntitiesIterator(), ps, pc, playerX, playerZ, partial, settings.otherNames, 0, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getItemsIterator(), ps, pc, playerX, playerZ, partial, settings.itemNames, 0, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getLivingIterator(), ps, pc, playerX, playerZ, partial, settings.friendlyMobNames, settings.mobIcons, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getHostileIterator(), ps, pc, playerX, playerZ, partial, settings.hostileMobNames, settings.hostileIcons, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getLivingTamedIterator(), ps, pc, playerX, playerZ, partial, settings.tamedMobNames, settings.tamedIcons, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getPlayersIterator(), ps, pc, playerX, playerZ, partial, settings.playerNames, settings.playerIcons, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        this.renderEntityListToFBO(minimap, p, renderEntity, minimapRadar.getPlayersOtherTeamsIterator(), ps, pc, playerX, playerZ, partial, (settings.otherTeamsNames == 3) ? settings.playerNames : settings.otherTeamsNames, settings.playerIcons, minimapRadar, settings, lockedNorth, dotsStyle, smoothDots, debugEntityIcons, debugEntityVariantIds, cave, dotNameScale, displayNameWhenIconFails);
        if (settings.compassLocation == 1) {
            final int compassScale = settings.getCompassScale();
            this.waypointsGuiRenderer.drawCompass(this.helper, viewW / 2 - 7 - 3 * compassScale, viewW / 2 - 7 - 3 * compassScale, ps, pc, 1.0, circle, (float)compassScale, true);
        }
        this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10241, 9728);
        GlStateManager.func_179118_c();
        GlStateManager.func_179092_a(516, 0.1f);
        this.rotationFramebuffer.func_147609_e();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179128_n(5889);
        Misc.minecraftOrtho(scaledRes);
        GlStateManager.func_179128_n(5888);
        GL11.glPopMatrix();
    }
    
    public void renderEntityListToFBO(final MinimapProcessor minimap, final EntityPlayer p, final Entity renderEntity, final Iterator<Entity> iter, final double ps, final double pc, final double playerX, final double playerZ, final float partial, final int names, final int icons, final MinimapRadar minimapRadar, final ModSettings settings, final boolean lockedNorth, final int style, final boolean smooth, final boolean debug, final boolean debugEntityVariantIds, final boolean cave, final double dotNameScale, final boolean displayNameWhenIconFails) {
        final boolean alwaysNameTags = settings.alwaysEntityNametags;
        final boolean playerListPressed = this.mc.field_71474_y.field_74321_H.func_151470_d();
        final boolean namesForList = (names == 1 && playerListPressed) || names == 2;
        final boolean iconsForList = (icons == 1 && playerListPressed) || icons == 2;
        while (iter.hasNext()) {
            final Entity e = iter.next();
            if (renderEntity == e) {
                continue;
            }
            boolean name = namesForList;
            boolean icon = iconsForList;
            if (names == 3) {
                final int entityType = minimapRadar.getType(e, p, true);
                int fallbackNames = 0;
                if (entityType == 2) {
                    fallbackNames = settings.hostileMobNames;
                }
                else if (entityType == 3) {
                    fallbackNames = settings.friendlyMobNames;
                }
                name = ((fallbackNames == 1 && playerListPressed) || fallbackNames == 2);
            }
            if (icons == 3) {
                final int entityType = minimapRadar.getType(e, p, true);
                int fallbackIcons = 0;
                if (entityType == 2) {
                    fallbackIcons = settings.hostileIcons;
                }
                else if (entityType == 3) {
                    fallbackIcons = settings.mobIcons;
                }
                icon = ((fallbackIcons == 1 && playerListPressed) || fallbackIcons == 2);
            }
            if (!(e instanceof EntityPlayer)) {
                name = (name || (alwaysNameTags && e.func_145818_k_()));
            }
            this.renderEntityDotToFBO(minimap, p, renderEntity, e, ps, pc, playerX, playerZ, partial, name, icon, minimapRadar, lockedNorth, style, smooth, debug, debugEntityVariantIds, cave, dotNameScale, settings, displayNameWhenIconFails);
        }
    }
    
    public void renderEntityDotToFBO(final MinimapProcessor minimap, final EntityPlayer p, final Entity renderEntity, final Entity e, final double ps, final double pc, final double playerX, final double playerZ, final float partial, boolean name, boolean icon, final MinimapRadar minimapRadar, final boolean lockedNorth, final int style, final boolean smooth, final boolean debug, final boolean debugEntityVariantIds, final boolean cave, final double dotNameScale, final ModSettings settings, final boolean displayNameWhenIconFails) {
        if (!minimapRadar.shouldRenderEntity(e, renderEntity)) {
            return;
        }
        final double offx = minimapRadar.getEntityX(e, partial) - playerX;
        final double offz = minimapRadar.getEntityZ(e, partial) - playerZ;
        final float offh = (float)(renderEntity.field_70163_u - e.field_70163_u);
        GL11.glPushMatrix();
        final double zoomedOffX = offx * this.zoom;
        final double zoomedOffZ = offz * this.zoom;
        final double translateX = ps * zoomedOffX - pc * zoomedOffZ;
        final double translateY = pc * zoomedOffX + ps * zoomedOffZ;
        final int roundedX = (int)Math.round(translateX);
        final int roundedY = (int)Math.round(translateY);
        GlStateManager.func_179109_b((float)roundedX, (float)roundedY, 0.0f);
        int nameOffsetX = 0;
        int nameOffsetY = 0;
        GL11.glPushMatrix();
        final double headsScaleSetting = settings.headsScale;
        int entityHeadTexture = icon ? this.entityIconManager.getEntityHeadTexture(e, this.rotationFramebuffer, this.getHelper(), (float)headsScaleSetting, this.usableBoolean, debug, debugEntityVariantIds) : -1;
        if (entityHeadTexture == -2) {
            entityHeadTexture = -1;
            icon = false;
        }
        double dotsScale;
        if (entityHeadTexture != -1) {
            GlStateManager.func_179137_b(translateX - roundedX, translateY - roundedY, 0.0);
            dotsScale = headsScaleSetting;
            final double clampedScale = this.usableBoolean[0] ? dotsScale : Math.max(1.0, dotsScale);
            GL11.glScaled(clampedScale, clampedScale, 1.0);
            final float brightness = minimapRadar.getEntityBrightness(offh, settings);
            GlStateManager.func_179120_a(770, 771, 1, 771);
            GlStateManager.func_179144_i(entityHeadTexture);
            if (!cave) {
                GlStateManager.func_179131_c(brightness, brightness, brightness, 1.0f);
            }
            else {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, brightness);
            }
            this.helper.drawMyTexturedModalRect(-32.0f, -32.0f, 0, 0, 64.0f, 64.0f, 64.0f, 64.0f);
            this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        }
        else {
            if (icon && displayNameWhenIconFails) {
                name = true;
            }
            final int dotsSize = settings.dotsSize;
            dotsScale = 1.0 + 0.5 * (dotsSize - 1);
            final int color = minimapRadar.getEntityColour(p, e, offh, cave, settings);
            final float f = (color >> 16 & 0xFF) / 255.0f;
            final float f2 = (color >> 8 & 0xFF) / 255.0f;
            final float f3 = (color & 0xFF) / 255.0f;
            final float a = (color >> 24 & 0xFF) / 255.0f;
            GlStateManager.func_179131_c(f, f2, f3, a);
            this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
            GlStateManager.func_179120_a(770, 771, 1, 771);
            final double partialX = translateX - roundedX;
            final double partialY = translateY - roundedY;
            GlStateManager.func_179137_b(partialX, partialY, 0.0);
            int dotTextureX = 0;
            int dotTextureY = 0;
            int dotTextureW = 0;
            int dotTextureH = 0;
            float dotOffset = 0.0f;
            double dotActualScale = 1.0;
            if (style == 1) {
                if (smooth) {
                    dotTextureX = 1;
                    dotTextureY = 88;
                }
                else {
                    dotsScale = (int)dotsScale;
                    dotTextureX = 9;
                    dotTextureY = 77;
                }
                dotOffset = -3.5f;
                dotTextureH = (dotTextureW = 8);
                dotActualScale = dotsScale;
                GL11.glScaled(dotsScale, dotsScale, 1.0);
            }
            else {
                switch (dotsSize) {
                    case 1: {
                        dotOffset = -4.5f;
                        dotTextureY = 108;
                        dotTextureH = (dotTextureW = 9);
                        break;
                    }
                    case 3: {
                        dotOffset = -7.5f;
                        dotTextureY = 128;
                        dotTextureH = (dotTextureW = 15);
                        break;
                    }
                    case 4: {
                        dotOffset = -10.5f;
                        dotTextureY = 160;
                        dotTextureH = (dotTextureW = 21);
                        break;
                    }
                    default: {
                        dotOffset = -5.5f;
                        dotTextureY = 117;
                        dotTextureH = (dotTextureW = 11);
                        break;
                    }
                }
            }
            if (!smooth) {
                final double dotRadius = -dotOffset * dotActualScale;
                final double dotRadiusPartial = dotRadius - (int)dotRadius;
                nameOffsetX = ((partialX - dotRadiusPartial <= -0.5) ? -1 : 0);
                nameOffsetY = ((partialY - dotRadiusPartial < -0.5) ? -1 : 0);
            }
            this.helper.drawMyTexturedModalRect(dotOffset, dotOffset, dotTextureX, dotTextureY, (float)dotTextureW, (float)dotTextureH, 256.0f);
        }
        GL11.glPopMatrix();
        if (name) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179129_p();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            String entityName;
            if (e instanceof EntityItem) {
                final EntityItem ei = (EntityItem)e;
                entityName = ei.func_92059_d().func_82833_r();
            }
            else {
                entityName = e.func_174793_f().func_70005_c_();
            }
            final int nameW = this.mc.field_71466_p.func_78256_a(entityName);
            final int offsetY = (entityHeadTexture != -1) ? 11 : 5;
            GlStateManager.func_179109_b((float)nameOffsetX, (float)(nameOffsetY + Math.round(offsetY * dotsScale)), 0.0f);
            GL11.glScaled(dotNameScale, dotNameScale, 1.0);
            GlStateManager.func_179090_x();
            this.getHelper().drawMyColoredRect((float)(-nameW / 2 - 2), -1.0f, (float)(nameW / 2 + 1), 9.0f, 1509949440);
            GlStateManager.func_179098_w();
            this.mc.field_71466_p.func_78276_b(entityName, -nameW / 2, 0, -1);
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a(516, 0.0f);
            GlStateManager.func_179089_o();
            GlStateManager.func_179121_F();
            this.mc.func_110434_K().func_110577_a(InterfaceRenderer.guiTextures);
        }
        GL11.glPopMatrix();
    }
    
    public void deleteFramebuffers() {
        this.scalingFramebuffer.func_147608_a();
        this.rotationFramebuffer.func_147608_a();
        if (this.entityIconManager != null) {
            this.entityIconManager.reset();
        }
    }
    
    public boolean isLoadedFBO() {
        return this.loadedFBO;
    }
    
    public void setLoadedFBO(final boolean loadedFBO) {
        this.loadedFBO = loadedFBO;
    }
    
    public boolean isTriedFBO() {
        return this.triedFBO;
    }
    
    public void resetEntityIcons() {
        if (this.entityIconManager != null) {
            this.entityIconManager.reset();
        }
    }
    
    public void resetEntityIconsResources() {
        if (this.entityIconManager != null) {
            this.entityIconManager.resetResources();
        }
    }
    
    public void onEntityIconsModelPartRenderDetection(final ModelRenderer modelRenderer) {
        this.entityIconManager.onModelPartRenderDetection(modelRenderer);
    }
    
    public void renderMainEntityDot(final MinimapProcessor minimap, final EntityPlayer p, final Entity renderEntity, final double ps, final double pc, final double playerX, final double playerZ, final float partial, final MinimapRadar minimapRadar, final boolean lockedNorth, final int style, final boolean smooth, final boolean debug, final boolean cave, final double dotNameScale, final ModSettings settings) {
        this.renderEntityDotToFBO(minimap, p, renderEntity, renderEntity, ps, pc, playerX, playerZ, partial, false, false, minimapRadar, lockedNorth, style, smooth, debug, false, cave, dotNameScale, settings, false);
    }
}
