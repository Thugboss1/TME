// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.IdentityHashMap;
import java.util.Map;
import net.optifine.render.RenderEnv;

public class ConnectedTexturesCompact
{
    private static final int COMPACT_NONE = 0;
    private static final int COMPACT_ALL = 1;
    private static final int COMPACT_V = 2;
    private static final int COMPACT_H = 3;
    private static final int COMPACT_HV = 4;
    
    public static bvp[] getConnectedTextureCtmCompact(final int ctmIndex, final ConnectedProperties cp, final int side, final bvp quad, final RenderEnv renderEnv) {
        if (cp.ctmTileIndexes != null && ctmIndex >= 0 && ctmIndex < cp.ctmTileIndexes.length) {
            final int tileIndex = cp.ctmTileIndexes[ctmIndex];
            if (tileIndex >= 0 && tileIndex <= cp.tileIcons.length) {
                return getQuadsCompact(tileIndex, cp.tileIcons, quad, renderEnv);
            }
        }
        switch (ctmIndex) {
            case 1: {
                return getQuadsCompactH(0, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 2: {
                return getQuadsCompact(3, cp.tileIcons, quad, renderEnv);
            }
            case 3: {
                return getQuadsCompactH(3, 0, cp.tileIcons, side, quad, renderEnv);
            }
            case 12: {
                return getQuadsCompactV(0, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 24: {
                return getQuadsCompact(2, cp.tileIcons, quad, renderEnv);
            }
            case 36: {
                return getQuadsCompactV(2, 0, cp.tileIcons, side, quad, renderEnv);
            }
            case 13: {
                return getQuadsCompact4(0, 3, 2, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 14: {
                return getQuadsCompactV(3, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 15: {
                return getQuadsCompact4(3, 0, 1, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 25: {
                return getQuadsCompactH(2, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 26: {
                return getQuadsCompact(1, cp.tileIcons, quad, renderEnv);
            }
            case 27: {
                return getQuadsCompactH(1, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 37: {
                return getQuadsCompact4(2, 1, 0, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 38: {
                return getQuadsCompactV(1, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 39: {
                return getQuadsCompact4(1, 2, 3, 0, cp.tileIcons, side, quad, renderEnv);
            }
            case 4: {
                return getQuadsCompact4(0, 3, 2, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 5: {
                return getQuadsCompact4(3, 0, 4, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 16: {
                return getQuadsCompact4(2, 4, 0, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 17: {
                return getQuadsCompact4(4, 2, 3, 0, cp.tileIcons, side, quad, renderEnv);
            }
            case 28: {
                return getQuadsCompact4(2, 4, 2, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 29: {
                return getQuadsCompact4(3, 3, 1, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 40: {
                return getQuadsCompact4(4, 1, 3, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 41: {
                return getQuadsCompact4(1, 2, 4, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 6: {
                return getQuadsCompact4(2, 4, 2, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 7: {
                return getQuadsCompact4(3, 3, 4, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 18: {
                return getQuadsCompact4(4, 4, 3, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 19: {
                return getQuadsCompact4(4, 2, 4, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 30: {
                return getQuadsCompact4(2, 1, 2, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 31: {
                return getQuadsCompact4(3, 3, 4, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 42: {
                return getQuadsCompact4(1, 4, 3, 3, cp.tileIcons, side, quad, renderEnv);
            }
            case 43: {
                return getQuadsCompact4(4, 2, 1, 2, cp.tileIcons, side, quad, renderEnv);
            }
            case 8: {
                return getQuadsCompact4(4, 1, 4, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 9: {
                return getQuadsCompact4(4, 4, 4, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 20: {
                return getQuadsCompact4(1, 4, 4, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 21: {
                return getQuadsCompact4(4, 4, 1, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 32: {
                return getQuadsCompact4(1, 1, 1, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 33: {
                return getQuadsCompact4(1, 1, 4, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 44: {
                return getQuadsCompact4(1, 4, 1, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 45: {
                return getQuadsCompact4(4, 1, 1, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 10: {
                return getQuadsCompact4(1, 4, 1, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 11: {
                return getQuadsCompact4(1, 1, 4, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 22: {
                return getQuadsCompact4(4, 4, 1, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 23: {
                return getQuadsCompact4(4, 1, 4, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 34: {
                return getQuadsCompact4(4, 1, 1, 4, cp.tileIcons, side, quad, renderEnv);
            }
            case 35: {
                return getQuadsCompact4(1, 4, 4, 1, cp.tileIcons, side, quad, renderEnv);
            }
            case 46: {
                return getQuadsCompact(4, cp.tileIcons, quad, renderEnv);
            }
            default: {
                return getQuadsCompact(0, cp.tileIcons, quad, renderEnv);
            }
        }
    }
    
    private static bvp[] getQuadsCompactH(final int indexLeft, final int indexRight, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        return getQuadsCompact(Dir.LEFT, indexLeft, Dir.RIGHT, indexRight, sprites, side, quad, renderEnv);
    }
    
    private static bvp[] getQuadsCompactV(final int indexUp, final int indexDown, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        return getQuadsCompact(Dir.UP, indexUp, Dir.DOWN, indexDown, sprites, side, quad, renderEnv);
    }
    
    private static bvp[] getQuadsCompact4(final int upLeft, final int upRight, final int downLeft, final int downRight, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        if (upLeft == upRight) {
            if (downLeft == downRight) {
                return getQuadsCompact(Dir.UP, upLeft, Dir.DOWN, downLeft, sprites, side, quad, renderEnv);
            }
            return getQuadsCompact(Dir.UP, upLeft, Dir.DOWN_LEFT, downLeft, Dir.DOWN_RIGHT, downRight, sprites, side, quad, renderEnv);
        }
        else {
            if (downLeft == downRight) {
                return getQuadsCompact(Dir.UP_LEFT, upLeft, Dir.UP_RIGHT, upRight, Dir.DOWN, downLeft, sprites, side, quad, renderEnv);
            }
            if (upLeft == downLeft) {
                if (upRight == downRight) {
                    return getQuadsCompact(Dir.LEFT, upLeft, Dir.RIGHT, upRight, sprites, side, quad, renderEnv);
                }
                return getQuadsCompact(Dir.LEFT, upLeft, Dir.UP_RIGHT, upRight, Dir.DOWN_RIGHT, downRight, sprites, side, quad, renderEnv);
            }
            else {
                if (upRight == downRight) {
                    return getQuadsCompact(Dir.UP_LEFT, upLeft, Dir.DOWN_LEFT, downLeft, Dir.RIGHT, upRight, sprites, side, quad, renderEnv);
                }
                return getQuadsCompact(Dir.UP_LEFT, upLeft, Dir.UP_RIGHT, upRight, Dir.DOWN_LEFT, downLeft, Dir.DOWN_RIGHT, downRight, sprites, side, quad, renderEnv);
            }
        }
    }
    
    private static bvp[] getQuadsCompact(final int index, final cdq[] sprites, final bvp quad, final RenderEnv renderEnv) {
        final cdq sprite = sprites[index];
        return ConnectedTextures.getQuads(sprite, quad, renderEnv);
    }
    
    private static bvp[] getQuadsCompact(final Dir dir1, final int index1, final Dir dir2, final int index2, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        final bvp quad2 = getQuadCompact(sprites[index1], dir1, side, quad, renderEnv);
        final bvp quad3 = getQuadCompact(sprites[index2], dir2, side, quad, renderEnv);
        return renderEnv.getArrayQuadsCtm(quad2, quad3);
    }
    
    private static bvp[] getQuadsCompact(final Dir dir1, final int index1, final Dir dir2, final int index2, final Dir dir3, final int index3, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        final bvp quad2 = getQuadCompact(sprites[index1], dir1, side, quad, renderEnv);
        final bvp quad3 = getQuadCompact(sprites[index2], dir2, side, quad, renderEnv);
        final bvp quad4 = getQuadCompact(sprites[index3], dir3, side, quad, renderEnv);
        return renderEnv.getArrayQuadsCtm(quad2, quad3, quad4);
    }
    
    private static bvp[] getQuadsCompact(final Dir dir1, final int index1, final Dir dir2, final int index2, final Dir dir3, final int index3, final Dir dir4, final int index4, final cdq[] sprites, final int side, final bvp quad, final RenderEnv renderEnv) {
        final bvp quad2 = getQuadCompact(sprites[index1], dir1, side, quad, renderEnv);
        final bvp quad3 = getQuadCompact(sprites[index2], dir2, side, quad, renderEnv);
        final bvp quad4 = getQuadCompact(sprites[index3], dir3, side, quad, renderEnv);
        final bvp quad5 = getQuadCompact(sprites[index4], dir4, side, quad, renderEnv);
        return renderEnv.getArrayQuadsCtm(quad2, quad3, quad4, quad5);
    }
    
    private static bvp getQuadCompact(final cdq sprite, final Dir dir, final int side, final bvp quad, final RenderEnv renderEnv) {
        switch (dir) {
            case UP: {
                return getQuadCompact(sprite, dir, 0, 0, 16, 8, side, quad, renderEnv);
            }
            case UP_RIGHT: {
                return getQuadCompact(sprite, dir, 8, 0, 16, 8, side, quad, renderEnv);
            }
            case RIGHT: {
                return getQuadCompact(sprite, dir, 8, 0, 16, 16, side, quad, renderEnv);
            }
            case DOWN_RIGHT: {
                return getQuadCompact(sprite, dir, 8, 8, 16, 16, side, quad, renderEnv);
            }
            case DOWN: {
                return getQuadCompact(sprite, dir, 0, 8, 16, 16, side, quad, renderEnv);
            }
            case DOWN_LEFT: {
                return getQuadCompact(sprite, dir, 0, 8, 8, 16, side, quad, renderEnv);
            }
            case LEFT: {
                return getQuadCompact(sprite, dir, 0, 0, 8, 16, side, quad, renderEnv);
            }
            case UP_LEFT: {
                return getQuadCompact(sprite, dir, 0, 0, 8, 8, side, quad, renderEnv);
            }
            default: {
                return quad;
            }
        }
    }
    
    private static bvp getQuadCompact(final cdq sprite, final Dir dir, final int x1, final int y1, final int x2, final int y2, final int side, final bvp quadIn, final RenderEnv renderEnv) {
        final Map[][] spriteQuadCompactMaps = ConnectedTextures.getSpriteQuadCompactMaps();
        if (spriteQuadCompactMaps == null) {
            return quadIn;
        }
        final int spriteIndex = sprite.getIndexInMap();
        if (spriteIndex < 0 || spriteIndex >= spriteQuadCompactMaps.length) {
            return quadIn;
        }
        Map[] quadMaps = spriteQuadCompactMaps[spriteIndex];
        if (quadMaps == null) {
            quadMaps = new Map[Dir.VALUES.length];
            spriteQuadCompactMaps[spriteIndex] = quadMaps;
        }
        Map<bvp, bvp> quadMap = quadMaps[dir.ordinal()];
        if (quadMap == null) {
            quadMap = new IdentityHashMap<bvp, bvp>(1);
            quadMaps[dir.ordinal()] = quadMap;
        }
        bvp quad = quadMap.get(quadIn);
        if (quad == null) {
            quad = makeSpriteQuadCompact(quadIn, sprite, side, x1, y1, x2, y2);
            quadMap.put(quadIn, quad);
        }
        return quad;
    }
    
    private static bvp makeSpriteQuadCompact(final bvp quad, final cdq sprite, final int side, final int x1, final int y1, final int x2, final int y2) {
        final int[] data = quad.b().clone();
        final cdq spriteFrom = quad.a();
        for (int i = 0; i < 4; ++i) {
            fixVertexCompact(data, i, spriteFrom, sprite, side, x1, y1, x2, y2);
        }
        final bvp bq = new bvp(data, quad.d(), quad.e(), sprite);
        return bq;
    }
    
    private static void fixVertexCompact(final int[] data, final int vertex, final cdq spriteFrom, final cdq spriteTo, final int side, final int x1, final int y1, final int x2, final int y2) {
        final int mul = data.length / 4;
        final int pos = mul * vertex;
        final float u = Float.intBitsToFloat(data[pos + 4]);
        final float v = Float.intBitsToFloat(data[pos + 4 + 1]);
        double su16 = spriteFrom.getSpriteU16(u);
        double sv16 = spriteFrom.getSpriteV16(v);
        float x3 = Float.intBitsToFloat(data[pos + 0]);
        float y3 = Float.intBitsToFloat(data[pos + 1]);
        float z = Float.intBitsToFloat(data[pos + 2]);
        float cu = 0.0f;
        float cv = 0.0f;
        switch (side) {
            case 0: {
                cu = x3;
                cv = 1.0f - z;
                break;
            }
            case 1: {
                cu = x3;
                cv = z;
                break;
            }
            case 5: {
                cu = 1.0f - z;
                cv = 1.0f - y3;
                break;
            }
            case 4: {
                cu = z;
                cv = 1.0f - y3;
                break;
            }
            case 3: {
                cu = x3;
                cv = 1.0f - y3;
                break;
            }
            case 2: {
                cu = 1.0f - x3;
                cv = 1.0f - y3;
                break;
            }
            default: {
                return;
            }
        }
        final float u16F = 15.968f;
        final float v16F = 15.968f;
        if (su16 < x1) {
            cu += (float)((x1 - su16) / u16F);
            su16 = x1;
        }
        if (su16 > x2) {
            cu -= (float)((su16 - x2) / u16F);
            su16 = x2;
        }
        if (sv16 < y1) {
            cv += (float)((y1 - sv16) / v16F);
            sv16 = y1;
        }
        if (sv16 > y2) {
            cv -= (float)((sv16 - y2) / v16F);
            sv16 = y2;
        }
        switch (side) {
            case 0: {
                x3 = cu;
                z = 1.0f - cv;
                break;
            }
            case 1: {
                x3 = cu;
                z = cv;
                break;
            }
            case 5: {
                z = 1.0f - cu;
                y3 = 1.0f - cv;
                break;
            }
            case 4: {
                z = cu;
                y3 = 1.0f - cv;
                break;
            }
            case 3: {
                x3 = cu;
                y3 = 1.0f - cv;
                break;
            }
            case 2: {
                x3 = 1.0f - cu;
                y3 = 1.0f - cv;
                break;
            }
            default: {
                return;
            }
        }
        data[pos + 4] = Float.floatToRawIntBits(spriteTo.a(su16));
        data[pos + 4 + 1] = Float.floatToRawIntBits(spriteTo.b(sv16));
        data[pos + 0] = Float.floatToRawIntBits(x3);
        data[pos + 1] = Float.floatToRawIntBits(y3);
        data[pos + 2] = Float.floatToRawIntBits(z);
    }
    
    private enum Dir
    {
        UP, 
        UP_RIGHT, 
        RIGHT, 
        DOWN_RIGHT, 
        DOWN, 
        DOWN_LEFT, 
        LEFT, 
        UP_LEFT;
        
        public static final Dir[] VALUES;
        
        static {
            VALUES = values();
        }
    }
}
