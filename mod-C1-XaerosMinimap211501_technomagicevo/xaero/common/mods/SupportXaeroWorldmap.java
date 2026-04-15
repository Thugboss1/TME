// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.mods;

import xaero.map.misc.Misc;
import net.minecraft.client.gui.GuiScreen;
import xaero.map.gui.GuiWorldMapSettings;
import xaero.common.gui.ScreenBase;
import net.minecraft.client.Minecraft;
import xaero.map.world.MapDimension;
import net.minecraft.world.World;
import xaero.map.settings.ModOptions;
import java.util.List;
import xaero.map.region.MapRegion;
import xaero.map.MapProcessor;
import net.minecraft.client.gui.Gui;
import xaero.common.minimap.region.MinimapTile;
import org.lwjgl.opengl.GL11;
import xaero.map.gui.GuiMap;
import org.lwjgl.opengl.GL14;
import net.minecraft.client.renderer.GlStateManager;
import xaero.map.WorldMapSession;
import xaero.common.minimap.render.MinimapRendererHelper;
import xaero.common.XaeroMinimapSession;
import xaero.map.WorldMap;
import xaero.common.IXaeroMinimap;
import xaero.map.region.MapTileChunk;
import java.util.HashMap;

public class SupportXaeroWorldmap
{
    public static int WORLDMAP_COMPATIBILITY_VERSION;
    public int compatibilityVersion;
    private static final HashMap<MapTileChunk, Long> seedsUsed;
    public static final int black = -16777216;
    public static final int slime = -2142047936;
    private IXaeroMinimap modMain;
    
    public SupportXaeroWorldmap(final IXaeroMinimap modMain) {
        this.modMain = modMain;
        try {
            this.compatibilityVersion = WorldMap.MINIMAP_COMPATIBILITY_VERSION;
        }
        catch (final NoSuchFieldError noSuchFieldError) {}
        if (this.compatibilityVersion < 3) {
            throw new RuntimeException("Xaero's World Map 1.11.0 or newer required!");
        }
    }
    
    public void drawMinimap(final XaeroMinimapSession minimapSession, final MinimapRendererHelper helper, final int xFloored, final int zFloored, final int minViewX, final int minViewZ, final int maxViewX, final int maxViewZ, final boolean zooming, final double zoom) {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        synchronized (mapProcessor.renderThreadPauseSync) {
            if (!mapProcessor.isRenderingPaused()) {
                if (mapProcessor.getCurrentDimension() == null) {
                    return;
                }
                final String worldString = (this.compatibilityVersion >= 7) ? mapProcessor.getCurrentWorldId() : mapProcessor.getCurrentWorldString();
                if (worldString == null) {
                    return;
                }
                final int mapX = xFloored >> 4;
                final int mapZ = zFloored >> 4;
                final int chunkX = mapX >> 2;
                final int chunkZ = mapZ >> 2;
                final int tileX = mapX & 0x3;
                final int tileZ = mapZ & 0x3;
                final int insideX = xFloored & 0xF;
                final int insideZ = zFloored & 0xF;
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179147_l();
                final int minX = (mapX >> 2) - 4;
                final int maxX = (mapX >> 2) + 4;
                final int minZ = (mapZ >> 2) - 4;
                final int maxZ = (mapZ >> 2) + 4;
                final float brightness = this.getMinimapBrightness();
                final boolean wmUsesHashcodes = this.compatibilityVersion >= 5;
                final int globalRegionCacheHashCode = wmUsesHashcodes ? WorldMap.settings.getRegionCacheHashCode() : 0;
                final boolean reloadEverything = wmUsesHashcodes && WorldMap.settings.reloadEverything;
                final int globalReloadVersion = wmUsesHashcodes ? WorldMap.settings.reloadVersion : 0;
                final boolean slimeChunks = this.modMain.getSettings().getSlimeChunks(minimapSession.getWaypointsManager());
                if (this.compatibilityVersion >= 7) {
                    GL14.glBlendFuncSeparate(1, 0, 0, 1);
                }
                if (this.compatibilityVersion >= 6) {
                    GuiMap.setupTextureMatricesAndTextures(brightness);
                }
                for (int i = minX; i <= maxX; ++i) {
                    for (int j = minZ; j <= maxZ; ++j) {
                        final MapRegion region = mapProcessor.getMapRegion(i >> 3, j >> 3, mapProcessor.regionExists(i >> 3, j >> 3));
                        if (region != null) {
                            synchronized (region) {
                                final int regionHashCode = wmUsesHashcodes ? region.getCacheHashCode() : 0;
                                final int regionReloadVersion = wmUsesHashcodes ? region.getReloadVersion() : 0;
                                if (!region.recacheHasBeenRequested() && !region.reloadHasBeenRequested() && (region.getLoadState() == 4 || (region.getLoadState() == 2 && region.isBeingWritten()) || region.getLoadState() == 0) && ((reloadEverything && regionReloadVersion != globalReloadVersion) || regionHashCode != globalRegionCacheHashCode || region.getVersion() != mapProcessor.getGlobalVersion() || (region.getLoadState() != 2 && region.shouldCache()))) {
                                    if (region.getLoadState() == 2) {
                                        region.requestRefresh(mapProcessor);
                                    }
                                    else {
                                        mapProcessor.getMapSaveLoad().requestLoad(region, "Minimap", false);
                                        mapProcessor.getMapSaveLoad().setNextToLoadByViewing(region);
                                    }
                                }
                            }
                            if (!mapProcessor.isUploadingPaused()) {
                                if (this.compatibilityVersion >= 7) {
                                    if (region.isLoaded()) {
                                        mapProcessor.getMapWorld().getCurrentDimension().getMapRegions().bumpLoadedRegion(region);
                                    }
                                }
                                else {
                                    final List<MapRegion> regions = mapProcessor.getMapWorld().getCurrentDimension().getMapRegionsList();
                                    regions.remove(region);
                                    regions.add(region);
                                }
                            }
                            if (i >= minViewX && i <= maxViewX && j >= minViewZ) {
                                if (j <= maxViewZ) {
                                    final MapTileChunk chunk = region.getChunk(i & 0x7, j & 0x7);
                                    if (chunk != null) {
                                        if (chunk.getGlColorTexture() != -1) {
                                            this.bindMapTextureWithLighting(brightness, chunk, zooming);
                                            GL11.glTexParameterf(3553, 33082, 0.0f);
                                            final int drawX = 64 * (chunk.getX() - chunkX) - 16 * tileX - insideX;
                                            final int drawZ = 64 * (chunk.getZ() - chunkZ) - 16 * tileZ - insideZ;
                                            if (this.compatibilityVersion < 7) {
                                                GL14.glBlendFuncSeparate(770, 771, 1, 771);
                                                GuiMap.renderTexturedModalRectWithLighting((float)drawX, (float)drawZ, 0, 0, 64.0f, 64.0f);
                                            }
                                            else {
                                                GuiMap.renderTexturedModalRectWithLighting((float)drawX, (float)drawZ, 64.0f, 64.0f);
                                            }
                                            if (slimeChunks) {
                                                GuiMap.restoreTextureStates();
                                                if (this.compatibilityVersion >= 7) {
                                                    GL14.glBlendFuncSeparate(770, 771, 1, 771);
                                                }
                                                final Long seed = this.modMain.getSettings().getSlimeChunksSeed(minimapSession.getWaypointsManager().getCurrentContainerAndWorldID());
                                                final Long savedSeed = SupportXaeroWorldmap.seedsUsed.get(chunk);
                                                final boolean newSeed = (seed == null && savedSeed != null) || (seed != null && !seed.equals(savedSeed));
                                                if (newSeed) {
                                                    SupportXaeroWorldmap.seedsUsed.put(chunk, seed);
                                                }
                                                for (int t = 0; t < 16; ++t) {
                                                    if (newSeed || (chunk.getTileGridsCache()[t % 4][t / 4] & 0x1) == 0x0) {
                                                        chunk.getTileGridsCache()[t % 4][t / 4] = (byte)(0x1 | (MinimapTile.isSlimeChunk(this.modMain.getSettings(), chunk.getX() * 4 + t % 4, chunk.getZ() * 4 + t / 4, seed) ? 2 : 0));
                                                    }
                                                    if ((chunk.getTileGridsCache()[t % 4][t / 4] & 0x2) != 0x0) {
                                                        final int slimeDrawX = drawX + 16 * (t % 4);
                                                        final int slimeDrawZ = drawZ + 16 * (t / 4);
                                                        Gui.func_73734_a(slimeDrawX, slimeDrawZ, slimeDrawX + 16, slimeDrawZ + 16, -2142047936);
                                                    }
                                                }
                                                if (this.compatibilityVersion >= 6) {
                                                    GuiMap.setupTextures(brightness);
                                                }
                                                if (this.compatibilityVersion >= 7) {
                                                    GL14.glBlendFuncSeparate(1, 0, 0, 1);
                                                    GlStateManager.func_179147_l();
                                                }
                                            }
                                            if (this.compatibilityVersion < 7) {
                                                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                                                GlStateManager.func_179147_l();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                GuiMap.restoreTextureStates();
                GL14.glBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.func_179084_k();
            }
        }
    }
    
    public boolean getWorldMapWaypoints() {
        return WorldMap.settings.waypoints;
    }
    
    public int getWorldMapColours() {
        return WorldMap.settings.colours;
    }
    
    public boolean getWorldMapFlowers() {
        return WorldMap.settings.flowers;
    }
    
    public boolean getWorldMapLighting() {
        return WorldMap.settings.lighting;
    }
    
    public boolean getWorldMapTerrainDepth() {
        return WorldMap.settings.terrainDepth;
    }
    
    public int getWorldMapTerrainSlopes() {
        final int wmSetting = WorldMap.settings.terrainSlopes;
        if (this.compatibilityVersion >= 5) {
            return wmSetting;
        }
        return (wmSetting == 2) ? 3 : wmSetting;
    }
    
    public boolean getWorldMapBiomeColorsVanillaMode() {
        return WorldMap.settings.biomeColorsVanillaMode;
    }
    
    public boolean getWorldMapIgnoreHeightmaps() {
        return WorldMap.settings.getClientBooleanValue(ModOptions.IGNORE_HEIGHTMAPS);
    }
    
    public String getMultiworldId(final World world, final int dimId) {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        synchronized (mapProcessor.uiSync) {
            final MapDimension mapDim = (!mapProcessor.isMapWorldUsable() || mapProcessor.isWaitingForWorldUpdate()) ? null : mapProcessor.getMapWorld().createDimensionUnsynced(world, dimId);
            return (mapDim == null) ? null : (mapDim.currentMultiworldWritable ? mapDim.getCurrentMultiworld() : "minimap");
        }
    }
    
    public List<String> getPotentialMultiworldIds(final World world, final int dimId) {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        synchronized (mapProcessor.uiSync) {
            final MapDimension mapDim = mapProcessor.getMapWorld().createDimensionUnsynced(world, dimId);
            return (mapDim == null || (!mapProcessor.isWaitingForWorldUpdate() && mapDim.currentMultiworldWritable)) ? null : mapDim.getMultiworldIdsCopy();
        }
    }
    
    public List<String> getMultiworldIds(final World world, final int dimId) {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        synchronized (mapProcessor.uiSync) {
            final MapDimension mapDim = mapProcessor.getMapWorld().createDimensionUnsynced(world, dimId);
            return (mapDim == null) ? null : mapDim.getMultiworldIdsCopy();
        }
    }
    
    public String getMultiworldName(final int dimId, final String multiworldId) {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        synchronized (mapProcessor.uiSync) {
            final MapDimension mapDim = mapProcessor.isMapWorldUsable() ? mapProcessor.getMapWorld().createDimensionUnsynced((World)null, dimId) : null;
            return (mapDim == null) ? null : mapDim.getMultiworldName(multiworldId);
        }
    }
    
    public void openSettings() {
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
        if (this.compatibilityVersion >= 8) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiWorldMapSettings(current, currentEscScreen));
        }
        else {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiWorldMapSettings(current));
        }
    }
    
    public float getMinimapBrightness() {
        final WorldMapSession worldmapSession = WorldMapSession.getCurrentSession();
        final MapProcessor mapProcessor = worldmapSession.getMapProcessor();
        if (this.compatibilityVersion < 4) {
            return mapProcessor.getBrightness();
        }
        return mapProcessor.getBrightness(this.modMain.getSettings().getLighting());
    }
    
    private void bindMapTextureWithLighting(final float brightness, final MapTileChunk chunk, final boolean zooming) {
        if (this.compatibilityVersion >= 7) {
            GuiMap.bindMapTextureWithLighting3(chunk, zooming ? 9729 : 9728, 0);
        }
        else if (this.compatibilityVersion >= 6) {
            GuiMap.bindMapTextureWithLighting3(brightness, chunk, zooming ? 9729 : 9728, 0);
        }
        else {
            GuiMap.bindMapTextureWithLighting(brightness, chunk, zooming ? 9729 : 9728, 0);
        }
    }
    
    public boolean screenShouldSkipWorldRender(final GuiScreen screen) {
        return this.compatibilityVersion >= 8 && Misc.screenShouldSkipWorldRender(screen, false);
    }
    
    static {
        SupportXaeroWorldmap.WORLDMAP_COMPATIBILITY_VERSION = 7;
        seedsUsed = new HashMap<MapTileChunk, Long>();
    }
}
