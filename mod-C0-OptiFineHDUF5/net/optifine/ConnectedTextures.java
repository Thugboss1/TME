// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Properties;
import java.io.InputStream;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import java.util.Arrays;
import net.optifine.util.ResUtils;
import net.optifine.reflect.Reflector;
import net.optifine.config.Matches;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.util.TileEntityUtils;
import java.util.List;
import net.optifine.model.BlockModelUtils;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import net.optifine.render.RenderEnv;
import java.util.Map;

public class ConnectedTextures
{
    private static Map[] spriteQuadMaps;
    private static Map[] spriteQuadFullMaps;
    private static Map[][] spriteQuadCompactMaps;
    private static ConnectedProperties[][] blockProperties;
    private static ConnectedProperties[][] tileProperties;
    private static boolean multipass;
    protected static final int UNKNOWN = -1;
    protected static final int Y_NEG_DOWN = 0;
    protected static final int Y_POS_UP = 1;
    protected static final int Z_NEG_NORTH = 2;
    protected static final int Z_POS_SOUTH = 3;
    protected static final int X_NEG_WEST = 4;
    protected static final int X_POS_EAST = 5;
    private static final int Y_AXIS = 0;
    private static final int Z_AXIS = 1;
    private static final int X_AXIS = 2;
    public static final awt AIR_DEFAULT_STATE;
    private static cdq emptySprite;
    private static final BlockDir[] SIDES_Y_NEG_DOWN;
    private static final BlockDir[] SIDES_Y_POS_UP;
    private static final BlockDir[] SIDES_Z_NEG_NORTH;
    private static final BlockDir[] SIDES_Z_POS_SOUTH;
    private static final BlockDir[] SIDES_X_NEG_WEST;
    private static final BlockDir[] SIDES_X_POS_EAST;
    private static final BlockDir[] SIDES_Z_NEG_NORTH_Z_AXIS;
    private static final BlockDir[] SIDES_X_POS_EAST_X_AXIS;
    private static final BlockDir[] EDGES_Y_NEG_DOWN;
    private static final BlockDir[] EDGES_Y_POS_UP;
    private static final BlockDir[] EDGES_Z_NEG_NORTH;
    private static final BlockDir[] EDGES_Z_POS_SOUTH;
    private static final BlockDir[] EDGES_X_NEG_WEST;
    private static final BlockDir[] EDGES_X_POS_EAST;
    private static final BlockDir[] EDGES_Z_NEG_NORTH_Z_AXIS;
    private static final BlockDir[] EDGES_X_POS_EAST_X_AXIS;
    public static final cdq SPRITE_DEFAULT;
    
    public static bvp[] getConnectedTexture(final amy blockAccess, final awt blockState, final et blockPos, bvp quad, final RenderEnv renderEnv) {
        final cdq spriteIn = quad.a();
        if (spriteIn == null) {
            return renderEnv.getArrayQuadsCtm(quad);
        }
        final aow block = blockState.u();
        if (skipConnectedTexture(blockAccess, blockState, blockPos, quad, renderEnv)) {
            quad = getQuad(ConnectedTextures.emptySprite, quad);
            return renderEnv.getArrayQuadsCtm(quad);
        }
        final fa side = quad.e();
        final bvp[] quads = getConnectedTextureMultiPass(blockAccess, blockState, blockPos, side, quad, renderEnv);
        return quads;
    }
    
    private static boolean skipConnectedTexture(final amy blockAccess, final awt blockState, final et blockPos, final bvp quad, final RenderEnv renderEnv) {
        final aow block = blockState.u();
        if (block instanceof auo) {
            final fa face = quad.e();
            if (face != fa.b && face != fa.a) {
                return false;
            }
            if (!quad.isFaceQuad()) {
                return false;
            }
            final et posNeighbour = blockPos.a(quad.e());
            awt stateNeighbour = blockAccess.o(posNeighbour);
            if (stateNeighbour.u() != block) {
                return false;
            }
            if (block == aox.cH && stateNeighbour.c((axj)aub.a) != blockState.c((axj)aub.a)) {
                return false;
            }
            stateNeighbour = stateNeighbour.c(blockAccess, posNeighbour);
            final double midX = quad.getMidX();
            if (midX < 0.4) {
                if (stateNeighbour.c((axj)auo.e)) {
                    return true;
                }
            }
            else if (midX > 0.6) {
                if (stateNeighbour.c((axj)auo.c)) {
                    return true;
                }
            }
            else {
                final double midZ = quad.getMidZ();
                if (midZ < 0.4) {
                    if (stateNeighbour.c((axj)auo.b)) {
                        return true;
                    }
                }
                else {
                    if (midZ <= 0.6) {
                        return true;
                    }
                    if (stateNeighbour.c((axj)auo.d)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    protected static bvp[] getQuads(final cdq sprite, final bvp quadIn, final RenderEnv renderEnv) {
        if (sprite == null) {
            return null;
        }
        if (sprite == ConnectedTextures.SPRITE_DEFAULT) {
            return renderEnv.getArrayQuadsCtm(quadIn);
        }
        final bvp quad = getQuad(sprite, quadIn);
        final bvp[] quads = renderEnv.getArrayQuadsCtm(quad);
        return quads;
    }
    
    private static synchronized bvp getQuad(final cdq sprite, final bvp quadIn) {
        if (ConnectedTextures.spriteQuadMaps == null) {
            return quadIn;
        }
        final int spriteIndex = sprite.getIndexInMap();
        if (spriteIndex < 0 || spriteIndex >= ConnectedTextures.spriteQuadMaps.length) {
            return quadIn;
        }
        Map quadMap = ConnectedTextures.spriteQuadMaps[spriteIndex];
        if (quadMap == null) {
            quadMap = new IdentityHashMap(1);
            ConnectedTextures.spriteQuadMaps[spriteIndex] = quadMap;
        }
        bvp quad = quadMap.get(quadIn);
        if (quad == null) {
            quad = makeSpriteQuad(quadIn, sprite);
            quadMap.put(quadIn, quad);
        }
        return quad;
    }
    
    private static synchronized bvp getQuadFull(final cdq sprite, final bvp quadIn, final int tintIndex) {
        if (ConnectedTextures.spriteQuadFullMaps == null) {
            return null;
        }
        if (sprite == null) {
            return null;
        }
        final int spriteIndex = sprite.getIndexInMap();
        if (spriteIndex < 0 || spriteIndex >= ConnectedTextures.spriteQuadFullMaps.length) {
            return null;
        }
        Map quadMap = ConnectedTextures.spriteQuadFullMaps[spriteIndex];
        if (quadMap == null) {
            quadMap = new EnumMap(fa.class);
            ConnectedTextures.spriteQuadFullMaps[spriteIndex] = quadMap;
        }
        final fa face = quadIn.e();
        bvp quad = quadMap.get(face);
        if (quad == null) {
            quad = BlockModelUtils.makeBakedQuad(face, sprite, tintIndex);
            quadMap.put(face, quad);
        }
        return quad;
    }
    
    private static bvp makeSpriteQuad(final bvp quad, final cdq sprite) {
        final int[] data = quad.b().clone();
        final cdq spriteFrom = quad.a();
        for (int i = 0; i < 4; ++i) {
            fixVertex(data, i, spriteFrom, sprite);
        }
        final bvp bq = new bvp(data, quad.d(), quad.e(), sprite);
        return bq;
    }
    
    private static void fixVertex(final int[] data, final int vertex, final cdq spriteFrom, final cdq spriteTo) {
        final int mul = data.length / 4;
        final int pos = mul * vertex;
        final float u = Float.intBitsToFloat(data[pos + 4]);
        final float v = Float.intBitsToFloat(data[pos + 4 + 1]);
        final double su16 = spriteFrom.getSpriteU16(u);
        final double sv16 = spriteFrom.getSpriteV16(v);
        data[pos + 4] = Float.floatToRawIntBits(spriteTo.a(su16));
        data[pos + 4 + 1] = Float.floatToRawIntBits(spriteTo.b(sv16));
    }
    
    private static bvp[] getConnectedTextureMultiPass(final amy blockAccess, final awt blockState, final et blockPos, final fa side, final bvp quad, final RenderEnv renderEnv) {
        final bvp[] quads = getConnectedTextureSingle(blockAccess, blockState, blockPos, side, quad, true, 0, renderEnv);
        if (!ConnectedTextures.multipass) {
            return quads;
        }
        if (quads.length == 1 && quads[0] == quad) {
            return quads;
        }
        final List<bvp> listQuads = renderEnv.getListQuadsCtmMultipass(quads);
        for (int q = 0; q < listQuads.size(); ++q) {
            bvp mpQuad;
            final bvp newQuad = mpQuad = listQuads.get(q);
            for (int i = 0; i < 3; ++i) {
                final bvp[] newMpQuads = getConnectedTextureSingle(blockAccess, blockState, blockPos, side, mpQuad, false, i + 1, renderEnv);
                if (newMpQuads.length != 1) {
                    break;
                }
                if (newMpQuads[0] == mpQuad) {
                    break;
                }
                mpQuad = newMpQuads[0];
            }
            listQuads.set(q, mpQuad);
        }
        for (int j = 0; j < quads.length; ++j) {
            quads[j] = listQuads.get(j);
        }
        return quads;
    }
    
    public static bvp[] getConnectedTextureSingle(final amy blockAccess, final awt blockState, final et blockPos, final fa facing, final bvp quad, final boolean checkBlocks, final int pass, final RenderEnv renderEnv) {
        final aow block = blockState.u();
        if (!(blockState instanceof awp)) {
            return renderEnv.getArrayQuadsCtm(quad);
        }
        final awp blockStateBase = (awp)blockState;
        final cdq icon = quad.a();
        if (ConnectedTextures.tileProperties != null) {
            final int iconId = icon.getIndexInMap();
            if (iconId >= 0 && iconId < ConnectedTextures.tileProperties.length) {
                final ConnectedProperties[] cps = ConnectedTextures.tileProperties[iconId];
                if (cps != null) {
                    final int side = getSide(facing);
                    for (int i = 0; i < cps.length; ++i) {
                        final ConnectedProperties cp = cps[i];
                        if (cp != null) {
                            if (cp.matchesBlockId(blockStateBase.getBlockId())) {
                                final bvp[] newQuads = getConnectedTexture(cp, blockAccess, blockStateBase, blockPos, side, quad, pass, renderEnv);
                                if (newQuads != null) {
                                    return newQuads;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (ConnectedTextures.blockProperties != null && checkBlocks) {
            final int blockId = renderEnv.getBlockId();
            if (blockId >= 0 && blockId < ConnectedTextures.blockProperties.length) {
                final ConnectedProperties[] cps = ConnectedTextures.blockProperties[blockId];
                if (cps != null) {
                    final int side = getSide(facing);
                    for (int i = 0; i < cps.length; ++i) {
                        final ConnectedProperties cp = cps[i];
                        if (cp != null) {
                            if (cp.matchesIcon(icon)) {
                                final bvp[] newQuads = getConnectedTexture(cp, blockAccess, blockStateBase, blockPos, side, quad, pass, renderEnv);
                                if (newQuads != null) {
                                    return newQuads;
                                }
                            }
                        }
                    }
                }
            }
        }
        return renderEnv.getArrayQuadsCtm(quad);
    }
    
    public static int getSide(final fa facing) {
        if (facing == null) {
            return -1;
        }
        switch (facing) {
            case a: {
                return 0;
            }
            case b: {
                return 1;
            }
            case f: {
                return 5;
            }
            case e: {
                return 4;
            }
            case c: {
                return 2;
            }
            case d: {
                return 3;
            }
            default: {
                return -1;
            }
        }
    }
    
    private static fa getFacing(final int side) {
        switch (side) {
            case 0: {
                return fa.a;
            }
            case 1: {
                return fa.b;
            }
            case 5: {
                return fa.f;
            }
            case 4: {
                return fa.e;
            }
            case 2: {
                return fa.c;
            }
            case 3: {
                return fa.d;
            }
            default: {
                return fa.b;
            }
        }
    }
    
    private static bvp[] getConnectedTexture(final ConnectedProperties cp, final amy blockAccess, final awp blockState, final et blockPos, final int side, final bvp quad, final int pass, final RenderEnv renderEnv) {
        int vertAxis = 0;
        int metadataCheck;
        final int metadata = metadataCheck = blockState.getMetadata();
        final aow block = blockState.u();
        if (block instanceof atl) {
            vertAxis = getWoodAxis(side, metadata);
            if (cp.getMetadataMax() <= 3) {
                metadataCheck &= 0x3;
            }
        }
        if (block instanceof ata) {
            vertAxis = getQuartzAxis(side, metadata);
            if (cp.getMetadataMax() <= 2 && metadataCheck > 2) {
                metadataCheck = 2;
            }
        }
        if (!cp.matchesBlock(blockState.getBlockId(), metadataCheck)) {
            return null;
        }
        if (side >= 0 && cp.faces != 63) {
            int sideCheck = side;
            if (vertAxis != 0) {
                sideCheck = fixSideByAxis(side, vertAxis);
            }
            if ((1 << sideCheck & cp.faces) == 0x0) {
                return null;
            }
        }
        final int y = blockPos.q();
        if (cp.heights != null && !cp.heights.isInRange(y)) {
            return null;
        }
        if (cp.biomes != null) {
            final anh blockBiome = blockAccess.b(blockPos);
            if (!cp.matchesBiome(blockBiome)) {
                return null;
            }
        }
        if (cp.nbtName != null) {
            final String name = TileEntityUtils.getTileEntityName(blockAccess, blockPos);
            if (!cp.nbtName.matchesValue(name)) {
                return null;
            }
        }
        final cdq icon = quad.a();
        switch (cp.method) {
            case 10: {
                if (pass != 0) {
                    break;
                }
                return getConnectedTextureCtmCompact(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, quad, metadata, renderEnv);
            }
            case 1: {
                return getQuads(getConnectedTextureCtm(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata, renderEnv), quad, renderEnv);
            }
            case 2: {
                return getQuads(getConnectedTextureHorizontal(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata), quad, renderEnv);
            }
            case 6: {
                return getQuads(getConnectedTextureVertical(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata), quad, renderEnv);
            }
            case 3: {
                return getQuads(getConnectedTextureTop(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata), quad, renderEnv);
            }
            case 4: {
                return getQuads(getConnectedTextureRandom(cp, blockAccess, blockState, blockPos, side), quad, renderEnv);
            }
            case 5: {
                return getQuads(getConnectedTextureRepeat(cp, blockPos, side), quad, renderEnv);
            }
            case 7: {
                return getQuads(getConnectedTextureFixed(cp), quad, renderEnv);
            }
            case 8: {
                return getQuads(getConnectedTextureHorizontalVertical(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata), quad, renderEnv);
            }
            case 9: {
                return getQuads(getConnectedTextureVerticalHorizontal(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, icon, metadata), quad, renderEnv);
            }
            case 11: {
                return getConnectedTextureOverlay(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, quad, metadata, renderEnv);
            }
            case 12: {
                return getConnectedTextureOverlayFixed(cp, quad, renderEnv);
            }
            case 13: {
                return getConnectedTextureOverlayRandom(cp, blockAccess, blockState, blockPos, side, quad, renderEnv);
            }
            case 14: {
                return getConnectedTextureOverlayRepeat(cp, blockPos, side, quad, renderEnv);
            }
            case 15: {
                return getConnectedTextureOverlayCtm(cp, blockAccess, (awt)blockState, blockPos, vertAxis, side, quad, metadata, renderEnv);
            }
        }
        return null;
    }
    
    private static int fixSideByAxis(final int side, final int vertAxis) {
        switch (vertAxis) {
            case 0: {
                return side;
            }
            case 1: {
                switch (side) {
                    case 0: {
                        return 2;
                    }
                    case 1: {
                        return 3;
                    }
                    case 2: {
                        return 1;
                    }
                    case 3: {
                        return 0;
                    }
                    default: {
                        return side;
                    }
                }
                break;
            }
            case 2: {
                switch (side) {
                    case 0: {
                        return 4;
                    }
                    case 1: {
                        return 5;
                    }
                    case 4: {
                        return 1;
                    }
                    case 5: {
                        return 0;
                    }
                    default: {
                        return side;
                    }
                }
                break;
            }
            default: {
                return side;
            }
        }
    }
    
    private static int getWoodAxis(final int side, final int metadata) {
        final int orient = (metadata & 0xC) >> 2;
        switch (orient) {
            case 1: {
                return 2;
            }
            case 2: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }
    
    private static int getQuartzAxis(final int side, final int metadata) {
        switch (metadata) {
            case 3: {
                return 2;
            }
            case 4: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }
    
    private static cdq getConnectedTextureRandom(final ConnectedProperties cp, final amy blockAccess, final awp blockState, et blockPos, final int side) {
        if (cp.tileIcons.length == 1) {
            return cp.tileIcons[0];
        }
        final int face = side / cp.symmetry * cp.symmetry;
        if (cp.linked) {
            et posDown = blockPos.b();
            for (awt bsDown = blockAccess.o(posDown); bsDown.u() == blockState.u(); bsDown = blockAccess.o(posDown)) {
                blockPos = posDown;
                posDown = blockPos.b();
                if (posDown.q() < 0) {
                    break;
                }
            }
        }
        int rand = Config.getRandom(blockPos, face) & Integer.MAX_VALUE;
        for (int i = 0; i < cp.randomLoops; ++i) {
            rand = Config.intHash(rand);
        }
        int index = 0;
        if (cp.weights == null) {
            index = rand % cp.tileIcons.length;
        }
        else {
            final int randWeight = rand % cp.sumAllWeights;
            final int[] sumWeights = cp.sumWeights;
            for (int j = 0; j < sumWeights.length; ++j) {
                if (randWeight < sumWeights[j]) {
                    index = j;
                    break;
                }
            }
        }
        return cp.tileIcons[index];
    }
    
    private static cdq getConnectedTextureFixed(final ConnectedProperties cp) {
        return cp.tileIcons[0];
    }
    
    private static cdq getConnectedTextureRepeat(final ConnectedProperties cp, final et blockPos, final int side) {
        if (cp.tileIcons.length == 1) {
            return cp.tileIcons[0];
        }
        final int x = blockPos.p();
        final int y = blockPos.q();
        final int z = blockPos.r();
        int nx = 0;
        int ny = 0;
        switch (side) {
            case 0: {
                nx = x;
                ny = -z - 1;
                break;
            }
            case 1: {
                nx = x;
                ny = z;
                break;
            }
            case 2: {
                nx = -x - 1;
                ny = -y;
                break;
            }
            case 3: {
                nx = x;
                ny = -y;
                break;
            }
            case 4: {
                nx = z;
                ny = -y;
                break;
            }
            case 5: {
                nx = -z - 1;
                ny = -y;
                break;
            }
        }
        nx %= cp.width;
        ny %= cp.height;
        if (nx < 0) {
            nx += cp.width;
        }
        if (ny < 0) {
            ny += cp.height;
        }
        final int index = ny * cp.width + nx;
        return cp.tileIcons[index];
    }
    
    private static cdq getConnectedTextureCtm(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata, final RenderEnv renderEnv) {
        final int index = getConnectedTextureCtmIndex(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata, renderEnv);
        return cp.tileIcons[index];
    }
    
    private static synchronized bvp[] getConnectedTextureCtmCompact(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final bvp quad, final int metadata, final RenderEnv renderEnv) {
        final cdq icon = quad.a();
        final int index = getConnectedTextureCtmIndex(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata, renderEnv);
        return ConnectedTexturesCompact.getConnectedTextureCtmCompact(index, cp, side, quad, renderEnv);
    }
    
    private static bvp[] getConnectedTextureOverlay(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final bvp quad, final int metadata, final RenderEnv renderEnv) {
        if (!quad.isFullQuad()) {
            return null;
        }
        final cdq icon = quad.a();
        final BlockDir[] dirSides = getSideDirections(side, vertAxis);
        final boolean[] sides = renderEnv.getBorderFlags();
        for (int i = 0; i < 4; ++i) {
            sides[i] = isNeighbourOverlay(cp, blockAccess, blockState, dirSides[i].offset(blockPos), side, icon, metadata);
        }
        final ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(cp.layer);
        try {
            if (sides[0] && sides[1] && sides[2] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[8], quad, cp.tintIndex), cp.tintBlockState);
                return null;
            }
            if (sides[0] && sides[1] && sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[5], quad, cp.tintIndex), cp.tintBlockState);
                return null;
            }
            if (sides[0] && sides[2] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[6], quad, cp.tintIndex), cp.tintBlockState);
                return null;
            }
            if (sides[1] && sides[2] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[12], quad, cp.tintIndex), cp.tintBlockState);
                return null;
            }
            if (sides[0] && sides[1] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[13], quad, cp.tintIndex), cp.tintBlockState);
                return null;
            }
            final BlockDir[] dirEdges = getEdgeDirections(side, vertAxis);
            final boolean[] edges = renderEnv.getBorderFlags2();
            for (int j = 0; j < 4; ++j) {
                edges[j] = isNeighbourOverlay(cp, blockAccess, blockState, dirEdges[j].offset(blockPos), side, icon, metadata);
            }
            if (sides[1] && sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[3], quad, cp.tintIndex), cp.tintBlockState);
                if (edges[3]) {
                    listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[16], quad, cp.tintIndex), cp.tintBlockState);
                }
                return null;
            }
            if (sides[0] && sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[4], quad, cp.tintIndex), cp.tintBlockState);
                if (edges[2]) {
                    listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[14], quad, cp.tintIndex), cp.tintBlockState);
                }
                return null;
            }
            if (sides[1] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[10], quad, cp.tintIndex), cp.tintBlockState);
                if (edges[1]) {
                    listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[2], quad, cp.tintIndex), cp.tintBlockState);
                }
                return null;
            }
            if (sides[0] && sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[11], quad, cp.tintIndex), cp.tintBlockState);
                if (edges[0]) {
                    listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[0], quad, cp.tintIndex), cp.tintBlockState);
                }
                return null;
            }
            final boolean[] sidesMatch = renderEnv.getBorderFlags3();
            for (int k = 0; k < 4; ++k) {
                sidesMatch[k] = isNeighbourMatching(cp, blockAccess, blockState, dirSides[k].offset(blockPos), side, icon, metadata);
            }
            if (sides[0]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[9], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (sides[1]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[7], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[1], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[15], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (edges[0] && (sidesMatch[1] || sidesMatch[2]) && !sides[1] && !sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[0], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (edges[1] && (sidesMatch[0] || sidesMatch[2]) && !sides[0] && !sides[2]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[2], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (edges[2] && (sidesMatch[1] || sidesMatch[3]) && !sides[1] && !sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[14], quad, cp.tintIndex), cp.tintBlockState);
            }
            if (edges[3] && (sidesMatch[0] || sidesMatch[3]) && !sides[0] && !sides[3]) {
                listQuadsOverlay.addQuad(getQuadFull(cp.tileIcons[16], quad, cp.tintIndex), cp.tintBlockState);
            }
            return null;
        }
        finally {
            if (listQuadsOverlay.size() > 0) {
                renderEnv.setOverlaysRendered(true);
            }
        }
    }
    
    private static bvp[] getConnectedTextureOverlayFixed(final ConnectedProperties cp, final bvp quad, final RenderEnv renderEnv) {
        if (!quad.isFullQuad()) {
            return null;
        }
        final ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(cp.layer);
        try {
            final cdq sprite = getConnectedTextureFixed(cp);
            if (sprite != null) {
                listQuadsOverlay.addQuad(getQuadFull(sprite, quad, cp.tintIndex), cp.tintBlockState);
            }
            return null;
        }
        finally {
            if (listQuadsOverlay.size() > 0) {
                renderEnv.setOverlaysRendered(true);
            }
        }
    }
    
    private static bvp[] getConnectedTextureOverlayRandom(final ConnectedProperties cp, final amy blockAccess, final awp blockState, final et blockPos, final int side, final bvp quad, final RenderEnv renderEnv) {
        if (!quad.isFullQuad()) {
            return null;
        }
        final ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(cp.layer);
        try {
            final cdq sprite = getConnectedTextureRandom(cp, blockAccess, blockState, blockPos, side);
            if (sprite != null) {
                listQuadsOverlay.addQuad(getQuadFull(sprite, quad, cp.tintIndex), cp.tintBlockState);
            }
            return null;
        }
        finally {
            if (listQuadsOverlay.size() > 0) {
                renderEnv.setOverlaysRendered(true);
            }
        }
    }
    
    private static bvp[] getConnectedTextureOverlayRepeat(final ConnectedProperties cp, final et blockPos, final int side, final bvp quad, final RenderEnv renderEnv) {
        if (!quad.isFullQuad()) {
            return null;
        }
        final ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(cp.layer);
        try {
            final cdq sprite = getConnectedTextureRepeat(cp, blockPos, side);
            if (sprite != null) {
                listQuadsOverlay.addQuad(getQuadFull(sprite, quad, cp.tintIndex), cp.tintBlockState);
            }
            return null;
        }
        finally {
            if (listQuadsOverlay.size() > 0) {
                renderEnv.setOverlaysRendered(true);
            }
        }
    }
    
    private static bvp[] getConnectedTextureOverlayCtm(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final bvp quad, final int metadata, final RenderEnv renderEnv) {
        if (!quad.isFullQuad()) {
            return null;
        }
        final ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(cp.layer);
        try {
            final cdq sprite = getConnectedTextureCtm(cp, blockAccess, blockState, blockPos, vertAxis, side, quad.a(), metadata, renderEnv);
            if (sprite != null) {
                listQuadsOverlay.addQuad(getQuadFull(sprite, quad, cp.tintIndex), cp.tintBlockState);
            }
            return null;
        }
        finally {
            if (listQuadsOverlay.size() > 0) {
                renderEnv.setOverlaysRendered(true);
            }
        }
    }
    
    private static BlockDir[] getSideDirections(final int side, final int vertAxis) {
        switch (side) {
            case 0: {
                return ConnectedTextures.SIDES_Y_NEG_DOWN;
            }
            case 1: {
                return ConnectedTextures.SIDES_Y_POS_UP;
            }
            case 2: {
                if (vertAxis == 1) {
                    return ConnectedTextures.SIDES_Z_NEG_NORTH_Z_AXIS;
                }
                return ConnectedTextures.SIDES_Z_NEG_NORTH;
            }
            case 3: {
                return ConnectedTextures.SIDES_Z_POS_SOUTH;
            }
            case 4: {
                return ConnectedTextures.SIDES_X_NEG_WEST;
            }
            case 5: {
                if (vertAxis == 2) {
                    return ConnectedTextures.SIDES_X_POS_EAST_X_AXIS;
                }
                return ConnectedTextures.SIDES_X_POS_EAST;
            }
            default: {
                throw new IllegalArgumentException("Unknown side: " + side);
            }
        }
    }
    
    private static BlockDir[] getEdgeDirections(final int side, final int vertAxis) {
        switch (side) {
            case 0: {
                return ConnectedTextures.EDGES_Y_NEG_DOWN;
            }
            case 1: {
                return ConnectedTextures.EDGES_Y_POS_UP;
            }
            case 2: {
                if (vertAxis == 1) {
                    return ConnectedTextures.EDGES_Z_NEG_NORTH_Z_AXIS;
                }
                return ConnectedTextures.EDGES_Z_NEG_NORTH;
            }
            case 3: {
                return ConnectedTextures.EDGES_Z_POS_SOUTH;
            }
            case 4: {
                return ConnectedTextures.EDGES_X_NEG_WEST;
            }
            case 5: {
                if (vertAxis == 2) {
                    return ConnectedTextures.EDGES_X_POS_EAST_X_AXIS;
                }
                return ConnectedTextures.EDGES_X_POS_EAST;
            }
            default: {
                throw new IllegalArgumentException("Unknown side: " + side);
            }
        }
    }
    
    protected static Map[][] getSpriteQuadCompactMaps() {
        return ConnectedTextures.spriteQuadCompactMaps;
    }
    
    private static int getConnectedTextureCtmIndex(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata, final RenderEnv renderEnv) {
        final boolean[] borders = renderEnv.getBorderFlags();
        switch (side) {
            case 0: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.b();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.e(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.f(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.c(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.d(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 1: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.a();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.e(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.f(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.d(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.c(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 2: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.c();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.f(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.e(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.b(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.a(), side, icon, metadata));
                }
                if (vertAxis == 1) {
                    switchValues(0, 1, borders);
                    switchValues(2, 3, borders);
                    break;
                }
                break;
            }
            case 3: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.d();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.e(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.f(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.b(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.a(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 4: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.e();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.c(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.d(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.b(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.a(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 5: {
                borders[0] = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                borders[1] = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                borders[2] = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                borders[3] = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront = blockPos.f();
                    borders[0] = (borders[0] && !isNeighbour(cp, blockAccess, blockState, posFront.d(), side, icon, metadata));
                    borders[1] = (borders[1] && !isNeighbour(cp, blockAccess, blockState, posFront.c(), side, icon, metadata));
                    borders[2] = (borders[2] && !isNeighbour(cp, blockAccess, blockState, posFront.b(), side, icon, metadata));
                    borders[3] = (borders[3] && !isNeighbour(cp, blockAccess, blockState, posFront.a(), side, icon, metadata));
                }
                if (vertAxis == 2) {
                    switchValues(0, 1, borders);
                    switchValues(2, 3, borders);
                    break;
                }
                break;
            }
        }
        int index = 0;
        if (borders[0] & !borders[1] & !borders[2] & !borders[3]) {
            index = 3;
        }
        else if (!borders[0] & borders[1] & !borders[2] & !borders[3]) {
            index = 1;
        }
        else if (!borders[0] & !borders[1] & borders[2] & !borders[3]) {
            index = 12;
        }
        else if (!borders[0] & !borders[1] & !borders[2] & borders[3]) {
            index = 36;
        }
        else if (borders[0] & borders[1] & !borders[2] & !borders[3]) {
            index = 2;
        }
        else if (!borders[0] & !borders[1] & borders[2] & borders[3]) {
            index = 24;
        }
        else if (borders[0] & !borders[1] & borders[2] & !borders[3]) {
            index = 15;
        }
        else if (borders[0] & !borders[1] & !borders[2] & borders[3]) {
            index = 39;
        }
        else if (!borders[0] & borders[1] & borders[2] & !borders[3]) {
            index = 13;
        }
        else if (!borders[0] & borders[1] & !borders[2] & borders[3]) {
            index = 37;
        }
        else if (!borders[0] & borders[1] & borders[2] & borders[3]) {
            index = 25;
        }
        else if (borders[0] & !borders[1] & borders[2] & borders[3]) {
            index = 27;
        }
        else if (borders[0] & borders[1] & !borders[2] & borders[3]) {
            index = 38;
        }
        else if (borders[0] & borders[1] & borders[2] & !borders[3]) {
            index = 14;
        }
        else if (borders[0] & borders[1] & borders[2] & borders[3]) {
            index = 26;
        }
        if (index == 0) {
            return index;
        }
        if (!Config.isConnectedTexturesFancy()) {
            return index;
        }
        final boolean[] edges = borders;
        switch (side) {
            case 0: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().c(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().c(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().d(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().d(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.b();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.f().c(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.e().c(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.f().d(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.e().d(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 1: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().d(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().d(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().c(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().c(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.a();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.f().d(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.e().d(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.f().c(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.e().c(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 2: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().b(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().b(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().a(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.c();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.e().b(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.f().b(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.e().a(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.f().a(), side, icon, metadata));
                }
                if (vertAxis == 1) {
                    switchValues(0, 3, borders);
                    switchValues(1, 2, borders);
                    break;
                }
                break;
            }
            case 3: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().b(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().b(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.f().a(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.e().a(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.d();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.f().b(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.e().b(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.f().a(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.e().a(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 4: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.b().d(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.b().c(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.a().d(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.a().c(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.e();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.b().d(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.b().c(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.a().d(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.a().c(), side, icon, metadata));
                    break;
                }
                break;
            }
            case 5: {
                edges[0] = !isNeighbour(cp, blockAccess, blockState, blockPos.b().c(), side, icon, metadata);
                edges[1] = !isNeighbour(cp, blockAccess, blockState, blockPos.b().d(), side, icon, metadata);
                edges[2] = !isNeighbour(cp, blockAccess, blockState, blockPos.a().c(), side, icon, metadata);
                edges[3] = !isNeighbour(cp, blockAccess, blockState, blockPos.a().d(), side, icon, metadata);
                if (cp.innerSeams) {
                    final et posFront2 = blockPos.f();
                    edges[0] = (edges[0] || isNeighbour(cp, blockAccess, blockState, posFront2.b().c(), side, icon, metadata));
                    edges[1] = (edges[1] || isNeighbour(cp, blockAccess, blockState, posFront2.b().d(), side, icon, metadata));
                    edges[2] = (edges[2] || isNeighbour(cp, blockAccess, blockState, posFront2.a().c(), side, icon, metadata));
                    edges[3] = (edges[3] || isNeighbour(cp, blockAccess, blockState, posFront2.a().d(), side, icon, metadata));
                }
                if (vertAxis == 2) {
                    switchValues(0, 3, borders);
                    switchValues(1, 2, borders);
                    break;
                }
                break;
            }
        }
        if (index == 13 && edges[0]) {
            index = 4;
        }
        else if (index == 15 && edges[1]) {
            index = 5;
        }
        else if (index == 37 && edges[2]) {
            index = 16;
        }
        else if (index == 39 && edges[3]) {
            index = 17;
        }
        else if (index == 14 && edges[0] && edges[1]) {
            index = 7;
        }
        else if (index == 25 && edges[0] && edges[2]) {
            index = 6;
        }
        else if (index == 27 && edges[3] && edges[1]) {
            index = 19;
        }
        else if (index == 38 && edges[3] && edges[2]) {
            index = 18;
        }
        else if (index == 14 && !edges[0] && edges[1]) {
            index = 31;
        }
        else if (index == 25 && edges[0] && !edges[2]) {
            index = 30;
        }
        else if (index == 27 && !edges[3] && edges[1]) {
            index = 41;
        }
        else if (index == 38 && edges[3] && !edges[2]) {
            index = 40;
        }
        else if (index == 14 && edges[0] && !edges[1]) {
            index = 29;
        }
        else if (index == 25 && !edges[0] && edges[2]) {
            index = 28;
        }
        else if (index == 27 && edges[3] && !edges[1]) {
            index = 43;
        }
        else if (index == 38 && !edges[3] && edges[2]) {
            index = 42;
        }
        else if (index == 26 && edges[0] && edges[1] && edges[2] && edges[3]) {
            index = 46;
        }
        else if (index == 26 && !edges[0] && edges[1] && edges[2] && edges[3]) {
            index = 9;
        }
        else if (index == 26 && edges[0] && !edges[1] && edges[2] && edges[3]) {
            index = 21;
        }
        else if (index == 26 && edges[0] && edges[1] && !edges[2] && edges[3]) {
            index = 8;
        }
        else if (index == 26 && edges[0] && edges[1] && edges[2] && !edges[3]) {
            index = 20;
        }
        else if (index == 26 && edges[0] && edges[1] && !edges[2] && !edges[3]) {
            index = 11;
        }
        else if (index == 26 && !edges[0] && !edges[1] && edges[2] && edges[3]) {
            index = 22;
        }
        else if (index == 26 && !edges[0] && edges[1] && !edges[2] && edges[3]) {
            index = 23;
        }
        else if (index == 26 && edges[0] && !edges[1] && edges[2] && !edges[3]) {
            index = 10;
        }
        else if (index == 26 && edges[0] && !edges[1] && !edges[2] && edges[3]) {
            index = 34;
        }
        else if (index == 26 && !edges[0] && edges[1] && edges[2] && !edges[3]) {
            index = 35;
        }
        else if (index == 26 && edges[0] && !edges[1] && !edges[2] && !edges[3]) {
            index = 32;
        }
        else if (index == 26 && !edges[0] && edges[1] && !edges[2] && !edges[3]) {
            index = 33;
        }
        else if (index == 26 && !edges[0] && !edges[1] && edges[2] && !edges[3]) {
            index = 44;
        }
        else if (index == 26 && !edges[0] && !edges[1] && !edges[2] && edges[3]) {
            index = 45;
        }
        return index;
    }
    
    private static void switchValues(final int ix1, final int ix2, final boolean[] arr) {
        final boolean prev1 = arr[ix1];
        arr[ix1] = arr[ix2];
        arr[ix2] = prev1;
    }
    
    private static boolean isNeighbourOverlay(final ConnectedProperties cp, final amy iblockaccess, final awt blockState, final et blockPos, final int side, final cdq icon, final int metadata) {
        final awt neighbourState = iblockaccess.o(blockPos);
        if (!isFullCubeModel(neighbourState)) {
            return false;
        }
        if (cp.connectBlocks != null) {
            final awp neighbourStateBase = (awp)neighbourState;
            if (!Matches.block(neighbourStateBase.getBlockId(), neighbourStateBase.getMetadata(), cp.connectBlocks)) {
                return false;
            }
        }
        if (cp.connectTileIcons != null) {
            final cdq neighbourIcon = getNeighbourIcon(iblockaccess, blockState, blockPos, neighbourState, side);
            if (!Config.isSameOne(neighbourIcon, cp.connectTileIcons)) {
                return false;
            }
        }
        final awt neighbourStateAbove = iblockaccess.o(blockPos.a(getFacing(side)));
        return !neighbourStateAbove.p() && (side != 1 || neighbourStateAbove.u() != aox.aH) && !isNeighbour(cp, iblockaccess, blockState, blockPos, neighbourState, side, icon, metadata);
    }
    
    private static boolean isFullCubeModel(final awt state) {
        if (state.g()) {
            return true;
        }
        final aow block = state.u();
        return block instanceof aqy || block instanceof aua;
    }
    
    private static boolean isNeighbourMatching(final ConnectedProperties cp, final amy iblockaccess, final awt blockState, final et blockPos, final int side, final cdq icon, final int metadata) {
        final awt neighbourState = iblockaccess.o(blockPos);
        if (neighbourState == ConnectedTextures.AIR_DEFAULT_STATE) {
            return false;
        }
        if (cp.matchBlocks != null && neighbourState instanceof awp) {
            final awp neighbourStateBase = (awp)neighbourState;
            if (!cp.matchesBlock(neighbourStateBase.getBlockId(), neighbourStateBase.getMetadata())) {
                return false;
            }
        }
        if (cp.matchTileIcons != null) {
            final cdq neighbourIcon = getNeighbourIcon(iblockaccess, blockState, blockPos, neighbourState, side);
            if (neighbourIcon != icon) {
                return false;
            }
        }
        final awt neighbourStateAbove = iblockaccess.o(blockPos.a(getFacing(side)));
        return !neighbourStateAbove.p() && (side != 1 || neighbourStateAbove.u() != aox.aH);
    }
    
    private static boolean isNeighbour(final ConnectedProperties cp, final amy iblockaccess, final awt blockState, final et blockPos, final int side, final cdq icon, final int metadata) {
        final awt neighbourState = iblockaccess.o(blockPos);
        return isNeighbour(cp, iblockaccess, blockState, blockPos, neighbourState, side, icon, metadata);
    }
    
    private static boolean isNeighbour(final ConnectedProperties cp, final amy iblockaccess, final awt blockState, final et blockPos, final awt neighbourState, final int side, final cdq icon, final int metadata) {
        if (blockState == neighbourState) {
            return true;
        }
        if (cp.connect == 2) {
            if (neighbourState == null) {
                return false;
            }
            if (neighbourState == ConnectedTextures.AIR_DEFAULT_STATE) {
                return false;
            }
            final cdq neighbourIcon = getNeighbourIcon(iblockaccess, blockState, blockPos, neighbourState, side);
            return neighbourIcon == icon;
        }
        else {
            if (cp.connect == 3) {
                return neighbourState != null && neighbourState != ConnectedTextures.AIR_DEFAULT_STATE && neighbourState.a() == blockState.a();
            }
            if (neighbourState instanceof awp) {
                final awp neighbourStateBase = (awp)neighbourState;
                final aow neighbourBlock = neighbourStateBase.u();
                final int neighbourMetadata = neighbourStateBase.getMetadata();
                return neighbourBlock == blockState.u() && neighbourMetadata == metadata;
            }
            return false;
        }
    }
    
    private static cdq getNeighbourIcon(final amy iblockaccess, final awt blockState, final et blockPos, awt neighbourState, final int side) {
        neighbourState = neighbourState.u().d(neighbourState, iblockaccess, blockPos);
        final cfy model = bib.z().ab().a().b(neighbourState);
        if (model == null) {
            return null;
        }
        if (Reflector.ForgeBlock_getExtendedState.exists()) {
            neighbourState = (awt)Reflector.call(neighbourState.u(), Reflector.ForgeBlock_getExtendedState, neighbourState, iblockaccess, blockPos);
        }
        final fa facing = getFacing(side);
        List quads = model.a(neighbourState, facing, 0L);
        if (quads == null) {
            return null;
        }
        if (Config.isBetterGrass()) {
            quads = BetterGrass.getFaceQuads(iblockaccess, neighbourState, blockPos, facing, quads);
        }
        if (quads.size() > 0) {
            final bvp quad = quads.get(0);
            return quad.a();
        }
        final List quadsGeneral = model.a(neighbourState, (fa)null, 0L);
        if (quadsGeneral == null) {
            return null;
        }
        for (int i = 0; i < quadsGeneral.size(); ++i) {
            final bvp quad2 = quadsGeneral.get(i);
            if (quad2.e() == facing) {
                return quad2.a();
            }
        }
        return null;
    }
    
    private static cdq getConnectedTextureHorizontal(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata) {
        boolean left = false;
        boolean right = false;
        Label_0859: {
            switch (vertAxis) {
                case 0: {
                    switch (side) {
                        case 0: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 1: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 2: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            break;
                        }
                        case 3: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 4: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            break;
                        }
                        case 5: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            break;
                        }
                    }
                    break;
                }
                case 1: {
                    switch (side) {
                        case 2: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 3: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 0: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            break;
                        }
                        case 1: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                            break;
                        }
                        case 4: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                            break;
                        }
                        case 5: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                            break;
                        }
                    }
                    break;
                }
                case 2: {
                    switch (side) {
                        case 4: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            break Label_0859;
                        }
                        case 5: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            break Label_0859;
                        }
                        case 2: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                            break Label_0859;
                        }
                        case 3: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                            break Label_0859;
                        }
                        case 0: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            break Label_0859;
                        }
                        case 1: {
                            left = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                            right = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                            break Label_0859;
                        }
                    }
                    break;
                }
            }
        }
        int index = 3;
        if (left) {
            if (right) {
                index = 1;
            }
            else {
                index = 2;
            }
        }
        else if (right) {
            index = 0;
        }
        else {
            index = 3;
        }
        return cp.tileIcons[index];
    }
    
    private static cdq getConnectedTextureVertical(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata) {
        boolean bottom = false;
        boolean top = false;
        switch (vertAxis) {
            case 0: {
                if (side == 1) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                    break;
                }
                if (side == 0) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                    break;
                }
                bottom = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                top = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                break;
            }
            case 1: {
                if (side == 3) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                    break;
                }
                if (side == 2) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                    break;
                }
                bottom = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                top = isNeighbour(cp, blockAccess, blockState, blockPos.c(), side, icon, metadata);
                break;
            }
            case 2: {
                if (side == 5) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                    break;
                }
                if (side == 4) {
                    bottom = isNeighbour(cp, blockAccess, blockState, blockPos.b(), side, icon, metadata);
                    top = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                    break;
                }
                bottom = isNeighbour(cp, blockAccess, blockState, blockPos.e(), side, icon, metadata);
                top = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                break;
            }
        }
        int index = 3;
        if (bottom) {
            if (top) {
                index = 1;
            }
            else {
                index = 2;
            }
        }
        else if (top) {
            index = 0;
        }
        else {
            index = 3;
        }
        return cp.tileIcons[index];
    }
    
    private static cdq getConnectedTextureHorizontalVertical(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata) {
        final cdq[] tileIcons = cp.tileIcons;
        final cdq iconH = getConnectedTextureHorizontal(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata);
        if (iconH != null && iconH != icon && iconH != tileIcons[3]) {
            return iconH;
        }
        final cdq iconV = getConnectedTextureVertical(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata);
        if (iconV == tileIcons[0]) {
            return tileIcons[4];
        }
        if (iconV == tileIcons[1]) {
            return tileIcons[5];
        }
        if (iconV == tileIcons[2]) {
            return tileIcons[6];
        }
        return iconV;
    }
    
    private static cdq getConnectedTextureVerticalHorizontal(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata) {
        final cdq[] tileIcons = cp.tileIcons;
        final cdq iconV = getConnectedTextureVertical(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata);
        if (iconV != null && iconV != icon && iconV != tileIcons[3]) {
            return iconV;
        }
        final cdq iconH = getConnectedTextureHorizontal(cp, blockAccess, blockState, blockPos, vertAxis, side, icon, metadata);
        if (iconH == tileIcons[0]) {
            return tileIcons[4];
        }
        if (iconH == tileIcons[1]) {
            return tileIcons[5];
        }
        if (iconH == tileIcons[2]) {
            return tileIcons[6];
        }
        return iconH;
    }
    
    private static cdq getConnectedTextureTop(final ConnectedProperties cp, final amy blockAccess, final awt blockState, final et blockPos, final int vertAxis, final int side, final cdq icon, final int metadata) {
        boolean top = false;
        switch (vertAxis) {
            case 0: {
                if (side == 1 || side == 0) {
                    return null;
                }
                top = isNeighbour(cp, blockAccess, blockState, blockPos.a(), side, icon, metadata);
                break;
            }
            case 1: {
                if (side == 3 || side == 2) {
                    return null;
                }
                top = isNeighbour(cp, blockAccess, blockState, blockPos.d(), side, icon, metadata);
                break;
            }
            case 2: {
                if (side == 5 || side == 4) {
                    return null;
                }
                top = isNeighbour(cp, blockAccess, blockState, blockPos.f(), side, icon, metadata);
                break;
            }
        }
        if (top) {
            return cp.tileIcons[0];
        }
        return null;
    }
    
    public static void updateIcons(final cdp textureMap) {
        ConnectedTextures.blockProperties = null;
        ConnectedTextures.tileProperties = null;
        ConnectedTextures.spriteQuadMaps = null;
        ConnectedTextures.spriteQuadCompactMaps = null;
        if (!Config.isConnectedTextures()) {
            return;
        }
        final cer[] rps = Config.getResourcePacks();
        for (int i = rps.length - 1; i >= 0; --i) {
            final cer rp = rps[i];
            updateIcons(textureMap, rp);
        }
        updateIcons(textureMap, (cer)Config.getDefaultResourcePack());
        final nf locEmpty = new nf("mcpatcher/ctm/default/empty");
        ConnectedTextures.emptySprite = textureMap.a(locEmpty);
        ConnectedTextures.spriteQuadMaps = new Map[textureMap.getCountRegisteredSprites() + 1];
        ConnectedTextures.spriteQuadFullMaps = new Map[textureMap.getCountRegisteredSprites() + 1];
        ConnectedTextures.spriteQuadCompactMaps = new Map[textureMap.getCountRegisteredSprites() + 1][];
        if (ConnectedTextures.blockProperties.length <= 0) {
            ConnectedTextures.blockProperties = null;
        }
        if (ConnectedTextures.tileProperties.length <= 0) {
            ConnectedTextures.tileProperties = null;
        }
    }
    
    private static void updateIconEmpty(final cdp textureMap) {
    }
    
    public static void updateIcons(final cdp textureMap, final cer rp) {
        final String[] names = ResUtils.collectFiles(rp, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
        Arrays.sort(names);
        final List tileList = makePropertyList(ConnectedTextures.tileProperties);
        final List blockList = makePropertyList(ConnectedTextures.blockProperties);
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            Config.dbg("ConnectedTextures: " + name);
            try {
                final nf locFile = new nf(name);
                final InputStream in = rp.a(locFile);
                if (in == null) {
                    Config.warn("ConnectedTextures file not found: " + name);
                }
                else {
                    final Properties props = new PropertiesOrdered();
                    props.load(in);
                    final ConnectedProperties cp = new ConnectedProperties(props, name);
                    if (cp.isValid(name)) {
                        cp.updateIcons(textureMap);
                        addToTileList(cp, tileList);
                        addToBlockList(cp, blockList);
                    }
                }
            }
            catch (final FileNotFoundException e) {
                Config.warn("ConnectedTextures file not found: " + name);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        ConnectedTextures.blockProperties = propertyListToArray(blockList);
        ConnectedTextures.tileProperties = propertyListToArray(tileList);
        ConnectedTextures.multipass = detectMultipass();
        Config.dbg("Multipass connected textures: " + ConnectedTextures.multipass);
    }
    
    private static List makePropertyList(final ConnectedProperties[][] propsArr) {
        final List list = new ArrayList();
        if (propsArr != null) {
            for (int i = 0; i < propsArr.length; ++i) {
                final ConnectedProperties[] props = propsArr[i];
                List propList = null;
                if (props != null) {
                    propList = new ArrayList(Arrays.asList(props));
                }
                list.add(propList);
            }
        }
        return list;
    }
    
    private static boolean detectMultipass() {
        final List propList = new ArrayList();
        for (int i = 0; i < ConnectedTextures.tileProperties.length; ++i) {
            final ConnectedProperties[] cps = ConnectedTextures.tileProperties[i];
            if (cps != null) {
                propList.addAll(Arrays.asList(cps));
            }
        }
        for (int i = 0; i < ConnectedTextures.blockProperties.length; ++i) {
            final ConnectedProperties[] cps = ConnectedTextures.blockProperties[i];
            if (cps != null) {
                propList.addAll(Arrays.asList(cps));
            }
        }
        final ConnectedProperties[] props = propList.toArray(new ConnectedProperties[propList.size()]);
        final Set matchIconSet = new HashSet();
        final Set tileIconSet = new HashSet();
        for (int j = 0; j < props.length; ++j) {
            final ConnectedProperties cp = props[j];
            if (cp.matchTileIcons != null) {
                matchIconSet.addAll(Arrays.asList(cp.matchTileIcons));
            }
            if (cp.tileIcons != null) {
                tileIconSet.addAll(Arrays.asList(cp.tileIcons));
            }
        }
        matchIconSet.retainAll(tileIconSet);
        return !matchIconSet.isEmpty();
    }
    
    private static ConnectedProperties[][] propertyListToArray(final List list) {
        final ConnectedProperties[][] propArr = new ConnectedProperties[list.size()][];
        for (int i = 0; i < list.size(); ++i) {
            final List subList = list.get(i);
            if (subList != null) {
                final ConnectedProperties[] subArr = subList.toArray(new ConnectedProperties[subList.size()]);
                propArr[i] = subArr;
            }
        }
        return propArr;
    }
    
    private static void addToTileList(final ConnectedProperties cp, final List tileList) {
        if (cp.matchTileIcons == null) {
            return;
        }
        for (int i = 0; i < cp.matchTileIcons.length; ++i) {
            final cdq icon = cp.matchTileIcons[i];
            if (!(icon instanceof cdq)) {
                Config.warn("TextureAtlasSprite is not TextureAtlasSprite: " + icon + ", name: " + icon.i());
            }
            else {
                final cdq ts = icon;
                final int tileId = ts.getIndexInMap();
                if (tileId < 0) {
                    Config.warn("Invalid tile ID: " + tileId + ", icon: " + ts.i());
                }
                else {
                    addToList(cp, tileList, tileId);
                }
            }
        }
    }
    
    private static void addToBlockList(final ConnectedProperties cp, final List blockList) {
        if (cp.matchBlocks == null) {
            return;
        }
        for (int i = 0; i < cp.matchBlocks.length; ++i) {
            final int blockId = cp.matchBlocks[i].getBlockId();
            if (blockId < 0) {
                Config.warn("Invalid block ID: " + blockId);
            }
            else {
                addToList(cp, blockList, blockId);
            }
        }
    }
    
    private static void addToList(final ConnectedProperties cp, final List list, final int id) {
        while (id >= list.size()) {
            list.add(null);
        }
        List subList = list.get(id);
        if (subList == null) {
            subList = new ArrayList();
            list.set(id, subList);
        }
        subList.add(cp);
    }
    
    private static String[] getDefaultCtmPaths() {
        final List list = new ArrayList();
        final String defPath = "mcpatcher/ctm/default/";
        if (Config.isFromDefaultResourcePack(new nf("textures/blocks/glass.png"))) {
            list.add(defPath + "glass.properties");
            list.add(defPath + "glasspane.properties");
        }
        if (Config.isFromDefaultResourcePack(new nf("textures/blocks/bookshelf.png"))) {
            list.add(defPath + "bookshelf.properties");
        }
        if (Config.isFromDefaultResourcePack(new nf("textures/blocks/sandstone_normal.png"))) {
            list.add(defPath + "sandstone.properties");
        }
        final String[] colors = { "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black" };
        for (int i = 0; i < colors.length; ++i) {
            final String color = colors[i];
            if (Config.isFromDefaultResourcePack(new nf("textures/blocks/glass_" + color + ".png"))) {
                list.add(defPath + i + "_glass_" + color + "/glass_" + color + ".properties");
                list.add(defPath + i + "_glass_" + color + "/glass_pane_" + color + ".properties");
            }
        }
        final String[] paths = list.toArray(new String[list.size()]);
        return paths;
    }
    
    static {
        ConnectedTextures.spriteQuadMaps = null;
        ConnectedTextures.spriteQuadFullMaps = null;
        ConnectedTextures.spriteQuadCompactMaps = null;
        ConnectedTextures.blockProperties = null;
        ConnectedTextures.tileProperties = null;
        ConnectedTextures.multipass = false;
        AIR_DEFAULT_STATE = aox.a.t();
        ConnectedTextures.emptySprite = null;
        SIDES_Y_NEG_DOWN = new BlockDir[] { BlockDir.WEST, BlockDir.EAST, BlockDir.NORTH, BlockDir.SOUTH };
        SIDES_Y_POS_UP = new BlockDir[] { BlockDir.WEST, BlockDir.EAST, BlockDir.SOUTH, BlockDir.NORTH };
        SIDES_Z_NEG_NORTH = new BlockDir[] { BlockDir.EAST, BlockDir.WEST, BlockDir.DOWN, BlockDir.UP };
        SIDES_Z_POS_SOUTH = new BlockDir[] { BlockDir.WEST, BlockDir.EAST, BlockDir.DOWN, BlockDir.UP };
        SIDES_X_NEG_WEST = new BlockDir[] { BlockDir.NORTH, BlockDir.SOUTH, BlockDir.DOWN, BlockDir.UP };
        SIDES_X_POS_EAST = new BlockDir[] { BlockDir.SOUTH, BlockDir.NORTH, BlockDir.DOWN, BlockDir.UP };
        SIDES_Z_NEG_NORTH_Z_AXIS = new BlockDir[] { BlockDir.WEST, BlockDir.EAST, BlockDir.UP, BlockDir.DOWN };
        SIDES_X_POS_EAST_X_AXIS = new BlockDir[] { BlockDir.NORTH, BlockDir.SOUTH, BlockDir.UP, BlockDir.DOWN };
        EDGES_Y_NEG_DOWN = new BlockDir[] { BlockDir.NORTH_EAST, BlockDir.NORTH_WEST, BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST };
        EDGES_Y_POS_UP = new BlockDir[] { BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST, BlockDir.NORTH_EAST, BlockDir.NORTH_WEST };
        EDGES_Z_NEG_NORTH = new BlockDir[] { BlockDir.DOWN_WEST, BlockDir.DOWN_EAST, BlockDir.UP_WEST, BlockDir.UP_EAST };
        EDGES_Z_POS_SOUTH = new BlockDir[] { BlockDir.DOWN_EAST, BlockDir.DOWN_WEST, BlockDir.UP_EAST, BlockDir.UP_WEST };
        EDGES_X_NEG_WEST = new BlockDir[] { BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH, BlockDir.UP_SOUTH, BlockDir.UP_NORTH };
        EDGES_X_POS_EAST = new BlockDir[] { BlockDir.DOWN_NORTH, BlockDir.DOWN_SOUTH, BlockDir.UP_NORTH, BlockDir.UP_SOUTH };
        EDGES_Z_NEG_NORTH_Z_AXIS = new BlockDir[] { BlockDir.UP_EAST, BlockDir.UP_WEST, BlockDir.DOWN_EAST, BlockDir.DOWN_WEST };
        EDGES_X_POS_EAST_X_AXIS = new BlockDir[] { BlockDir.UP_SOUTH, BlockDir.UP_NORTH, BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH };
        SPRITE_DEFAULT = new cdq("<default>");
    }
}
