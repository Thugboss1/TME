// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.write;

import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import xaero.common.effect.Effects;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockModelShapes;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableMap;
import java.util.NoSuchElementException;
import java.io.FileNotFoundException;
import xaero.common.exception.SilentException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockGlass;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.MapColor;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockRedstoneComparator;
import net.minecraft.block.BlockRedstoneRepeater;
import net.minecraft.block.BlockBush;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockOre;
import xaero.common.minimap.mcworld.MinimapClientWorldData;
import net.minecraft.world.chunk.Chunk;
import xaero.common.minimap.mcworld.MinimapClientWorldDataHelper;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.chunk.EmptyChunk;
import xaero.common.misc.Misc;
import org.lwjgl.opengl.GL11;
import xaero.common.minimap.region.MinimapTile;
import xaero.common.misc.OptimizedMath;
import net.minecraft.world.World;
import xaero.common.minimap.MinimapProcessor;
import xaero.common.core.XaeroMinimapCore;
import xaero.common.settings.ModSettings;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.HashMap;
import java.util.ArrayList;
import xaero.common.minimap.region.MinimapChunk;
import xaero.common.minimap.MinimapInterface;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;

public class MinimapWriter
{
    private static final float DEFAULT_AMBIENT_LIGHT = 0.7f;
    private static final float DEFAULT_AMBIENT_LIGHT_COLORED = 0.2f;
    private static final float DEFAULT_AMBIENT_LIGHT_WHITE = 0.5f;
    private static final float DEFAULT_MAX_DIRECT_LIGHT = 0.6666667f;
    private static final float GLOWING_MAX_DIRECT_LIGHT = 0.22222224f;
    private static final String[] dimensionsToIgnore;
    private static final int UPDATE_EVERY_RUNS = 5;
    private static final int MAXIMUM_OVERLAYS = 5;
    private static final int SUN_MINIMUM = 9;
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    private MinimapWriterHelper helper;
    private MinimapInterface minimapInterface;
    private int loadingSideInChunks;
    private int updateRadius;
    private MinimapChunk[][] loadingBlocks;
    private int loadingMapChunkX;
    private int loadingMapChunkZ;
    private int loadingStartX;
    private int loadingStartZ;
    private int loadingEndX;
    private int loadingEndZ;
    private int loadingCaving;
    private int loadingLevels;
    private int loadingTerrainSlopes;
    private boolean loadingTerrainDepth;
    private boolean loadingRedstone;
    private int loadingColours;
    private boolean loadingTransparency;
    private boolean loadingBiomesVanillaMode;
    private int loadingDimension;
    private boolean loadingIgnoreHeightmaps;
    private int loadingCaveMapsDepth;
    public int loadingLightOverlayType;
    public int loadingLightOverlayMaxLight;
    public int loadingLightOverlayMinLight;
    public int loadingLightOverlayColor;
    private boolean loadingFlowers;
    private MinimapChunk[][] loadedBlocks;
    private int loadedMapChunkX;
    private int loadedMapChunkZ;
    private int loadedCaving;
    private int prevLoadedCaving;
    private int loadedLevels;
    private int loadedTerrainSlopes;
    private boolean loadedTerrainDepth;
    private boolean loadedRedstone;
    private int loadedColours;
    private boolean loadedTransparency;
    private boolean loadedBiomesVanillaMode;
    private int loadedDimension;
    private boolean loadedIgnoreHeightmaps;
    private int loadedCaveMapsDepth;
    public int loadedLightOverlayType;
    public int loadedLightOverlayMaxLight;
    public int loadedLightOverlayMinLight;
    public int loadedLightOverlayColor;
    private boolean loadedFlowers;
    private long loadedTime;
    private boolean settingsChanged;
    private ArrayList<Long> detectedChunkChanges;
    private int workingFrameCount;
    private long framesFreedTime;
    public long writeFreeSinceLastWrite;
    private int writeFreeSizeTiles;
    private int writeFreeFullUpdateTargetTime;
    private int updateChunkX;
    private int updateChunkZ;
    private int tileInsideX;
    private int tileInsideZ;
    private int runNumber;
    private boolean previousShouldLoad;
    private int lastCaving;
    private boolean clearBlockColours;
    private final HashMap<String, Integer> textureColours;
    private final HashMap<Integer, Integer> blockColours;
    private final HashMap<Block, Boolean> transparentCache;
    private final HashMap<IBlockState, Boolean> glowingCache;
    private long lastWrite;
    private long lastWriteTry;
    private boolean forcedRefresh;
    private MinimapChunk oldChunk;
    private int updates;
    private int loads;
    private long before;
    private int processingTime;
    public boolean debugTotalTime;
    public long minTime;
    public long maxTime;
    public long totalTime;
    public long totalRuns;
    public long lastDebugTime;
    public long minTimeDebug;
    public long maxTimeDebug;
    public long averageTimeDebug;
    private long currentComparisonCode;
    private final List<Integer> pixelTransparentSizes;
    private final List<IBlockState> pixelBlockStates;
    private final List<Integer> pixelBlockLights;
    private int firstBlockY;
    boolean isglowing;
    private final int[] underRed;
    private final int[] underGreen;
    private final int[] underBlue;
    private int sun;
    private float currentTransparencyMultiplier;
    private int blockY;
    private int blockColor;
    private final int[] red;
    private final int[] green;
    private final int[] blue;
    private final float[] brightness;
    private final float[] postBrightness;
    private final int[] tempColor;
    private boolean underair;
    private IBlockState previousTransparentState;
    private final BlockPos.MutableBlockPos mutableBlockPos;
    private final BlockPos.MutableBlockPos mutableBlockPos2;
    private final int[][] intUpdateArrayBuffers;
    private Long seedForLoading;
    private ArrayList<IBlockState> buggedStates;
    private final Minecraft mc;
    
    public MinimapWriter(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        this.framesFreedTime = -1L;
        this.writeFreeSinceLastWrite = -1L;
        this.lastWrite = -1L;
        this.lastWriteTry = -1L;
        this.debugTotalTime = false;
        this.minTime = -1L;
        this.maxTime = -1L;
        this.lastDebugTime = -1L;
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.loadingSideInChunks = 9;
        this.updateRadius = 16;
        final int prevLoadedCaving = -1;
        this.loadingCaving = prevLoadedCaving;
        this.loadedCaving = prevLoadedCaving;
        this.prevLoadedCaving = prevLoadedCaving;
        this.lastCaving = -1;
        this.textureColours = new HashMap<String, Integer>();
        this.blockColours = new HashMap<Integer, Integer>();
        this.loadedCaving = -1;
        this.red = new int[5];
        this.green = new int[5];
        this.blue = new int[5];
        this.underRed = new int[5];
        this.underGreen = new int[5];
        this.underBlue = new int[5];
        this.brightness = new float[5];
        this.postBrightness = new float[5];
        this.tempColor = new int[3];
        this.helper = new MinimapWriterHelper();
        this.mutableBlockPos = new BlockPos.MutableBlockPos();
        this.mutableBlockPos2 = new BlockPos.MutableBlockPos();
        this.intUpdateArrayBuffers = new int[5][4096];
        this.pixelBlockStates = new ArrayList<IBlockState>();
        this.pixelTransparentSizes = new ArrayList<Integer>();
        this.pixelBlockLights = new ArrayList<Integer>();
        this.transparentCache = new HashMap<Block, Boolean>();
        this.glowingCache = new HashMap<IBlockState, Boolean>();
        this.minimapInterface = modMain.getInterfaces().getMinimapInterface();
        this.buggedStates = new ArrayList<IBlockState>();
        this.detectedChunkChanges = new ArrayList<Long>();
        this.mc = Minecraft.func_71410_x();
    }
    
    private void updateTimeDebug(final long before) {
        if (this.debugTotalTime) {
            final long debugPassed = System.nanoTime() - before;
            this.totalTime += debugPassed;
            ++this.totalRuns;
            if (debugPassed > this.maxTime) {
                this.maxTime = debugPassed;
            }
            if (this.minTime == -1L || debugPassed < this.minTime) {
                this.minTime = debugPassed;
            }
            final long time = System.currentTimeMillis();
            if (this.lastDebugTime == -1L) {
                this.lastDebugTime = time;
            }
            else if (time - this.lastDebugTime > 1000L) {
                this.maxTimeDebug = this.maxTime;
                this.minTimeDebug = this.minTime;
                this.averageTimeDebug = this.totalTime / this.totalRuns;
                this.maxTime = -1L;
                this.minTime = -1L;
                this.totalTime = 0L;
                this.totalRuns = 0L;
                this.lastDebugTime = time;
            }
        }
    }
    
    public void onRender() {
        if (!ModSettings.canEditIngameSettings()) {
            return;
        }
        final long before = System.nanoTime();
        final MinimapProcessor minimapProcessor = this.minimapSession.getMinimapProcessor();
        try {
            World world = null;
            double playerX = 0.0;
            double playerY = 0.0;
            double playerZ = 0.0;
            synchronized (minimapProcessor.mainStuffSync) {
                world = minimapProcessor.mainWorld;
                playerX = minimapProcessor.mainPlayerX;
                playerY = minimapProcessor.mainPlayerY;
                playerZ = minimapProcessor.mainPlayerZ;
            }
            if (this.modMain.getSettings() == null || !this.modMain.getSettings().getMinimap() || world == null) {
                this.updateTimeDebug(before);
                return;
            }
            final int currentCaving = this.getCaving(playerX, playerY, playerZ, world);
            final boolean attemptUsingWorldMapChunks = this.modMain.getSupportMods().shouldUseWorldMapChunks() && currentCaving == -1 && this.modMain.getSettings().lightOverlayType <= 0;
            final boolean shouldLoad = !this.ignoreWorld(world) && (!attemptUsingWorldMapChunks || this.loadingCaving != -1 || this.loadedCaving != -1 || this.loadingLightOverlayType > 0 || this.loadedLightOverlayType > 0);
            if (shouldLoad != this.previousShouldLoad) {
                final int n = 0;
                this.updateChunkZ = n;
                this.updateChunkX = n;
                this.tileInsideZ = n;
                this.tileInsideX = n;
                this.previousShouldLoad = shouldLoad;
            }
            if (!shouldLoad) {
                this.updateTimeDebug(before);
                return;
            }
            XaeroMinimapCore.ensureField();
            int lengthX = Math.min(this.loadingSideInChunks, this.loadingEndX - this.loadingStartX + 1);
            int lengthZ = Math.min(this.loadingSideInChunks, this.loadingEndZ - this.loadingStartZ + 1);
            if (this.lastWriteTry == -1L) {
                lengthX = 3;
                lengthZ = 3;
            }
            else {
                if (lengthX > this.loadingSideInChunks) {
                    lengthX = this.loadingSideInChunks;
                }
                if (lengthZ > this.loadingSideInChunks) {
                    lengthZ = this.loadingSideInChunks;
                }
            }
            final int sizeTileChunks = lengthX * lengthZ;
            final int sizeTiles = sizeTileChunks * 4 * 4;
            final int sizeBasedTargetTime = sizeTiles * 1000 / 1500;
            final int fullUpdateTargetTime = Math.max(100, sizeBasedTargetTime);
            final long time = System.currentTimeMillis();
            final long passed = (this.lastWrite == -1L) ? 0L : (time - this.lastWrite);
            if (this.lastWriteTry == -1L || this.writeFreeSizeTiles != sizeTiles || this.writeFreeFullUpdateTargetTime != fullUpdateTargetTime || this.workingFrameCount > 30) {
                this.framesFreedTime = time;
                this.writeFreeSizeTiles = sizeTiles;
                this.writeFreeFullUpdateTargetTime = fullUpdateTargetTime;
                this.workingFrameCount = 0;
            }
            long sinceLastWrite = Math.min(passed, this.writeFreeSinceLastWrite);
            if (this.framesFreedTime != -1L) {
                sinceLastWrite = time - this.framesFreedTime;
            }
            final long tilesToUpdate = Math.min(sinceLastWrite * sizeTiles / fullUpdateTargetTime, 100L);
            if (this.lastWrite == -1L || tilesToUpdate != 0L) {
                this.lastWrite = time;
            }
            final int flickeringTimer = 1000;
            if (tilesToUpdate != 0L) {
                if (this.framesFreedTime == -1L) {
                    final int timeLimit = (int)(Math.min(sinceLastWrite, 50L) * 86960L);
                    final long writeStartNano = System.nanoTime();
                    if (currentCaving == -1 != (this.loadingCaving == -1)) {
                        final int n2 = 0;
                        this.updateChunkZ = n2;
                        this.updateChunkX = n2;
                        this.tileInsideZ = n2;
                        this.tileInsideX = n2;
                        this.loadedTime = time;
                    }
                    for (int i = 0; i < tilesToUpdate; ++i) {
                        if (this.beforeWriting(attemptUsingWorldMapChunks, flickeringTimer, time)) {
                            break;
                        }
                        if (this.writeChunk(minimapProcessor, playerX, playerY, playerZ, world, currentCaving, attemptUsingWorldMapChunks)) {
                            --i;
                        }
                        if (System.nanoTime() - writeStartNano >= timeLimit) {
                            break;
                        }
                    }
                    ++this.workingFrameCount;
                }
                else {
                    this.writeFreeSinceLastWrite = sinceLastWrite;
                    this.framesFreedTime = -1L;
                }
            }
            this.lastWriteTry = time;
        }
        catch (final Throwable e) {
            this.minimapInterface.setCrashedWith(e);
        }
        this.updateTimeDebug(before);
    }
    
    private boolean beforeWriting(final boolean attemptUsingWorldMapChunks, final int flickeringTimer, final long time) {
        if (this.tileInsideX == 0 && this.tileInsideZ == 0 && this.updateChunkX == 0 && this.updateChunkZ == 0 && attemptUsingWorldMapChunks) {
            this.loadingCaving = -1;
            this.loadingLightOverlayType = 0;
            if (this.loadedTime == 0L || time - this.loadedTime >= flickeringTimer) {
                this.loadedCaving = -1;
                this.loadedLightOverlayType = 0;
                this.loadedTime = time;
            }
            if (this.loadedCaving == -1 && this.loadedLightOverlayType <= 0) {
                this.detectedChunkChanges.clear();
            }
            return true;
        }
        return this.tileInsideX == 3 && this.tileInsideZ == 3 && this.updateChunkX == this.loadingSideInChunks - 1 && this.updateChunkZ == this.loadingSideInChunks - 1 && this.loadingCaving == -1 != (this.loadedCaving == -1) && this.loadedTime != 0L && time - this.loadedTime < flickeringTimer;
    }
    
    private boolean writeChunk(final MinimapProcessor minimapProcessor, final double playerX, final double playerY, final double playerZ, final World world, final int currentCaving, final boolean attemptUsingWorldMapChunks) {
        final long processStart = System.nanoTime();
        if (this.tileInsideX == 0 && this.tileInsideZ == 0) {
            if (this.updateChunkX == 0 && this.updateChunkZ == 0) {
                this.settingsChanged = false;
                if (this.clearBlockColours) {
                    this.settingsChanged = true;
                    this.clearBlockColours = false;
                    if (!this.blockColours.isEmpty()) {
                        this.blockColours.clear();
                        this.textureColours.clear();
                        System.out.println("Minimap block colour cache cleaned.");
                    }
                }
                this.loadingSideInChunks = this.getLoadSide();
                this.updateRadius = this.getUpdateRadiusInChunks();
                final int playerXInt = OptimizedMath.myFloor(playerX);
                final int playerZInt = OptimizedMath.myFloor(playerZ);
                this.loadingMapChunkX = this.getMapCoord(this.loadingSideInChunks, playerXInt);
                this.loadingMapChunkZ = this.getMapCoord(this.loadingSideInChunks, playerZInt);
                final int loadDistance = Minecraft.func_71410_x().field_71474_y.field_151451_c;
                final int playerTileX = playerXInt >> 4;
                final int playerTileZ = playerZInt >> 4;
                final int globalStartX = playerTileX - loadDistance >> 2;
                final int globalStartZ = playerTileZ - loadDistance >> 2;
                final int globalEndX = playerTileX + loadDistance >> 2;
                final int globalEndZ = playerTileZ + loadDistance >> 2;
                this.loadingStartX = globalStartX - this.loadingMapChunkX;
                this.loadingStartZ = globalStartZ - this.loadingMapChunkZ;
                this.loadingEndX = globalEndX - this.loadingMapChunkX;
                this.loadingEndZ = globalEndZ - this.loadingMapChunkZ;
                this.loadingCaving = currentCaving;
                if (this.loadingCaving != -1 || this.loadedCaving != -1) {
                    int maxDistance = 2;
                    if (this.loadingCaving != -1 && this.loadedCaving == -1) {
                        maxDistance = 1;
                    }
                    this.loadingStartX = Math.max(this.loadingStartX, this.loadingSideInChunks / 2 - maxDistance);
                    this.loadingStartZ = Math.max(this.loadingStartZ, this.loadingSideInChunks / 2 - maxDistance);
                    this.loadingEndX = Math.min(this.loadingEndX, this.loadingSideInChunks / 2 + maxDistance);
                    this.loadingEndZ = Math.min(this.loadingEndZ, this.loadingSideInChunks / 2 + maxDistance);
                }
                if (this.loadingCaving != this.loadedCaving || (this.loadingCaving != -1 && this.prevLoadedCaving == -1)) {
                    this.runNumber = 0;
                }
                this.loadingLevels = (this.modMain.getSettings().getLighting() ? 5 : 1);
                this.loadingTerrainSlopes = this.modMain.getSettings().getTerrainSlopes();
                this.loadingTerrainDepth = this.modMain.getSettings().getTerrainDepth();
                this.loadingRedstone = this.modMain.getSettings().getDisplayRedstone();
                this.loadingColours = this.modMain.getSettings().getBlockColours();
                this.loadingTransparency = this.modMain.getSettings().blockTransparency;
                this.loadingBiomesVanillaMode = this.modMain.getSettings().getBiomeColorsVanillaMode();
                this.loadingDimension = world.field_73011_w.getDimension();
                this.loadingCaveMapsDepth = this.modMain.getSettings().caveMapsDepth;
                this.loadingIgnoreHeightmaps = this.modMain.getSettings().isIgnoreHeightmaps();
                this.loadingLightOverlayColor = this.modMain.getSettings().lightOverlayColor;
                this.loadingLightOverlayMaxLight = this.modMain.getSettings().lightOverlayMaxLight;
                this.loadingLightOverlayMinLight = this.modMain.getSettings().lightOverlayMinLight;
                this.loadingLightOverlayType = this.modMain.getSettings().lightOverlayType;
                this.loadingFlowers = this.modMain.getSettings().getShowFlowers();
                this.settingsChanged = (this.settingsChanged || this.loadedDimension != this.loadingDimension);
                this.settingsChanged = (this.settingsChanged || this.loadedTerrainSlopes != this.loadingTerrainSlopes);
                this.settingsChanged = (this.settingsChanged || this.loadedTerrainDepth != this.loadingTerrainDepth);
                this.settingsChanged = (this.settingsChanged || this.loadedRedstone != this.loadingRedstone);
                this.settingsChanged = (this.settingsChanged || this.loadedColours != this.loadingColours);
                this.settingsChanged = (this.settingsChanged || this.loadedTransparency != this.loadingTransparency);
                this.settingsChanged = (this.settingsChanged || this.loadingBiomesVanillaMode != this.loadedBiomesVanillaMode);
                this.settingsChanged = (this.settingsChanged || this.loadingCaveMapsDepth != this.loadedCaveMapsDepth);
                this.settingsChanged = (this.settingsChanged || this.loadingIgnoreHeightmaps != this.loadedIgnoreHeightmaps);
                this.settingsChanged = (this.settingsChanged || this.loadingLightOverlayColor != this.loadedLightOverlayColor);
                this.settingsChanged = (this.settingsChanged || this.loadingLightOverlayMaxLight != this.loadedLightOverlayMaxLight);
                this.settingsChanged = (this.settingsChanged || this.loadingLightOverlayMinLight != this.loadedLightOverlayMinLight);
                this.settingsChanged = (this.settingsChanged || this.loadingLightOverlayType != this.loadedLightOverlayType);
                this.settingsChanged = (this.settingsChanged || this.loadingFlowers != this.loadedFlowers);
                this.settingsChanged = (this.settingsChanged || (this.loadingCaving != -1 && this.loadedCaving == -1));
                if (this.loadingBlocks == null || this.loadingBlocks.length != this.loadingSideInChunks) {
                    this.loadingBlocks = new MinimapChunk[this.loadingSideInChunks][this.loadingSideInChunks];
                }
                if (this.minimapInterface.usingFBO() && minimapProcessor.isToResetImage()) {
                    this.forcedRefresh = true;
                    minimapProcessor.setToResetImage(false);
                }
            }
            this.oldChunk = null;
            if (this.loadedBlocks != null) {
                final int updateChunkXOld = this.loadingMapChunkX + this.updateChunkX - this.loadedMapChunkX;
                final int updateChunkZOld = this.loadingMapChunkZ + this.updateChunkZ - this.loadedMapChunkZ;
                if (updateChunkXOld > -1 && updateChunkXOld < this.loadedBlocks.length && updateChunkZOld > -1 && updateChunkZOld < this.loadedBlocks.length) {
                    this.oldChunk = this.loadedBlocks[updateChunkXOld][updateChunkZOld];
                }
            }
        }
        MinimapChunk mchunk = this.loadingBlocks[this.updateChunkX][this.updateChunkZ];
        if (mchunk == null) {
            final MinimapChunk[] array = this.loadingBlocks[this.updateChunkX];
            final int updateChunkZ = this.updateChunkZ;
            final MinimapChunk minimapChunk = new MinimapChunk(this.loadingMapChunkX + this.updateChunkX, this.loadingMapChunkZ + this.updateChunkZ);
            array[updateChunkZ] = minimapChunk;
            mchunk = minimapChunk;
        }
        else if (this.tileInsideX == 0 && this.tileInsideZ == 0) {
            mchunk.reset(this.loadingMapChunkX + this.updateChunkX, this.loadingMapChunkZ + this.updateChunkZ);
        }
        boolean onlyLoad = this.runNumber % 5 != 0 && this.loadingLightOverlayType <= 0;
        final boolean outsideRender = this.updateChunkX < this.loadingStartX || this.updateChunkX > this.loadingEndX || this.updateChunkZ < this.loadingStartZ || this.updateChunkZ > this.loadingEndZ;
        final MinimapChunk topChunk = (this.updateChunkZ > 0) ? this.loadingBlocks[this.updateChunkX][this.updateChunkZ - 1] : null;
        final MinimapChunk topLeftChunk = (this.updateChunkX > 0 && this.updateChunkZ > 0) ? this.loadingBlocks[this.updateChunkX - 1][this.updateChunkZ - 1] : null;
        final MinimapChunk leftChunk = (this.updateChunkX > 0) ? this.loadingBlocks[this.updateChunkX - 1][this.updateChunkZ] : null;
        this.writeTile(minimapProcessor, playerX, playerY, playerZ, world, mchunk, this.oldChunk, topChunk, topLeftChunk, leftChunk, this.updateChunkX, this.updateChunkZ, this.tileInsideX, this.tileInsideZ, onlyLoad, outsideRender);
        if (this.loadingLightOverlayType > 0 && this.loadedLightOverlayType > 0) {
            onlyLoad = true;
        }
        ++this.tileInsideZ;
        if (this.tileInsideZ >= 4) {
            this.tileInsideZ = 0;
            ++this.tileInsideX;
            if (this.tileInsideX >= 4) {
                this.tileInsideX = 0;
                mchunk = this.loadingBlocks[this.updateChunkX][this.updateChunkZ];
                if (this.minimapInterface.usingFBO() && mchunk.isHasSomething() && mchunk.isChanged()) {
                    mchunk.updateBuffers(this.loadingLevels, this.intUpdateArrayBuffers);
                    mchunk.setChanged(false);
                }
                mchunk.setLevelsBuffered(this.loadingLevels);
                if (this.updateChunkX == this.loadingSideInChunks - 1 && this.updateChunkZ == this.loadingSideInChunks - 1) {
                    if (this.runNumber % 5 == 0 && !MinimapTile.recycled.isEmpty()) {
                        MinimapTile.recycled.subList(0, MinimapTile.recycled.size() / 2).clear();
                    }
                    if (this.loadedBlocks != null) {
                        for (int i = 0; i < this.loadedBlocks.length; ++i) {
                            for (int j = 0; j < this.loadedBlocks.length; ++j) {
                                final MinimapChunk m = this.loadedBlocks[i][j];
                                MinimapChunk lm = null;
                                if (m != null) {
                                    m.recycleTiles();
                                    final int loadingX = this.loadedMapChunkX + i - this.loadingMapChunkX;
                                    final int loadingZ = this.loadedMapChunkZ + j - this.loadingMapChunkZ;
                                    if (loadingX > -1 && loadingZ > -1 && loadingX < this.loadingSideInChunks && loadingZ < this.loadingSideInChunks) {
                                        lm = this.loadingBlocks[loadingX][loadingZ];
                                    }
                                    final boolean shouldTransfer = m.getLevelsBuffered() == this.loadingLevels && lm != null;
                                    if (shouldTransfer) {
                                        synchronized (m) {
                                            m.setBlockTextureUpload(true);
                                        }
                                    }
                                    for (int l = 0; l < m.getLevelsBuffered(); ++l) {
                                        if (m.getGlTexture(l) != 0) {
                                            if (shouldTransfer) {
                                                lm.setGlTexture(l, m.getGlTexture(l));
                                            }
                                            else {
                                                GL11.glDeleteTextures(m.getGlTexture(l));
                                            }
                                        }
                                        if (shouldTransfer && !lm.isRefreshRequired(l) && m.isRefreshRequired(l)) {
                                            lm.copyBuffer(l, m.getBuffer(l));
                                            lm.setRefreshRequired(l, true);
                                            m.setRefreshRequired(l, false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        final MinimapChunk[][] bu = this.loadedBlocks;
                        this.loadedBlocks = this.loadingBlocks;
                        this.loadingBlocks = bu;
                        this.loadedMapChunkX = this.loadingMapChunkX;
                        this.loadedMapChunkZ = this.loadingMapChunkZ;
                        this.loadedLevels = this.loadingLevels;
                        this.loadedTerrainSlopes = this.loadingTerrainSlopes;
                        this.loadedTerrainDepth = this.loadingTerrainDepth;
                        this.loadedRedstone = this.loadingRedstone;
                        this.loadedColours = this.loadingColours;
                        this.loadedTransparency = this.loadingTransparency;
                        this.loadedBiomesVanillaMode = this.loadingBiomesVanillaMode;
                        this.loadedDimension = this.loadingDimension;
                        this.loadedCaveMapsDepth = this.loadingCaveMapsDepth;
                        this.loadedIgnoreHeightmaps = this.loadingIgnoreHeightmaps;
                        this.loadedLightOverlayColor = this.loadingLightOverlayColor;
                        this.loadedLightOverlayMaxLight = this.loadingLightOverlayMaxLight;
                        this.loadedLightOverlayMinLight = this.loadingLightOverlayMinLight;
                        this.loadedLightOverlayType = this.loadingLightOverlayType;
                        this.loadedFlowers = this.loadingFlowers;
                        this.loadedTime = System.currentTimeMillis();
                    }
                    this.detectedChunkChanges.clear();
                    this.prevLoadedCaving = this.loadedCaving;
                    this.loadedCaving = this.loadingCaving;
                    this.forcedRefresh = false;
                    ++this.runNumber;
                }
                ++this.updateChunkZ;
                if (this.updateChunkZ >= this.loadingSideInChunks) {
                    this.updateChunkZ = 0;
                    this.updateChunkX = (this.updateChunkX + 1) % this.loadingSideInChunks;
                }
            }
        }
        final int passed = (int)(System.nanoTime() - processStart);
        return outsideRender;
    }
    
    private void writeTile(final MinimapProcessor minimapProcessor, final double playerX, final double playerY, final double playerZ, final World world, final MinimapChunk mchunk, final MinimapChunk oldChunk, final MinimapChunk topChunk, final MinimapChunk topLeftChunk, final MinimapChunk leftChunk, final int canvasX, final int canvasZ, final int insideX, final int insideZ, final boolean onlyLoad, final boolean outsideRender) {
        final int tileX = mchunk.getX() * 4 + insideX;
        final int tileZ = mchunk.getZ() * 4 + insideZ;
        final int halfSide = this.loadingSideInChunks / 2;
        final int tileFromCenterX = canvasX - halfSide;
        final int tileFromCenterZ = canvasZ - halfSide;
        MinimapTile oldTile = null;
        if (oldChunk != null) {
            oldTile = oldChunk.getTile(insideX, insideZ);
        }
        final Chunk bchunk = world.func_72964_e(tileX, tileZ);
        boolean neighborsLoaded = true;
        for (int i = -1; i < 2; ++i) {
            for (int j = -1; j < 2; ++j) {
                if (i != 0 || j != 0) {
                    final Chunk nchunk = world.func_72964_e(tileX + i, tileZ + j);
                    if (nchunk == null || !nchunk.func_177410_o()) {
                        neighborsLoaded = false;
                        break;
                    }
                }
            }
        }
        boolean chunkUpdated = false;
        boolean chunkIsClean = true;
        try {
            chunkIsClean = (bchunk == null || (boolean)XaeroMinimapCore.chunkCleanField.get(bchunk));
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        chunkUpdated = !chunkIsClean;
        if (chunkIsClean && bchunk != null && this.detectedChunkChanges.contains(Misc.getChunkPosAsLong(bchunk))) {
            chunkUpdated = true;
        }
        chunkUpdated = (chunkUpdated || oldTile == null || oldTile.caveLevel != this.loadingCaving);
        if (outsideRender || bchunk == null || bchunk instanceof EmptyChunk || !neighborsLoaded || ((!chunkUpdated || onlyLoad || tileFromCenterX > this.updateRadius || tileFromCenterZ > this.updateRadius || tileFromCenterX < -this.updateRadius || tileFromCenterZ < -this.updateRadius) && oldTile != null && oldTile.isSuccess() && oldChunk.getLevelsBuffered() == this.loadingLevels && !this.settingsChanged)) {
            if (oldTile != null && oldChunk.getLevelsBuffered() == this.loadingLevels && !this.settingsChanged) {
                mchunk.setTile(insideX, insideZ, oldTile);
                oldTile.setWasTransfered(true);
                mchunk.setHasSomething(oldChunk.isHasSomething());
                if (this.forcedRefresh) {
                    mchunk.setChanged(true);
                }
            }
            return;
        }
        if (oldTile != null && oldChunk.getLevelsBuffered() != this.loadingLevels) {
            oldTile = null;
        }
        MinimapTile tile = null;
        final int sectionBasedHeight = this.loadingIgnoreHeightmaps ? this.getSectionBasedHeight(bchunk, 64) : 0;
        final MinimapClientWorldData worldData = MinimapClientWorldDataHelper.getWorldData((WorldClient)world);
        final float shadowR = worldData.shadowR;
        final float shadowG = worldData.shadowG;
        final float shadowB = worldData.shadowB;
        final int playerYi = (int)playerY;
        final boolean sameCaveLevel = oldTile != null && this.loadingCaving == oldTile.caveLevel;
        final boolean settingsChanged = this.settingsChanged;
        final int loadingCaving = this.loadingCaving;
        final int loadingLevels = this.loadingLevels;
        final int loadingTerrainSlopes = this.loadingTerrainSlopes;
        final boolean loadingTerrainDepth = this.loadingTerrainDepth;
        final List<Integer> pixelTransparentSizes = this.pixelTransparentSizes;
        final List<IBlockState> pixelBlockStates = this.pixelBlockStates;
        final List<Integer> pixelBlockLights = this.pixelBlockLights;
        final int[] underRed = this.underRed;
        final int[] underGreen = this.underGreen;
        final int[] underBlue = this.underBlue;
        final float[] postBrightness = this.postBrightness;
        final float[] brightness = this.brightness;
        final int[] red = this.red;
        final int[] green = this.green;
        final int[] blue = this.blue;
        final int[] tempColor = this.tempColor;
        final boolean loadingIgnoreHeightmaps = this.loadingIgnoreHeightmaps;
        final int loadingCaveMapsDepth = this.loadingCaveMapsDepth;
        final BlockPos.MutableBlockPos mutableBlockPos = this.mutableBlockPos;
        final BlockPos.MutableBlockPos mutableBlockPos2 = this.mutableBlockPos2;
        final Long seedForLoading = this.seedForLoading;
        final int loadedLevels = this.loadedLevels;
        final IXaeroMinimap modMain = this.modMain;
        final MinimapWriterHelper helper = this.helper;
        final int loadingColours = this.loadingColours;
        final boolean loadingRedstone = this.loadingRedstone;
        final boolean loadingTransparency = this.loadingTransparency;
        final int loadingLightOverlayType = this.loadingLightOverlayType;
        final int loadingLightOverlayMaxLight = this.loadingLightOverlayMaxLight;
        final int loadingLightOverlayMinLight = this.loadingLightOverlayMinLight;
        final int loadingLightOverlayColor = this.loadingLightOverlayColor;
        final boolean loadingFlowers = this.loadingFlowers;
        for (int blockX = 0; blockX < 16; ++blockX) {
            for (int blockZ = 0; blockZ < 16; ++blockZ) {
                tile = this.loadBlockColor(playerYi, world, blockX, blockZ, bchunk, tileX, tileZ, insideX, insideZ, sectionBasedHeight, oldTile, mchunk, topChunk, topLeftChunk, leftChunk, shadowR, shadowG, shadowB, sameCaveLevel, canvasX, canvasZ, settingsChanged, loadingCaving, loadingLevels, loadingTerrainSlopes, loadingTerrainDepth, pixelTransparentSizes, pixelBlockStates, pixelBlockLights, underRed, underGreen, underBlue, postBrightness, brightness, red, green, blue, tempColor, loadingIgnoreHeightmaps, loadingCaveMapsDepth, mutableBlockPos, mutableBlockPos2, seedForLoading, loadedLevels, modMain, helper, loadingColours, loadingRedstone, loadingTransparency, loadingLightOverlayType, loadingLightOverlayMaxLight, loadingLightOverlayMinLight, loadingLightOverlayColor, loadingFlowers);
            }
        }
        tile.caveLevel = loadingCaving;
        if (!chunkIsClean) {
            final long chunkPosLong = Misc.getChunkPosAsLong(bchunk);
            if (!this.detectedChunkChanges.contains(chunkPosLong)) {
                this.detectedChunkChanges.add(chunkPosLong);
            }
            try {
                XaeroMinimapCore.chunkCleanField.set(bchunk, true);
            }
            catch (final IllegalArgumentException | IllegalAccessException e2) {
                throw new RuntimeException(e2);
            }
        }
    }
    
    public MinimapTile loadBlockColor(final int playerYi, final World world, final int insideX, final int insideZ, final Chunk bchunk, final int tileX, final int tileZ, final int tileInsideX, final int tileInsideZ, final int sectionBasedHeight, final MinimapTile oldTile, final MinimapChunk mchunk, final MinimapChunk topChunk, final MinimapChunk topLeftChunk, final MinimapChunk leftChunk, final float shadowR, final float shadowG, final float shadowB, final boolean sameCaveLevel, final int canvasX, final int canvasZ, final boolean settingsChanged, final int loadingCaving, final int loadingLevels, final int loadingTerrainSlopes, final boolean loadingTerrainDepth, final List<Integer> pixelTransparentSizes, final List<IBlockState> pixelBlockStates, final List<Integer> pixelBlockLights, final int[] underRed, final int[] underGreen, final int[] underBlue, final float[] postBrightness, final float[] brightness, final int[] red, final int[] green, final int[] blue, final int[] tempColor, final boolean loadingIgnoreHeightmaps, final int loadingCaveMapsDepth, final BlockPos.MutableBlockPos mutableBlockPos, final BlockPos.MutableBlockPos mutableBlockPos2, final Long seedForLoading, final int loadedLevels, final IXaeroMinimap modMain, final MinimapWriterHelper helper, final int loadingColours, final boolean loadingRedstone, final boolean loadingTransparency, final int loadingLightOverlayType, final int loadingLightOverlayMaxLight, final int loadingLightOverlayMinLight, final int loadingLightOverlayColor, final boolean loadingFlowers) {
        int highY;
        if (loadingCaving != -1) {
            highY = loadingCaving;
        }
        else {
            final int height = bchunk.func_76611_b(insideX, insideZ);
            if (loadingIgnoreHeightmaps || height == -1) {
                highY = sectionBasedHeight;
            }
            else {
                highY = height + 3;
            }
        }
        int lowY = (loadingCaving != -1) ? (playerYi - loadingCaveMapsDepth) : 0;
        if (lowY < 0) {
            lowY = 0;
        }
        pixelTransparentSizes.clear();
        pixelBlockStates.clear();
        pixelBlockLights.clear();
        this.currentComparisonCode = 0L;
        byte currentComparisonCodeAdd = 0;
        byte currentComparisonCodeAdd2 = 0;
        this.blockY = 0;
        for (int i = 0; i < loadingLevels; ++i) {
            underRed[i] = 0;
            underBlue[i] = (underGreen[i] = 0);
        }
        this.currentTransparencyMultiplier = 1.0f;
        this.sun = 15;
        this.blockColor = 0;
        this.isglowing = false;
        double secondaryBR = 1.0;
        double secondaryBG = 1.0;
        double secondaryBB = 1.0;
        final Block block = this.findBlock(world, bchunk, insideX, insideZ, highY, lowY, loadingCaving, loadingRedstone, mutableBlockPos, mutableBlockPos2, loadingColours, loadingTransparency, pixelBlockLights, pixelBlockStates, loadingLevels, pixelTransparentSizes, loadingFlowers);
        boolean isglowing = this.isglowing;
        final int blockY = this.blockY;
        long currentComparisonCode = this.currentComparisonCode;
        boolean success = true;
        int prevHeight = -1;
        int prevHeightDiagonal = -1;
        int prevInsideX = insideX - 1;
        int prevInsideZ = insideZ - 1;
        final boolean xEdge = prevInsideX < 0;
        final boolean zEdge = prevInsideZ < 0;
        MinimapTile prevHeightSrc;
        MinimapTile prevHeightDiagonalSrc;
        MinimapTile tile = prevHeightDiagonalSrc = (prevHeightSrc = mchunk.getTile(tileInsideX, tileInsideZ));
        if (zEdge) {
            prevInsideZ = 15;
            if (tileInsideZ > 0) {
                prevHeightSrc = mchunk.getTile(tileInsideX, tileInsideZ - 1);
            }
            else if (topChunk != null) {
                prevHeightSrc = topChunk.getTile(tileInsideX, 3);
            }
        }
        if (xEdge) {
            prevInsideX = 15;
            if (zEdge) {
                if (tileInsideZ > 0 && tileInsideX > 0) {
                    prevHeightDiagonalSrc = mchunk.getTile(tileInsideX - 1, tileInsideZ - 1);
                }
                else if (tileInsideX == 0 && tileInsideZ == 0) {
                    if (topLeftChunk != null) {
                        prevHeightDiagonalSrc = topLeftChunk.getTile(3, 3);
                    }
                }
                else if (tileInsideX == 0) {
                    if (leftChunk != null) {
                        prevHeightDiagonalSrc = leftChunk.getTile(3, tileInsideZ - 1);
                    }
                }
                else if (topChunk != null) {
                    prevHeightDiagonalSrc = topChunk.getTile(tileInsideX - 1, 3);
                }
            }
            else if (tileInsideX > 0) {
                prevHeightDiagonalSrc = mchunk.getTile(tileInsideX - 1, tileInsideZ);
            }
            else if (leftChunk != null) {
                prevHeightDiagonalSrc = leftChunk.getTile(3, tileInsideZ);
            }
        }
        else {
            prevHeightDiagonalSrc = prevHeightSrc;
        }
        if (prevHeightSrc != null && (prevHeightSrc == tile || prevHeightSrc.caveLevel == loadingCaving)) {
            prevHeight = prevHeightSrc.getHeight(insideX, prevInsideZ);
        }
        else if (zEdge) {
            prevHeight = blockY;
            if (pixelTransparentSizes.isEmpty()) {
                try {
                    final Chunk prevChunk = world.func_72964_e(tileX, tileZ - 1);
                    if (prevChunk != null) {
                        prevHeight = prevChunk.func_76611_b(insideX, prevInsideZ);
                    }
                }
                catch (final IllegalStateException ex) {}
            }
            success = false;
        }
        if (prevHeightDiagonalSrc != null && (prevHeightDiagonalSrc == tile || prevHeightDiagonalSrc.caveLevel == loadingCaving)) {
            prevHeightDiagonal = prevHeightDiagonalSrc.getHeight(prevInsideX, prevInsideZ);
        }
        else if (xEdge || zEdge) {
            prevHeightDiagonal = blockY;
            if (pixelTransparentSizes.isEmpty()) {
                try {
                    final Chunk prevChunk = (xEdge && zEdge) ? world.func_72964_e(tileX - 1, tileZ - 1) : (zEdge ? world.func_72964_e(tileX, tileZ - 1) : world.func_72964_e(tileX - 1, tileZ));
                    if (prevChunk != null) {
                        prevHeightDiagonal = prevChunk.func_76611_b(prevInsideX, prevInsideZ);
                    }
                }
                catch (final IllegalStateException ex2) {}
            }
            success = false;
        }
        int verticalSlope = 0;
        int diagonalSlope = 0;
        if (loadingTerrainSlopes > 0) {
            if (prevHeight != -1) {
                verticalSlope = Math.max(-128, Math.min(127, blockY - prevHeight));
            }
            if (prevHeightDiagonal != -1) {
                diagonalSlope = Math.max(-128, Math.min(127, blockY - prevHeightDiagonal));
            }
        }
        currentComparisonCode |= 0x0L;
        for (int j = 0; j < pixelBlockLights.size(); ++j) {
            final int l = pixelBlockLights.get(j);
            if (j <= 1) {
                currentComparisonCodeAdd |= (byte)(l << 4 * j + 2);
            }
            if (j >= 1) {
                currentComparisonCode |= l << 4 * (j - 1) >> 2;
            }
        }
        int add2Calculation = 17;
        for (int k = 0; k < pixelTransparentSizes.size(); ++k) {
            add2Calculation = add2Calculation * 37 + pixelTransparentSizes.get(k);
        }
        currentComparisonCodeAdd |= (byte)(add2Calculation >> 8 & 0x3);
        currentComparisonCodeAdd2 = (byte)add2Calculation;
        final boolean reuseColour = !settingsChanged && sameCaveLevel && !oldTile.pixelChanged(insideX, insideZ, currentComparisonCode, currentComparisonCodeAdd, currentComparisonCodeAdd2, (byte)verticalSlope, (byte)diagonalSlope);
        if (!reuseColour) {
            final int firstSun = this.sun;
            final boolean hasTransparentLayer = !pixelTransparentSizes.isEmpty();
            if (hasTransparentLayer && firstSun != 15) {
                this.sun = 15;
            }
            this.calculateBlockColors(world, bchunk, insideX, insideZ, mutableBlockPos2, pixelTransparentSizes, pixelBlockStates, pixelBlockLights, loadingColours, loadingLightOverlayColor);
            final int blockColor = this.blockColor;
            final float currentTransparencyMultiplier = this.currentTransparencyMultiplier;
            final int sun = this.sun;
            isglowing = (block != null && !(block instanceof BlockOre) && isglowing);
            if (!isglowing || hasTransparentLayer) {
                final boolean lighting = loadingLevels != 1;
                final int blockLight = pixelBlockLights.isEmpty() ? 0 : pixelBlockLights.get(pixelBlockLights.size() - 1);
                for (int m = 0; m < loadingLevels; ++m) {
                    postBrightness[m] = 1.0f;
                    if (!isglowing && !lighting && loadingCaving != -1) {
                        if (!hasTransparentLayer) {
                            brightness[m] = (float)Math.min(blockY / 80.0, 1.0);
                        }
                        else {
                            brightness[m] = 1.0f;
                            postBrightness[m] = (float)Math.min(blockY / 80.0, 1.0);
                        }
                    }
                    else {
                        if (!isglowing) {
                            if (!hasTransparentLayer) {
                                brightness[m] = this.getBlockBrightness(9.0f, sun, m, blockLight);
                            }
                            else {
                                brightness[m] = this.getBlockBrightness(9.0f, sun, 0, blockLight);
                            }
                        }
                        if (hasTransparentLayer) {
                            final int topLight = pixelBlockLights.get(0);
                            postBrightness[m] = this.getBlockBrightness(9.0f, firstSun, m, topLight);
                        }
                    }
                }
            }
            int cr = blockColor >> 16 & 0xFF;
            int cg = blockColor >> 8 & 0xFF;
            int cb = blockColor & 0xFF;
            if (isglowing) {
                helper.getGlowingColour(cr, cg, cb, tempColor);
                cr = tempColor[0];
                cg = tempColor[1];
                cb = tempColor[2];
            }
            float depthBrightness = 1.0f;
            if (!isglowing && loadingCaving == -1 && loadingTerrainDepth) {
                depthBrightness = blockY / 63.0f;
                final float max = (loadingTerrainSlopes >= 2) ? 1.0f : 1.15f;
                final float min = (loadingTerrainSlopes >= 2) ? 0.9f : 0.7f;
                if (depthBrightness > max) {
                    depthBrightness = max;
                }
                else if (depthBrightness < min) {
                    depthBrightness = min;
                }
            }
            if (loadingTerrainSlopes > 0) {
                if (loadingTerrainSlopes == 1) {
                    if (!isglowing) {
                        if (verticalSlope > 0) {
                            depthBrightness *= (float)1.15;
                        }
                        else if (verticalSlope < 0) {
                            depthBrightness *= (float)0.85;
                        }
                    }
                }
                else {
                    float ambientLightColored = 0.2f;
                    float ambientLightWhite = 0.5f;
                    float maxDirectLight = 0.6666667f;
                    if (isglowing) {
                        ambientLightColored = 0.0f;
                        ambientLightWhite = 1.0f;
                        maxDirectLight = 0.22222224f;
                    }
                    float cos = 0.0f;
                    if (loadingTerrainSlopes == 2) {
                        final float crossZ = (float)(-verticalSlope);
                        if (crossZ < 1.0f) {
                            if (verticalSlope == 1 && diagonalSlope == 1) {
                                cos = 1.0f;
                            }
                            else {
                                final float crossX = (float)(verticalSlope - diagonalSlope);
                                final float cast = 1.0f - crossZ;
                                final float crossMagnitude = (float)Math.sqrt(crossX * crossX + 1.0f + crossZ * crossZ);
                                cos = (float)(cast / crossMagnitude / Math.sqrt(2.0));
                            }
                        }
                    }
                    else if (verticalSlope >= 0) {
                        if (verticalSlope == 1) {
                            cos = 1.0f;
                        }
                        else {
                            final float surfaceDirectionMagnitude = (float)Math.sqrt(verticalSlope * verticalSlope + 1);
                            final float castToMostLit = (float)(verticalSlope + 1);
                            cos = (float)(castToMostLit / surfaceDirectionMagnitude / Math.sqrt(2.0));
                        }
                    }
                    float directLightClamped = 0.0f;
                    if (cos == 1.0f) {
                        directLightClamped = maxDirectLight;
                    }
                    else if (cos > 0.0f) {
                        directLightClamped = (float)Math.ceil(cos * 10.0f) / 10.0f * maxDirectLight * 0.88388f;
                    }
                    final float whiteLight = ambientLightWhite + directLightClamped;
                    secondaryBR *= shadowR * ambientLightColored + whiteLight;
                    secondaryBG *= shadowG * ambientLightColored + whiteLight;
                    secondaryBB *= shadowB * ambientLightColored + whiteLight;
                }
            }
            secondaryBR *= depthBrightness;
            secondaryBG *= depthBrightness;
            secondaryBB *= depthBrightness;
            if (loadingLightOverlayType > 0) {
                final int blockLight2 = pixelBlockLights.isEmpty() ? 0 : pixelBlockLights.get(0);
                final int testLight = (loadingLightOverlayType == 1) ? blockLight2 : ((loadingLightOverlayType == 2) ? firstSun : Math.max(blockLight2, firstSun));
                if (testLight >= loadingLightOverlayMinLight && testLight <= loadingLightOverlayMaxLight) {
                    final int overlayColor = ModSettings.COLORS[loadingLightOverlayColor];
                    final int overlayRed = (overlayColor >> 16 & 0xFF) * 2 / 3;
                    final int overlayGreen = (overlayColor >> 8 & 0xFF) * 2 / 3;
                    final int overlayBlue = (overlayColor & 0xFF) * 2 / 3;
                    for (int i2 = 0; i2 < loadingLevels; ++i2) {
                        final float destColorScale = (isglowing ? 1.0f : postBrightness[i2]) / 3.0f;
                        final int n = i2;
                        underRed[n] *= (int)destColorScale;
                        final int n2 = i2;
                        underGreen[n2] *= (int)destColorScale;
                        final int n3 = i2;
                        underBlue[n3] *= (int)destColorScale;
                        final int n4 = i2;
                        brightness[n4] *= destColorScale;
                        postBrightness[i2] = 1.0f;
                        final int n5 = i2;
                        underRed[n5] += overlayRed;
                        final int n6 = i2;
                        underGreen[n6] += overlayGreen;
                        final int n7 = i2;
                        underBlue[n7] += overlayBlue;
                    }
                    if (isglowing) {
                        secondaryBR /= 3.0;
                        secondaryBG /= 3.0;
                        secondaryBB /= 3.0;
                    }
                }
            }
            for (int i3 = 0; i3 < loadingLevels; ++i3) {
                float b;
                if (isglowing) {
                    b = 1.0f;
                    if (!hasTransparentLayer) {
                        postBrightness[i3] = 1.0f;
                    }
                }
                else {
                    b = brightness[i3];
                }
                red[i3] = (int)((cr * b * secondaryBR * currentTransparencyMultiplier + underRed[i3]) * postBrightness[i3]);
                if (red[i3] > 255) {
                    red[i3] = 255;
                }
                green[i3] = (int)((cg * b * secondaryBG * currentTransparencyMultiplier + underGreen[i3]) * postBrightness[i3]);
                if (green[i3] > 255) {
                    green[i3] = 255;
                }
                blue[i3] = (int)((cb * b * secondaryBB * currentTransparencyMultiplier + underBlue[i3]) * postBrightness[i3]);
                if (blue[i3] > 255) {
                    blue[i3] = 255;
                }
            }
        }
        else {
            for (int i4 = 0; i4 < loadingLevels; ++i4) {
                red[i4] = oldTile.getRed(i4, insideX, insideZ);
                green[i4] = oldTile.getGreen(i4, insideX, insideZ);
                blue[i4] = oldTile.getBlue(i4, insideX, insideZ);
            }
        }
        if (this.notEmptyColor(red, green, blue)) {
            mchunk.setHasSomething(true);
        }
        if (tile == null) {
            tile = MinimapTile.getANewTile(modMain.getSettings(), tileX, tileZ, seedForLoading);
            mchunk.setTile(tileInsideX, tileInsideZ, tile);
        }
        tile.setHeight(insideX, insideZ, blockY);
        tile.setCode(insideX, insideZ, currentComparisonCode, currentComparisonCodeAdd, currentComparisonCodeAdd2, (byte)verticalSlope, (byte)diagonalSlope);
        if (tile.isSuccess()) {
            tile.setSuccess(success);
        }
        if (oldTile != null) {
            final int oldTileDarkestLevel = loadedLevels - 1;
            final int tileDarkestLevel = loadingLevels - 1;
            if (oldTile.getRed(oldTileDarkestLevel, insideX, insideZ) != red[tileDarkestLevel] || oldTile.getGreen(oldTileDarkestLevel, insideX, insideZ) != green[tileDarkestLevel] || oldTile.getBlue(oldTileDarkestLevel, insideX, insideZ) != blue[tileDarkestLevel]) {
                mchunk.setChanged(true);
            }
        }
        else {
            mchunk.setChanged(true);
        }
        for (int i4 = 0; i4 < loadingLevels; ++i4) {
            tile.setRGB(i4, insideX, insideZ, red[i4], green[i4], blue[i4]);
        }
        return tile;
    }
    
    public Block findBlock(final World world, final Chunk bchunk, final int insideX, final int insideZ, final int highY, final int lowY, final int loadingCaving, final boolean loadingRedstone, final BlockPos.MutableBlockPos mutableBlockPos, final BlockPos.MutableBlockPos mutableBlockPos2, final int loadingColours, final boolean loadingTransparency, final List<Integer> pixelBlockLights, final List<IBlockState> pixelBlockStates, final int loadingLevels, final List<Integer> pixelTransparentSizes, final boolean loadingFlowers) {
        boolean underair = false;
        IBlockState previousTransparentState = null;
        for (int i = highY; i >= lowY; --i) {
            final IBlockState state = bchunk.func_186032_a(insideX, i, insideZ);
            if (state != null) {
                final Block got = state.func_177230_c();
                if (!(got instanceof BlockAir) && (underair || loadingCaving == -1)) {
                    boolean isRedstone = false;
                    if (state.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
                        if (got != Blocks.field_150478_aa) {
                            if (got != Blocks.field_150329_H) {
                                if (got != Blocks.field_150398_cm) {
                                    if (loadingFlowers || !(got instanceof BlockBush)) {
                                        isRedstone = (got == Blocks.field_150429_aA || got == Blocks.field_150488_af || got instanceof BlockRedstoneRepeater || got instanceof BlockRedstoneComparator);
                                        if (loadingRedstone || !isRedstone) {
                                            if (!this.buggedStates.contains(state)) {
                                                this.blockY = i;
                                                final BlockPos lightPos = (BlockPos)mutableBlockPos.func_181079_c(insideX, Math.min(255, this.blockY + 1), insideZ);
                                                final BlockPos globalPos = (BlockPos)mutableBlockPos2.func_181079_c(bchunk.field_76635_g * 16 + insideX, this.blockY, bchunk.field_76647_h * 16 + insideZ);
                                                MapColor mapColor = null;
                                                try {
                                                    mapColor = state.func_185909_g((IBlockAccess)world, globalPos);
                                                }
                                                catch (final Throwable t) {
                                                    this.buggedStates.add(state);
                                                    System.out.println("Broken vanilla map color definition found: " + got.getRegistryName());
                                                }
                                                if (!isRedstone || loadingColours == 1) {
                                                    if (mapColor == null) {
                                                        continue;
                                                    }
                                                    if (mapColor.field_76291_p == 0) {
                                                        continue;
                                                    }
                                                }
                                                if (this.currentComparisonCode == 0L) {
                                                    this.firstBlockY = this.blockY;
                                                    if (loadingLevels != 1) {
                                                        this.sun = bchunk.func_177413_a(EnumSkyBlock.SKY, lightPos);
                                                    }
                                                }
                                                final int stateId = Block.func_176210_f(state);
                                                if (!loadingTransparency || (state != previousTransparentState && !this.isTransparent(state, got, bchunk, globalPos))) {
                                                    this.currentComparisonCode += ((long)stateId & 0xFFFFFFFFL);
                                                    this.currentComparisonCode <<= 29;
                                                    this.currentComparisonCode |= (long)this.blockY << 21;
                                                    pixelBlockLights.add((loadingLevels == 1) ? 0 : bchunk.func_177413_a(EnumSkyBlock.BLOCK, lightPos));
                                                    pixelBlockStates.add(state);
                                                    this.isglowing = this.isGlowing(state, bchunk.func_177412_p(), globalPos);
                                                    return got;
                                                }
                                                if (pixelBlockStates.size() < 5 && state != previousTransparentState) {
                                                    this.currentComparisonCode += ((long)stateId & 0xFFFFFFFFL);
                                                    pixelBlockStates.add(state);
                                                    pixelTransparentSizes.add(1);
                                                    pixelBlockLights.add((loadingLevels == 1) ? 0 : bchunk.func_177413_a(EnumSkyBlock.BLOCK, lightPos));
                                                    previousTransparentState = state;
                                                }
                                                else {
                                                    pixelTransparentSizes.set(pixelTransparentSizes.size() - 1, pixelTransparentSizes.get(pixelTransparentSizes.size() - 1) + 1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else if (got instanceof BlockAir) {
                    underair = true;
                }
            }
        }
        return null;
    }
    
    private void calculateBlockColors(final World world, final Chunk bchunk, final int insideX, final int insideZ, final BlockPos.MutableBlockPos mutableBlockPos2, final List<Integer> pixelTransparentSizes, final List<IBlockState> pixelBlockStates, final List<Integer> pixelBlockLights, final int loadingColours, final int loadingLightOverlayColor) {
        final int firstBlockY = this.firstBlockY;
        final BlockPos.MutableBlockPos globalPos = mutableBlockPos2.func_181079_c(bchunk.field_76635_g * 16 + insideX, firstBlockY, bchunk.field_76647_h * 16 + insideZ);
        if (!pixelTransparentSizes.isEmpty()) {
            for (int i = 0; i < pixelTransparentSizes.size(); ++i) {
                final IBlockState state = pixelBlockStates.get(i);
                final Block b = state.func_177230_c();
                final int size = pixelTransparentSizes.get(i);
                final int opacity = b.getLightOpacity(state, (IBlockAccess)bchunk.func_177412_p(), (BlockPos)globalPos);
                this.applyTransparentLayer(world, bchunk, b, state, opacity * size, (BlockPos)globalPos, pixelBlockLights.get(i));
                final int nextY = globalPos.func_177956_o() - size;
                globalPos.func_185336_p(nextY);
            }
        }
        if (!pixelBlockStates.isEmpty()) {
            final IBlockState state2 = pixelBlockStates.get(pixelBlockStates.size() - 1);
            final Block b2 = state2.func_177230_c();
            int color;
            if (loadingColours == 1) {
                final MapColor minimapColor = state2.func_185909_g((IBlockAccess)world, (BlockPos)globalPos);
                color = minimapColor.field_76291_p;
            }
            else {
                color = this.loadBlockColourFromTexture(world, state2, b2, (BlockPos)globalPos, true);
            }
            this.blockColor = this.addBlockColorMultipliers(color, state2, world, (BlockPos)globalPos);
        }
    }
    
    public boolean isGlowing(final IBlockState state, final World world, final BlockPos pos) {
        final Boolean cachedValue = this.glowingCache.get(state);
        if (cachedValue != null) {
            return cachedValue;
        }
        boolean isGlowing = false;
        try {
            isGlowing = (state.getLightValue((IBlockAccess)world, pos) >= 0.5);
        }
        catch (final Exception ex) {}
        this.glowingCache.put(state, isGlowing);
        return isGlowing;
    }
    
    private boolean isTransparent(final IBlockState state, final Block b, final Chunk bchunk, final BlockPos globalPos) {
        final Boolean cachedValue = this.transparentCache.get(b);
        if (cachedValue != null) {
            return cachedValue;
        }
        final int lightOpacity = b.getLightOpacity(state, (IBlockAccess)bchunk.func_177412_p(), globalPos);
        final boolean transparent = (b instanceof BlockLiquid && lightOpacity != 255 && lightOpacity != 0) || b.func_180664_k() == BlockRenderLayer.TRANSLUCENT || b instanceof BlockGlass;
        this.transparentCache.put(b, transparent);
        return transparent;
    }
    
    private void applyTransparentLayer(final World world, final Chunk bchunk, final Block b, final IBlockState state, final int opacity, final BlockPos globalPos, final int blockLight) {
        int red = 0;
        int green = 0;
        int blue = 0;
        final float transparency = (b instanceof BlockLiquid) ? 0.66f : ((b instanceof BlockIce) ? 0.83f : 0.5f);
        int color;
        if (this.loadingColours == 0) {
            color = this.loadBlockColourFromTexture(world, state, b, globalPos, true);
        }
        else if (b instanceof BlockLiquid) {
            color = -16751391;
        }
        else {
            color = state.func_185909_g((IBlockAccess)world, globalPos).field_76291_p;
        }
        color = this.addBlockColorMultipliers(color, state, world, globalPos);
        red = (color >> 16 & 0xFF);
        green = (color >> 8 & 0xFF);
        blue = (color & 0xFF);
        if (this.isGlowing(state, bchunk.func_177412_p(), globalPos)) {
            this.helper.getGlowingColour(red, green, blue, this.tempColor);
            red = this.tempColor[0];
            green = this.tempColor[1];
            blue = this.tempColor[2];
        }
        final float overlayIntensity = this.currentTransparencyMultiplier * transparency * this.getBlockBrightness(9.0f, this.sun, 0, blockLight);
        for (int i = 0; i < this.loadingLevels; ++i) {
            final int[] underRed = this.underRed;
            final int n = i;
            underRed[n] += (int)(red * overlayIntensity);
            final int[] underGreen = this.underGreen;
            final int n2 = i;
            underGreen[n2] += (int)(green * overlayIntensity);
            final int[] underBlue = this.underBlue;
            final int n3 = i;
            underBlue[n3] += (int)(blue * overlayIntensity);
        }
        this.currentTransparencyMultiplier *= 1.0f - transparency;
        this.sun -= opacity;
        if (this.sun < 0) {
            this.sun = 0;
        }
    }
    
    private int loadBlockColourFromTexture(final World world, final IBlockState state, final Block b, final BlockPos pos, final boolean convert) {
        final int stateHash = Block.func_176210_f(state);
        Integer c = this.blockColours.get(stateHash);
        int red = 0;
        int green = 0;
        int blue = 0;
        if (c == null) {
            String name = null;
            boolean passedPropertyCheck = false;
            try {
                if (state instanceof IExtendedBlockState) {
                    final ResourceLocation blockResource = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)b);
                    if (blockResource == null || !blockResource.func_110624_b().equals("minecraft")) {
                        final ImmutableMap<IUnlistedProperty<?>, Optional<?>> properties = (ImmutableMap<IUnlistedProperty<?>, Optional<?>>)((IExtendedBlockState)state).getUnlistedProperties();
                        for (final IUnlistedProperty<?> p : properties.keySet()) {
                            ((Optional)properties.get((Object)p)).get();
                        }
                    }
                }
                passedPropertyCheck = true;
                List<BakedQuad> upQuads = null;
                final BlockModelShapes bms = Minecraft.func_71410_x().func_175602_ab().func_175023_a();
                final IBakedModel model = bms.func_178125_b(state);
                if (convert) {
                    upQuads = model.func_188616_a(state, EnumFacing.UP, 0L);
                }
                TextureAtlasSprite texture;
                if (upQuads == null || upQuads.isEmpty() || upQuads.get(0).func_187508_a() == bms.func_178126_b().func_174952_b().func_174944_f()) {
                    texture = bms.func_178122_a(state);
                    if (texture == bms.func_178126_b().func_174952_b().func_174944_f()) {
                        for (int i = EnumFacing.field_82609_l.length - 1; i >= 0; --i) {
                            if (i != 1) {
                                final List<BakedQuad> quads = model.func_188616_a(state, EnumFacing.field_82609_l[i], 0L);
                                if (!quads.isEmpty()) {
                                    texture = quads.get(0).func_187508_a();
                                    if (texture != bms.func_178126_b().func_174952_b().func_174944_f()) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                else {
                    texture = upQuads.get(0).func_187508_a();
                }
                name = texture.func_94215_i() + ".png";
                if (b instanceof BlockOre && b != Blocks.field_150449_bY) {
                    name = "minecraft:blocks/stone.png";
                }
                c = -1;
                String[] args = name.split(":");
                if (args.length < 2) {
                    args = new String[] { "minecraft", args[0] };
                }
                final Integer cachedColour = this.textureColours.get(name);
                if (cachedColour == null) {
                    final ResourceLocation location = new ResourceLocation(args[0], "textures/" + args[1]);
                    final IResource resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(location);
                    final InputStream input = resource.func_110527_b();
                    final BufferedImage img = TextureUtil.func_177053_a(input);
                    red = 0;
                    green = 0;
                    blue = 0;
                    int total = 0;
                    final int ts = Math.min(img.getWidth(), img.getHeight());
                    if (ts > 0) {
                        final int diff = Math.max(1, Math.min(4, ts / 8));
                        for (int parts = ts / diff, j = 0; j < parts; ++j) {
                            for (int k = 0; k < parts; ++k) {
                                final int rgb = img.getRGB(j * diff, k * diff);
                                final int alpha = rgb >> 24 & 0xFF;
                                if (rgb != 0 && alpha != 0) {
                                    red += (rgb >> 16 & 0xFF);
                                    green += (rgb >> 8 & 0xFF);
                                    blue += (rgb & 0xFF);
                                    ++total;
                                }
                            }
                        }
                    }
                    input.close();
                    if (total == 0) {
                        total = 1;
                    }
                    red /= total;
                    green /= total;
                    blue /= total;
                    if (convert && red == 0 && green == 0 && blue == 0) {
                        throw new SilentException("Black texture " + ts);
                    }
                    c = (0xFF000000 | red << 16 | green << 8 | blue);
                    this.textureColours.put(name, c);
                }
                else {
                    c = cachedColour;
                }
            }
            catch (final FileNotFoundException e) {
                if (convert) {
                    return this.loadBlockColourFromTexture(world, state, b, pos, false);
                }
                c = 0;
                if (state != null && state.func_185909_g((IBlockAccess)world, pos) != null) {
                    c = state.func_185909_g((IBlockAccess)world, pos).field_76291_p;
                }
                if (name != null) {
                    this.textureColours.put(name, c);
                }
                System.out.println("Block file not found: " + Block.field_149771_c.func_177774_c((Object)b));
            }
            catch (final Exception e2) {
                if (state.func_185909_g((IBlockAccess)world, pos) != null) {
                    c = state.func_185909_g((IBlockAccess)world, pos).field_76291_p;
                }
                if (name != null) {
                    this.textureColours.put(name, c);
                }
                System.out.println("Exception when loading " + Block.field_149771_c.func_177774_c((Object)b) + " texture, using material colour.");
                if (e2 instanceof NoSuchElementException && !passedPropertyCheck) {
                    System.out.println("Didn't pass the unlisted property check.");
                }
                else if (e2 instanceof SilentException) {
                    System.out.println(e2.getMessage());
                }
                else {
                    e2.printStackTrace();
                }
            }
            if (c != null) {
                this.blockColours.put(stateHash, c);
            }
        }
        return c;
    }
    
    private int addBlockColorMultipliers(int c, final IBlockState state, final World world, final BlockPos pos) {
        if (this.modMain.getSettings().getBlockColours() == 1 && !this.loadingBiomesVanillaMode) {
            return c;
        }
        int grassColor = 16777215;
        try {
            grassColor = Minecraft.func_71410_x().func_184125_al().func_186724_a(state, (IBlockAccess)world, pos, 0);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        if (grassColor != 16777215) {
            final float rMultiplier = (c >> 16 & 0xFF) / 255.0f;
            final float gMultiplier = (c >> 8 & 0xFF) / 255.0f;
            final float bMultiplier = (c & 0xFF) / 255.0f;
            final int red = (int)((grassColor >> 16 & 0xFF) * rMultiplier);
            final int green = (int)((grassColor >> 8 & 0xFF) * gMultiplier);
            final int blue = (int)((grassColor & 0xFF) * bMultiplier);
            c = (0xFF000000 | red << 16 | green << 8 | blue);
        }
        return c;
    }
    
    private boolean ignoreWorld(final World world) {
        for (int i = 0; i < MinimapWriter.dimensionsToIgnore.length; ++i) {
            if (MinimapWriter.dimensionsToIgnore[i].equals(world.field_73011_w.func_186058_p().func_186065_b())) {
                return true;
            }
        }
        return false;
    }
    
    private int getCaving(final double playerX, final double playerY, final double playerZ, final World world) {
        if (!this.modMain.getSettings().getCaveMaps() || this.mc.field_71439_g.func_70644_a(Effects.NO_CAVE_MAPS) || this.mc.field_71439_g.func_70644_a(Effects.NO_CAVE_MAPS_BENEFICIAL) || this.mc.field_71439_g.func_70644_a(Effects.NO_CAVE_MAPS_HARMFUL)) {
            return -1;
        }
        if (this.ignoreWorld(world)) {
            return this.lastCaving;
        }
        final int y = Math.max((int)playerY + 1, 0);
        if (y > 255 || y < 0) {
            return -1;
        }
        final int x = OptimizedMath.myFloor(playerX);
        final int z = OptimizedMath.myFloor(playerZ);
        final int roofRadius = this.modMain.getSettings().caveMaps - 1;
        final int roofDiameter = 1 + roofRadius * 2;
        final int startX = x - roofRadius;
        final int startZ = z - roofRadius;
        final boolean ignoringHeightmaps = this.modMain.getSettings().isIgnoreHeightmaps();
        int bottom = y;
        int top = -1;
        Chunk prevBChunk = null;
        int potentialResult;
        final int defaultCaveStart = potentialResult = y + 3;
        for (int o = 0; o < roofDiameter; ++o) {
            int p = 0;
        Label_0202:
            while (p < roofDiameter) {
                final int currentX = startX + o;
                final int currentZ = startZ + p;
                this.mutableBlockPos.func_181079_c(currentX, y, currentZ);
                final Chunk bchunk = world.func_72964_e(currentX >> 4, currentZ >> 4);
                if (bchunk == null) {
                    return -1;
                }
                final int skyLight = bchunk.func_177413_a(EnumSkyBlock.SKY, (BlockPos)this.mutableBlockPos);
                if (!ignoringHeightmaps) {
                    if (skyLight >= 15) {
                        return -1;
                    }
                    final int insideX = currentX & 0xF;
                    final int insideZ = currentZ & 0xF;
                    top = bchunk.func_76611_b(insideX, insideZ);
                }
                else if (bchunk != prevBChunk) {
                    final ExtendedBlockStorage[] sections = bchunk.func_76587_i();
                    if (sections.length == 0) {
                        return -1;
                    }
                    final int playerSection = y >> 4;
                    boolean foundSomething = false;
                    for (int i = playerSection; i < sections.length; ++i) {
                        final ExtendedBlockStorage searchedSection = sections[i];
                        if (searchedSection != Chunk.field_186036_a) {
                            if (!foundSomething) {
                                bottom = Math.max(bottom, i << 4);
                                foundSomething = true;
                            }
                            top = (i << 4) + 15;
                        }
                    }
                    if (!foundSomething) {
                        return -1;
                    }
                    prevBChunk = bchunk;
                }
                if (top < 0) {
                    return -1;
                }
                if (top > 255) {
                    top = 255;
                }
                for (int j = bottom; j <= top; ++j) {
                    this.mutableBlockPos.func_185336_p(j);
                    final IBlockState state = world.func_180495_p((BlockPos)this.mutableBlockPos);
                    if (state.func_185904_a().func_76218_k() && state.func_177230_c() != Blocks.field_180401_cv) {
                        if (o == p && o == roofRadius) {
                            potentialResult = Math.min(j, defaultCaveStart);
                        }
                        ++p;
                        continue Label_0202;
                    }
                }
                return -1;
            }
        }
        return this.lastCaving = potentialResult;
    }
    
    public int getSectionBasedHeight(final Chunk bchunk, final int startY) {
        final ExtendedBlockStorage[] sections = bchunk.func_76587_i();
        if (sections.length == 0) {
            return -1;
        }
        final int playerSection = Math.min(startY >> 4, sections.length - 1);
        int result = -1;
        for (int i = playerSection; i < sections.length; ++i) {
            final ExtendedBlockStorage searchedSection = sections[i];
            if (searchedSection != Chunk.field_186036_a) {
                result = (i << 4) + 15;
            }
        }
        if (playerSection > 0 && result == -1) {
            for (int i = playerSection - 1; i >= 0; --i) {
                final ExtendedBlockStorage searchedSection = sections[i];
                if (searchedSection != Chunk.field_186036_a) {
                    result = (i << 4) + 15;
                    break;
                }
            }
        }
        return result;
    }
    
    public int getLoadSide() {
        return 9;
    }
    
    public int getUpdateRadiusInChunks() {
        return (int)Math.ceil(this.loadingSideInChunks / 2.0 / this.minimapSession.getMinimapProcessor().getMinimapZoom());
    }
    
    public int getMapCoord(final int side, final int coord) {
        return (coord >> 6) - side / 2;
    }
    
    public int getLoadedCaving() {
        return this.loadedCaving;
    }
    
    private boolean notEmptyColor(final int[] red, final int[] green, final int[] blue) {
        return red[0] != 0 || green[0] != 0 || blue[0] != 0;
    }
    
    public float getBlockBrightness(final float min, final int sun, final int lightLevel, final int blockLight) {
        if (this.loadingLevels == 1) {
            return (min + sun) / (15.0f + min);
        }
        return (min + Math.max(((lightLevel == -1 || lightLevel == 0) ? 1.0f : ((this.loadingLevels - 1.0f - lightLevel) / (this.loadingLevels - 1.0f))) * sun, (float)blockLight)) / (15.0f + min);
    }
    
    public MinimapChunk[][] getLoadedBlocks() {
        return this.loadedBlocks;
    }
    
    public int getLoadedMapChunkZ() {
        return this.loadedMapChunkZ;
    }
    
    public int getLoadedMapChunkX() {
        return this.loadedMapChunkX;
    }
    
    public int getLoadedLevels() {
        return this.loadedLevels;
    }
    
    public void setClearBlockColours(final boolean clearBlockColours) {
        this.clearBlockColours = clearBlockColours;
    }
    
    public void setSeedForLoading(final Long seedForLoading) {
        this.seedForLoading = seedForLoading;
    }
    
    public void cleanup() {
        if (this.loadedBlocks != null) {
            for (int i = 0; i < this.loadedBlocks.length; ++i) {
                for (int j = 0; j < this.loadedBlocks.length; ++j) {
                    final MinimapChunk m = this.loadedBlocks[i][j];
                    if (m != null) {
                        m.cleanup(this.minimapInterface);
                    }
                }
            }
        }
    }
    
    static {
        dimensionsToIgnore = new String[] { "FZHammer" };
    }
}
