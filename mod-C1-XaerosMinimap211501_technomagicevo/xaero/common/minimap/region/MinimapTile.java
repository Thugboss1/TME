// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.region;

import java.util.ArrayList;
import java.util.Random;
import xaero.common.settings.ModSettings;
import java.util.List;

public class MinimapTile
{
    public static List<MinimapTile> recycled;
    private boolean wasTransfered;
    private long[][] comparisonCodes;
    private byte[][] comparisonCodesAdd;
    private byte[][] comparisonCodesAdd2;
    private byte[][] verticalSlopes;
    private byte[][] diagonalSlopes;
    private byte[][][] red;
    private byte[][][] green;
    private byte[][][] blue;
    private boolean chunkGrid;
    private boolean slimeChunk;
    private int X;
    private int Z;
    private boolean success;
    private byte[][] heights;
    public int caveLevel;
    
    public static MinimapTile getANewTile(final ModSettings settings, final int X, final int Z, final Long seed) {
        if (MinimapTile.recycled.isEmpty()) {
            return new MinimapTile(settings, X, Z, seed);
        }
        final MinimapTile t = MinimapTile.recycled.remove(0);
        t.create(settings, X, Z, seed);
        return t;
    }
    
    public MinimapTile(final ModSettings settings, final int X, final int Z, final Long seed) {
        this.comparisonCodes = new long[16][16];
        this.comparisonCodesAdd = new byte[16][16];
        this.comparisonCodesAdd2 = new byte[16][16];
        this.verticalSlopes = new byte[16][16];
        this.diagonalSlopes = new byte[16][16];
        this.red = new byte[5][16][16];
        this.green = new byte[5][16][16];
        this.blue = new byte[5][16][16];
        this.success = true;
        this.create(settings, X, Z, seed);
    }
    
    private void create(final ModSettings settings, final int X, final int Z, final Long seed) {
        this.X = X;
        this.Z = Z;
        this.chunkGrid = ((X & 0x1) == (Z & 0x1));
        this.slimeChunk = isSlimeChunk(settings, X, Z, seed);
        this.heights = new byte[16][16];
    }
    
    public void recycle() {
        this.success = true;
        MinimapTile.recycled.add(this);
    }
    
    public static boolean isSlimeChunk(final ModSettings settings, final int xPosition, final int zPosition, final Long seed) {
        try {
            if (seed == null) {
                return false;
            }
            final Random rnd = new Random(seed + xPosition * xPosition * 4987142 + xPosition * 5947611 + zPosition * zPosition * 4392871L + zPosition * 389711 ^ 0x3AD8025FL);
            return rnd.nextInt(10) == 0;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public boolean isWasTransfered() {
        return this.wasTransfered;
    }
    
    public void setWasTransfered(final boolean wasTransfered) {
        this.wasTransfered = wasTransfered;
    }
    
    public boolean isChunkGrid() {
        return this.chunkGrid;
    }
    
    public boolean isSlimeChunk() {
        return this.slimeChunk;
    }
    
    public int getRed(final int l, final int x, final int z) {
        return this.red[l][x][z] & 0xFF;
    }
    
    public int getGreen(final int l, final int x, final int z) {
        return this.green[l][x][z] & 0xFF;
    }
    
    public int getBlue(final int l, final int x, final int z) {
        return this.blue[l][x][z] & 0xFF;
    }
    
    public void setRGB(final int l, final int x, final int z, final int r, final int g, final int b) {
        this.red[l][x][z] = (byte)r;
        this.green[l][x][z] = (byte)g;
        this.blue[l][x][z] = (byte)b;
    }
    
    public boolean isSuccess() {
        return this.success;
    }
    
    public void setSuccess(final boolean success) {
        this.success = success;
    }
    
    public int getX() {
        return this.X;
    }
    
    public int getZ() {
        return this.Z;
    }
    
    public int getHeight(final int x, final int z) {
        return this.heights[x][z] & 0xFF;
    }
    
    public void setHeight(final int x, final int z, final int h) {
        this.heights[x][z] = (byte)h;
    }
    
    public boolean pixelChanged(final int x, final int z, final long code, final byte add, final byte add2, final byte verticalSlope, final byte diagonalSlope) {
        return this.comparisonCodesAdd[x][z] != add || this.comparisonCodesAdd2[x][z] != add2 || this.comparisonCodes[x][z] != code || this.verticalSlopes[x][z] != verticalSlope || this.diagonalSlopes[x][z] != diagonalSlope;
    }
    
    public void setCode(final int x, final int z, final long code, final byte add, final byte add2, final byte verticalSlope, final byte diagonalSlope) {
        this.comparisonCodes[x][z] = code;
        this.comparisonCodesAdd[x][z] = add;
        this.comparisonCodesAdd2[x][z] = add2;
        this.verticalSlopes[x][z] = verticalSlope;
        this.diagonalSlopes[x][z] = diagonalSlope;
    }
    
    static {
        MinimapTile.recycled = new ArrayList<MinimapTile>();
    }
}
