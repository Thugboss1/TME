// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.region;

import xaero.common.minimap.MinimapInterface;
import xaero.common.graphics.PixelBuffers;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.nio.Buffer;
import xaero.common.misc.BufferCompatibilityFix;
import java.nio.IntBuffer;

public class MinimapChunk
{
    public static final int SIZE_TILES = 4;
    public static final int INT_BUFFER_SIZE = 4096;
    public static final int LIGHT_LEVELS = 5;
    private boolean blockTextureUpload;
    private int X;
    private int Z;
    private boolean hasSomething;
    private MinimapTile[][] tiles;
    private int[] glTexture;
    private boolean[] refreshRequired;
    private boolean refreshed;
    private IntBuffer[] buffer;
    private boolean changed;
    private int levelsBuffered;
    private int workaroundPBO;
    
    public MinimapChunk(final int X, final int Z) {
        this.levelsBuffered = 0;
        this.X = X;
        this.Z = Z;
        this.tiles = new MinimapTile[4][4];
        this.glTexture = new int[5];
        this.refreshRequired = new boolean[5];
        this.buffer = new IntBuffer[5];
    }
    
    public void reset(final int X, final int Z) {
        this.X = X;
        this.Z = Z;
        this.hasSomething = false;
        for (int i = 0; i < this.glTexture.length; ++i) {
            this.glTexture[i] = 0;
            this.refreshRequired[i] = false;
            if (this.buffer[i] != null) {
                BufferCompatibilityFix.clear(this.buffer[i]);
            }
        }
        this.refreshed = false;
        this.changed = false;
        this.levelsBuffered = 0;
        for (int i = 0; i < this.tiles.length; ++i) {
            for (int j = 0; j < this.tiles.length; ++j) {
                this.tiles[i][j] = null;
            }
        }
        this.blockTextureUpload = false;
    }
    
    public void recycleTiles() {
        for (int i = 0; i < this.tiles.length; ++i) {
            for (int j = 0; j < this.tiles.length; ++j) {
                final MinimapTile tile = this.tiles[i][j];
                if (tile != null) {
                    if (!tile.isWasTransfered()) {
                        tile.recycle();
                    }
                    else {
                        tile.setWasTransfered(false);
                    }
                }
            }
        }
    }
    
    public int getLevelToRefresh(final int currentLevel) {
        if (this.refreshed || this.levelsBuffered == 0 || currentLevel == -1) {
            return -1;
        }
        int prev = currentLevel - 1;
        if (prev < 0) {
            prev = this.levelsBuffered - 1;
        }
        int i;
        for (i = currentLevel; !this.refreshRequired[i]; i = (i + 1) % this.levelsBuffered) {
            if (i == prev) {
                this.refreshed = true;
                return -1;
            }
        }
        return i;
    }
    
    public int bindTexture(final int level) {
        synchronized (this) {
            if (!this.hasSomething) {
                GlStateManager.func_179144_i(0);
                return 0;
            }
            if (!this.blockTextureUpload) {
                final int levelToRefresh = this.getLevelToRefresh(Math.min(level, this.levelsBuffered - 1));
                if (levelToRefresh != -1) {
                    boolean result = false;
                    if (this.glTexture[levelToRefresh] == 0) {
                        this.glTexture[levelToRefresh] = GL11.glGenTextures();
                        result = true;
                    }
                    GlStateManager.func_179144_i(this.glTexture[levelToRefresh]);
                    if (result) {
                        GL11.glTexParameteri(3553, 33085, 0);
                        GL11.glTexParameterf(3553, 33082, 0.0f);
                        GL11.glTexParameterf(3553, 33083, 0.0f);
                        GL11.glTexParameterf(3553, 34049, 0.0f);
                        GL11.glTexParameteri(3553, 10240, 9728);
                        GL11.glTexParameteri(3553, 10242, 33071);
                        GL11.glTexParameteri(3553, 10243, 33071);
                        GL11.glTexImage2D(3553, 0, 32856, 64, 64, 0, 32993, 32821, (ByteBuffer)null);
                    }
                    if (this.workaroundPBO == 0) {
                        this.workaroundPBO = PixelBuffers.glGenBuffers();
                    }
                    PixelBuffers.glBindBuffer(35052, this.workaroundPBO);
                    PixelBuffers.glBufferData(35052, 16384L, 35040);
                    final IntBuffer mappedPBO = PixelBuffers.glMapBuffer(35052, 35001, 16384L, null).asIntBuffer();
                    mappedPBO.put(this.buffer[levelToRefresh]);
                    PixelBuffers.glUnmapBuffer(35052);
                    GL11.glTexSubImage2D(3553, 0, 0, 0, 64, 64, 32993, 32821, 0L);
                    PixelBuffers.glBindBuffer(35052, 0);
                    this.refreshRequired[levelToRefresh] = false;
                }
            }
            final int levelTexture = this.glTexture[level];
            if (levelTexture != 0) {
                GlStateManager.func_179144_i(levelTexture);
            }
            return levelTexture;
        }
    }
    
    public void updateBuffers(final int levelsToLoad, final int[][] intArrayBuffer) {
        this.refreshed = true;
        for (int l = 0; l < levelsToLoad; ++l) {
            this.refreshRequired[l] = false;
            if (this.buffer[l] == null) {
                this.buffer[l] = IntBuffer.allocate(4096);
            }
        }
        for (int o = 0; o < this.tiles.length; ++o) {
            final int offX = o * 16;
            for (int p = 0; p < this.tiles.length; ++p) {
                final MinimapTile tile = this.tiles[o][p];
                final int offZ = p * 16;
                for (int z = 0; z < 16; ++z) {
                    for (int x = 0; x < 16; ++x) {
                        for (int i = 0; i < levelsToLoad; ++i) {
                            if (tile == null) {
                                this.putColour(offX + x, offZ + z, 0, 0, 0, intArrayBuffer[i], 64);
                            }
                            else {
                                this.putColour(offX + x, offZ + z, tile.getRed(i, x, z), tile.getGreen(i, x, z), tile.getBlue(i, x, z), intArrayBuffer[i], 64);
                            }
                        }
                    }
                }
            }
        }
        for (int j = 0; j < levelsToLoad; ++j) {
            synchronized (this) {
                this.blockTextureUpload = true;
            }
            BufferCompatibilityFix.clear(this.buffer[j]);
            this.buffer[j].put(intArrayBuffer[j]);
            BufferCompatibilityFix.flip(this.buffer[j]);
            this.refreshRequired[j] = true;
            synchronized (this) {
                this.blockTextureUpload = false;
            }
        }
        this.refreshed = false;
    }
    
    public void putColour(final int x, final int y, final int red, final int green, final int blue, final int[] texture, final int size) {
        final int pos = y * size + x;
        texture[pos] = (blue << 24 | green << 16 | red << 8 | 0xFF);
    }
    
    public void copyBuffer(final int level, final IntBuffer toCopy) {
        if (this.buffer[level] == null) {
            this.buffer[level] = IntBuffer.allocate(4096);
        }
        else {
            BufferCompatibilityFix.clear(this.buffer[level]);
        }
        this.buffer[level].put(toCopy);
        BufferCompatibilityFix.flip(this.buffer[level]);
    }
    
    public int getLevelsBuffered() {
        return this.levelsBuffered;
    }
    
    public boolean isHasSomething() {
        return this.hasSomething;
    }
    
    public void setHasSomething(final boolean hasSomething) {
        this.hasSomething = hasSomething;
    }
    
    public int getX() {
        return this.X;
    }
    
    public int getZ() {
        return this.Z;
    }
    
    public int getGlTexture(final int l) {
        return this.glTexture[l];
    }
    
    public void setGlTexture(final int l, final int t) {
        this.glTexture[l] = t;
    }
    
    public MinimapTile getTile(final int x, final int z) {
        return this.tiles[x][z];
    }
    
    public void setTile(final int x, final int z, final MinimapTile t) {
        this.tiles[x][z] = t;
    }
    
    public boolean isChanged() {
        return this.changed;
    }
    
    public void setChanged(final boolean changed) {
        this.changed = changed;
    }
    
    public void setLevelsBuffered(final int levelsBuffered) {
        this.levelsBuffered = levelsBuffered;
    }
    
    public boolean isBlockTextureUpload() {
        return this.blockTextureUpload;
    }
    
    public void setBlockTextureUpload(final boolean blockTextureUpload) {
        this.blockTextureUpload = blockTextureUpload;
    }
    
    public boolean isRefreshRequired(final int l) {
        return this.refreshRequired[l];
    }
    
    public void setRefreshRequired(final int l, final boolean r) {
        this.refreshRequired[l] = r;
    }
    
    public IntBuffer getBuffer(final int l) {
        return this.buffer[l];
    }
    
    public void cleanup(final MinimapInterface minimapInterface) {
        for (int l = 0; l < this.glTexture.length; ++l) {
            if (this.glTexture[l] != 0) {
                GL11.glDeleteTextures(this.glTexture[l]);
            }
            if (this.workaroundPBO != 0) {
                PixelBuffers.glDeleteBuffers(this.workaroundPBO);
            }
        }
    }
}
