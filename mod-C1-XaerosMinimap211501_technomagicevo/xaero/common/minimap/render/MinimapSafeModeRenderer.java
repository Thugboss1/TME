// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render;

import xaero.common.minimap.region.MinimapTile;
import xaero.common.minimap.region.MinimapChunk;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import java.util.Iterator;
import java.nio.ByteBuffer;
import xaero.common.minimap.waypoints.WaypointsManager;
import java.nio.Buffer;
import xaero.common.misc.BufferCompatibilityFix;
import xaero.common.misc.OptimizedMath;
import xaero.common.settings.ModSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.XaeroMinimapSession;
import xaero.common.minimap.MinimapInterface;
import xaero.common.minimap.waypoints.render.WaypointsGuiRenderer;
import net.minecraft.client.Minecraft;
import xaero.common.IXaeroMinimap;
import xaero.common.graphics.MinimapTexture;
import net.minecraft.util.ResourceLocation;

public class MinimapSafeModeRenderer extends MinimapRenderer
{
    private static final ResourceLocation mapTextures;
    private byte[] bytes;
    private byte drawYState;
    private final int[] tempColor;
    private MinimapTexture mapTexture;
    
    public MinimapSafeModeRenderer(final IXaeroMinimap modMain, final Minecraft mc, final WaypointsGuiRenderer waypointsGuiRenderer, final MinimapInterface minimapInterface) {
        super(modMain, mc, waypointsGuiRenderer, minimapInterface);
        this.tempColor = new int[3];
        this.mapTexture = new MinimapTexture(MinimapSafeModeRenderer.mapTextures);
    }
    
    public void updateMapFrameSafeMode(final XaeroMinimapSession minimapSession, final MinimapProcessor minimap, final EntityPlayer player, final Entity renderEntity, final int bufferSize, final int mapW, final float partial, final int level, final boolean lockedNorth, final int shape, final double ps, final double pc, final boolean cave, final ModSettings settings) {
        if (level < 0) {
            return;
        }
        final EntityPlayer p = player;
        final long before = System.currentTimeMillis();
        if (minimap.isToResetImage()) {
            this.bytes = new byte[bufferSize * bufferSize * 3];
            minimap.setToResetImage(false);
        }
        final boolean motionBlur = Minecraft.func_175610_ah() >= 35;
        final int increaseY = motionBlur ? 2 : 1;
        final int mapH = mapW;
        final int halfW = mapW / 2;
        final int halfH = mapH / 2;
        final double halfWZoomed = halfW / this.zoom;
        final double halfHZoomed = halfH / this.zoom;
        byte currentState = this.drawYState;
        final double playerX = minimap.getEntityRadar().getEntityX(renderEntity, partial);
        final double playerZ = minimap.getEntityRadar().getEntityZ(renderEntity, partial);
        final WaypointsManager waypointsManager = minimapSession.getWaypointsManager();
        for (int currentX = 0; currentX < mapW; ++currentX) {
            final double currentXZoomed = (currentX + 0.5) / this.zoom;
            final double offx = currentXZoomed - halfWZoomed;
            final double psx = ps * offx;
            final double pcx = pc * offx;
            for (int currentY = motionBlur ? currentState : 0; currentY < mapH; currentY += increaseY) {
                final double offy = (currentY + 0.5) / this.zoom - halfHZoomed;
                this.getLoadedBlockColor(waypointsManager, minimap, this.tempColor, OptimizedMath.myFloor(playerX + psx + pc * offy), OptimizedMath.myFloor(playerZ + ps * offy - pcx), level);
                this.getHelper().putColor(this.bytes, currentX, bufferSize - 1 - currentY, this.tempColor[0], this.tempColor[1], this.tempColor[2], bufferSize);
            }
            currentState = (byte)((currentState != 1) ? 1 : 0);
        }
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getEntitiesIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getItemsIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getHostileIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getLivingIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getLivingTamedIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getPlayersIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        this.renderEntityListSafeMode(minimap, p, renderEntity, minimap.getEntityRadar().getPlayersOtherTeamsIterator(), pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        if (this.modMain.getSettings().mainEntityAs == 1) {
            this.renderEntityDotSafeMode(minimap, p, renderEntity, renderEntity, pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings);
        }
        this.drawYState = (byte)((this.drawYState != 1) ? 1 : 0);
        final ByteBuffer buffer = this.mapTexture.buffer;
        BufferCompatibilityFix.clear(buffer);
        buffer.put(this.bytes);
        BufferCompatibilityFix.flip(buffer);
    }
    
    public void renderEntityListSafeMode(final MinimapProcessor minimap, final EntityPlayer p, final Entity renderEntity, final Iterator<Entity> iter, final double pc, final double ps, final int mapW, final int bufferSize, final int halfW, final int halfH, final double playerX, final double playerZ, final float partial, final boolean cave, final ModSettings settings) {
        while (iter.hasNext()) {
            final Entity e = iter.next();
            if (renderEntity == e) {
                continue;
            }
            if (!this.renderEntityDotSafeMode(minimap, p, renderEntity, e, pc, ps, mapW, bufferSize, halfW, halfH, playerX, playerZ, partial, cave, settings)) {
                continue;
            }
        }
    }
    
    public boolean renderEntityDotSafeMode(final MinimapProcessor minimap, final EntityPlayer p, final Entity renderEntity, final Entity e, final double pc, final double ps, final int mapW, final int bufferSize, final int halfW, final int halfH, final double playerX, final double playerZ, final float partial, final boolean cave, final ModSettings settings) {
        if (!minimap.getEntityRadar().shouldRenderEntity(e, renderEntity)) {
            return false;
        }
        final double offx = minimap.getEntityRadar().getEntityX(e, partial) - playerX;
        final double offz = minimap.getEntityRadar().getEntityZ(e, partial) - playerZ;
        final float offh = (float)(renderEntity.field_70163_u - e.field_70163_u);
        final double Z = pc * offx + ps * offz;
        final double X = ps * offx - pc * offz;
        final double drawXDouble = halfW + X * this.zoom;
        final double drawYDouble = halfH + Z * this.zoom;
        final float drawLeft = (float)drawXDouble - 2.5f;
        final float drawTop = (float)drawYDouble - 2.5f;
        final int drawX = mapW - Math.round(mapW - drawLeft) + 2;
        final int drawY = Math.round(drawTop) + 2;
        final int color = minimap.getEntityRadar().getEntityColour(p, e, offh, false, settings);
        for (int a = drawX - 2; a < drawX + 4; ++a) {
            if (a >= 0) {
                if (a <= mapW) {
                    for (int b = drawY - 2; b < drawY + 4; ++b) {
                        if (b >= 0) {
                            if (b <= mapW) {
                                if (((a != drawX - 2 && a != drawX + 3) || (b != drawY - 2 && b != drawY + 3)) && (a != drawX + 2 || b != drawY - 2) && (a != drawX + 3 || b != drawY - 1) && (a != drawX - 2 || b != drawY + 2)) {
                                    if (a != drawX - 1 || b != drawY + 3) {
                                        if (a == drawX + 3 || b == drawY + 3 || (a == drawX + 2 && b == drawY + 2)) {
                                            this.getHelper().putColor(this.bytes, a, bufferSize - 1 - b, 0, 0, 0, bufferSize);
                                        }
                                        else {
                                            this.getHelper().putColor(this.bytes, a, bufferSize - 1 - b, color >> 16 & 0xFF, color >> 8 & 0xFF, color & 0xFF, bufferSize);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    protected void renderChunks(final XaeroMinimapSession minimapSession, final MinimapProcessor minimap, final int mapSize, final int bufferSize, final float sizeFix, final float partial, final int lightLevel, final boolean useWorldMap, final boolean lockedNorth, final int shape, final double ps, final double pc, final boolean cave, final boolean circle, final ModSettings settings) {
        this.updateMapFrameSafeMode(minimapSession, minimap, (EntityPlayer)this.mc.field_71439_g, this.mc.func_175606_aa(), bufferSize, mapSize, partial, lightLevel, lockedNorth, shape, ps, pc, cave, settings);
        GL11.glScalef(sizeFix, sizeFix, 1.0f);
        try {
            this.getHelper().bindTextureBuffer(this.mapTexture.buffer, bufferSize, bufferSize, this.mapTexture.func_110552_b());
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, (float)(this.modMain.getSettings().minimapOpacity / 100.0));
        }
        catch (final Throwable e) {
            this.minimapInterface.setCrashedWith(e);
        }
    }
    
    private void getLoadedBlockColor(final WaypointsManager waypointsManager, final MinimapProcessor minimap, final int[] result, final int par1, final int par2, final int level) {
        final int tileX = par1 >> 4;
        final int tileZ = par2 >> 4;
        final int chunkX = (tileX >> 2) - minimap.getMinimapWriter().getLoadedMapChunkX();
        final int chunkZ = (tileZ >> 2) - minimap.getMinimapWriter().getLoadedMapChunkZ();
        if (minimap.getMinimapWriter().getLoadedBlocks() == null || chunkX < 0 || chunkX >= minimap.getMinimapWriter().getLoadedBlocks().length || chunkZ < 0 || chunkZ >= minimap.getMinimapWriter().getLoadedBlocks().length) {
            final int n = 0;
            final int n2 = 1;
            final int n3 = 2;
            final int n4 = 1;
            result[n3] = n4;
            result[n] = (result[n2] = n4);
            return;
        }
        try {
            final MinimapChunk current = minimap.getMinimapWriter().getLoadedBlocks()[chunkX][chunkZ];
            if (current != null) {
                final MinimapTile tile = current.getTile(tileX & 0x3, tileZ & 0x3);
                if (tile != null) {
                    final int insideX = par1 & 0xF;
                    final int insideZ = par2 & 0xF;
                    this.chunkOverlay(waypointsManager, result, tile.getRed(level, insideX, insideZ), tile.getGreen(level, insideX, insideZ), tile.getBlue(level, insideX, insideZ), tile);
                    return;
                }
            }
        }
        catch (final ArrayIndexOutOfBoundsException ex) {}
        final int n5 = 0;
        final int n6 = 1;
        final int n7 = 2;
        final int n8 = 1;
        result[n7] = n8;
        result[n5] = (result[n6] = n8);
    }
    
    private void chunkOverlay(final WaypointsManager waypointsManager, final int[] result, final int red, final int green, final int blue, final MinimapTile c) {
        if (this.modMain.getSettings().getSlimeChunks(waypointsManager) && c.isSlimeChunk()) {
            this.getHelper().slimeOverlay(result, red, green, blue);
        }
        else if (this.modMain.getSettings().chunkGrid > -1 && c.isChunkGrid()) {
            this.getHelper().gridOverlay(result, ModSettings.COLORS[this.modMain.getSettings().chunkGrid], red, green, blue);
        }
        else {
            result[0] = red;
            result[1] = green;
            result[2] = blue;
        }
    }
    
    static {
        mapTextures = new ResourceLocation("xaeromaptexture");
    }
}
