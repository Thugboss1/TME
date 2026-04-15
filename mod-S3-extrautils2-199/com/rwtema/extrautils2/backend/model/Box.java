// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import java.util.Collection;
import java.util.ArrayList;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;

public class Box implements IClientClearCache
{
    public static final String MISSING_TEXTURE = "[Missing]";
    public static final Box fullBox;
    public static final int[][][] uv;
    private static final int BOTTOM = 0;
    private static final int TOP = 1;
    private static final int NORTH = 2;
    private static final int SOUTH = 3;
    private static final int WEST = 4;
    private static final int EAST = 5;
    private static final int[][][] sidesVertex;
    private static final int[] colShade;
    private static final float[] colShadeMult;
    public static int[] rotAdd;
    public final int[] rotate;
    public final String[] textureSide;
    public final boolean[] invisible;
    public float[][] textureBounds;
    public float minX;
    public float minY;
    public float minZ;
    public float maxX;
    public float maxY;
    public float maxZ;
    public String texture;
    public int color;
    public boolean noCollide;
    @SideOnly(Side.CLIENT)
    public List<BakedQuad>[] cachedQuads;
    public BlockRenderLayer layer;
    public boolean[] flipU;
    public boolean[] flipV;
    public int tint;
    public float[] renderOffset;
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite sprite;
    
    public Box(final float x0, final float y0, final float z0, final float x1, final float y1, final float z1) {
        this.rotate = new int[6];
        this.textureSide = new String[6];
        this.invisible = new boolean[6];
        this.textureBounds = null;
        this.color = -1;
        this.layer = BlockRenderLayer.SOLID;
        this.flipU = null;
        this.flipV = null;
        this.tint = -1;
        this.renderOffset = null;
        this.setBounds(x0, y0, z0, x1, y1, z1);
    }
    
    public Box(final int x0, final int y0, final int z0, final int x1, final int y1, final int z1, final boolean dummy) {
        this.rotate = new int[6];
        this.textureSide = new String[6];
        this.invisible = new boolean[6];
        this.textureBounds = null;
        this.color = -1;
        this.layer = BlockRenderLayer.SOLID;
        this.flipU = null;
        this.flipV = null;
        this.tint = -1;
        this.renderOffset = null;
        this.setBounds(x0 / 16.0f, y0 / 16.0f, z0 / 16.0f, x1 / 16.0f, y1 / 16.0f, z1 / 16.0f);
    }
    
    public Box(final Box box) {
        this(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ);
    }
    
    public Box(final AxisAlignedBB bounds) {
        this((float)bounds.field_72340_a, (float)bounds.field_72338_b, (float)bounds.field_72339_c, (float)bounds.field_72336_d, (float)bounds.field_72337_e, (float)bounds.field_72334_f);
    }
    
    @SideOnly(Side.CLIENT)
    private static List<BakedQuad> makeFlatSideBakedQuad(final Box box, @Nonnull final EnumFacing side, final TextureAtlasSprite textureAtlasSprite, final int tint, final int color) {
        final int index = side.func_176745_a();
        final int[] vertex = new int[28];
        final int rot = box.rotate[side.ordinal()] & 0x3;
        for (int i = 0; i < 4; ++i) {
            vertex[i * 7 + 0] = Float.floatToRawIntBits(box.getPos(Box.sidesVertex[index][i][0]));
            vertex[i * 7 + 1] = Float.floatToRawIntBits(box.getPos(Box.sidesVertex[index][i][1]));
            vertex[i * 7 + 2] = Float.floatToRawIntBits(box.getPos(Box.sidesVertex[index][i][2]));
        }
        if (color == -1) {
            for (int i = 0; i < 4; ++i) {
                vertex[i * 7 + 3] = Box.colShade[index];
            }
        }
        else {
            for (int i = 0; i < 4; ++i) {
                vertex[i * 7 + 3] = ColorHelper.multShade(color, Box.colShadeMult[index]);
            }
        }
        loadTextureUV(box, textureAtlasSprite, index, vertex, rot, box.textureBounds, box.flipU, box.flipV);
        final int x = (byte)(side.func_82601_c() * 127) & 0xFF;
        final int y = (byte)(side.func_96559_d() * 127) & 0xFF;
        final int z = (byte)(side.func_82599_e() * 127) & 0xFF;
        for (int j = 0; j < 4; ++j) {
            vertex[j * 7 + 6] = (x | y << 8 | z << 16);
        }
        final BakedQuad quad = new BakedQuad(vertex, tint, side, textureAtlasSprite, false, DefaultVertexFormats.field_176599_b);
        return Lists.newArrayList((Object[])new BakedQuad[] { quad });
    }
    
    @SideOnly(Side.CLIENT)
    public static float[][] getUVArray(final Box box, final int index, final int rot, @Nullable final float[][] textureBounds, @Nullable final boolean[] flipU, @Nullable final boolean[] flipV) {
        final float[][] uv_result = new float[2][4];
        for (int i = 0; i < 4; ++i) {
            float[] textureBound = null;
            float du;
            float dv;
            if (textureBounds != null && (textureBound = textureBounds[index]) != null) {
                du = 16.0f * Box.fullBox.getPos(Box.uv[index][i][0]);
                dv = 16.0f * Box.fullBox.getPos(Box.uv[index][i][1]);
            }
            else {
                du = 16.0f * box.getPos(Box.uv[index][i][0]);
                dv = 16.0f - 16.0f * box.getPos(Box.uv[index][i][1]);
            }
            if (flipU != null && flipU[index]) {
                du = 16.0f - du;
            }
            if (flipV != null && flipV[index]) {
                dv = 16.0f - dv;
            }
            if (textureBound != null) {
                du = textureBound[0] + (textureBound[2] - textureBound[0]) * du / 16.0f;
                dv = textureBound[1] + (textureBound[3] - textureBound[1]) * dv / 16.0f;
            }
            float u;
            float v;
            if (rot == 0) {
                u = du;
                v = dv;
            }
            else if (rot == 1) {
                u = 16.0f - dv;
                v = du;
            }
            else if (rot == 2) {
                u = 16.0f - du;
                v = 16.0f - dv;
            }
            else {
                if (rot != 3) {
                    throw new RuntimeException("invalid rotation - " + rot);
                }
                u = dv;
                v = 16.0f - du;
            }
            u = clamp(u);
            v = clamp(v);
            uv_result[0][i] = u;
            uv_result[1][i] = v;
        }
        return uv_result;
    }
    
    @SideOnly(Side.CLIENT)
    public static void loadTextureUV(final Box box, final TextureAtlasSprite sprite, final int index, final int[] vertex, final int rot, @Nullable final float[][] textureBounds, @Nullable final boolean[] flipU, @Nullable final boolean[] flipV) {
        final float[][] verts = getUVArray(box, index, rot, textureBounds, flipU, flipV);
        for (int i = 0; i < 4; ++i) {
            final float u = verts[0][i];
            final float v = verts[1][i];
            vertex[i * 7 + 4] = Float.floatToRawIntBits(MathHelper.func_76131_a(sprite.func_94214_a((double)u), sprite.func_94209_e(), sprite.func_94212_f()));
            vertex[i * 7 + 5] = Float.floatToRawIntBits(MathHelper.func_76131_a(sprite.func_94207_b((double)v), sprite.func_94206_g(), sprite.func_94210_h()));
        }
    }
    
    public static float clamp(final float f) {
        return f;
    }
    
    public static List<BakedQuad> offsetQuadList(final List<BakedQuad> quads, final float[] offsets) {
        if (offsets == null || quads == null) {
            return quads;
        }
        for (final BakedQuad quad : quads) {
            offsetQuad(quad, offsets);
        }
        return quads;
    }
    
    public static void offsetQuad(final BakedQuad quad, final float[] offsets) {
        final int[] vertex = quad.func_178209_a();
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 3; ++j) {
                vertex[i * 7 + j] = Float.floatToRawIntBits(Float.intBitsToFloat(vertex[i * 7 + j]) + offsets[j]);
            }
        }
    }
    
    public Box setTint(final int tint) {
        this.tint = tint;
        return this;
    }
    
    public Box setLayer(final BlockRenderLayer layer) {
        this.layer = layer;
        return this;
    }
    
    public Box setBounds(final float x0, final float y0, final float z0, final float x1, final float y1, final float z1) {
        this.minX = Math.min(x0, x1);
        this.minY = Math.min(y0, y1);
        this.minZ = Math.min(z0, z1);
        this.maxX = Math.max(x0, x1);
        this.maxY = Math.max(y0, y1);
        this.maxZ = Math.max(z0, z1);
        return this;
    }
    
    public Box increaseBounds(final Box other) {
        if (other.minX < this.minX) {
            this.minX = other.minX;
        }
        if (other.minY < this.minY) {
            this.minY = other.minY;
        }
        if (other.minZ < this.minZ) {
            this.minZ = other.minZ;
        }
        if (other.maxX > this.maxX) {
            this.maxX = other.maxX;
        }
        if (other.maxY > this.maxY) {
            this.maxY = other.maxY;
        }
        if (other.maxZ > this.maxZ) {
            this.maxZ = other.maxZ;
        }
        return this;
    }
    
    public Box copy() {
        final Box box = new Box(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
        this.copyBaseProperties(box);
        return box;
    }
    
    protected void copyBaseProperties(final Box box) {
        box.color = this.color;
        System.arraycopy(this.rotate, 0, box.rotate, 0, 6);
        System.arraycopy(this.invisible, 0, box.invisible, 0, 6);
        System.arraycopy(this.textureSide, 0, box.textureSide, 0, 6);
        box.texture = this.texture;
        box.noCollide = this.noCollide;
        box.layer = this.layer;
        if (this.flipU != null) {
            box.flipU = this.flipU.clone();
        }
        if (this.flipV != null) {
            box.flipV = this.flipV.clone();
        }
        box.tint = this.tint;
        if (this.renderOffset != null) {
            box.renderOffset = this.renderOffset.clone();
        }
    }
    
    public Box rotateY(int numRotations) {
        if (numRotations == 0) {
            return this;
        }
        if (numRotations < 0) {
            numRotations += 4;
        }
        numRotations &= 0x3;
        for (int i = 0; i < numRotations; ++i) {
            final Box prev = this.copy();
            this.minZ = prev.minX;
            this.maxZ = prev.maxX;
            this.minX = 1.0f - prev.maxZ;
            this.maxX = 1.0f - prev.minZ;
            final String temp = this.textureSide[2];
            this.textureSide[2] = this.textureSide[4];
            this.textureSide[4] = this.textureSide[3];
            this.textureSide[3] = this.textureSide[5];
            this.textureSide[5] = temp;
            boolean t = this.invisible[2];
            this.invisible[2] = this.invisible[4];
            this.invisible[4] = this.invisible[3];
            this.invisible[3] = this.invisible[5];
            this.invisible[5] = t;
            if (this.flipU != null) {
                t = this.flipU[2];
                this.flipU[2] = this.flipU[4];
                this.flipU[4] = this.flipU[3];
                this.flipU[3] = this.flipU[5];
                this.flipU[5] = t;
            }
            if (this.flipV != null) {
                t = this.flipV[2];
                this.flipV[2] = this.flipV[4];
                this.flipV[4] = this.flipV[3];
                this.flipV[3] = this.flipV[5];
                this.flipV[5] = t;
            }
        }
        this.rotate[1] = (this.rotate[1] + Box.rotAdd[numRotations] & 0x3);
        this.rotate[0] = (this.rotate[0] + Box.rotAdd[numRotations] & 0x3);
        this.clearCache();
        return this;
    }
    
    public Box swapIcons(final int a, final int b) {
        final boolean t2 = this.invisible[a];
        this.invisible[a] = this.invisible[b];
        this.invisible[b] = t2;
        final String temp = this.textureSide[a];
        this.textureSide[a] = this.textureSide[b];
        this.textureSide[b] = temp;
        if (this.flipU != null) {
            final boolean t3 = this.flipU[b];
            this.flipU[b] = this.flipU[a];
            this.flipU[a] = t3;
        }
        if (this.flipV != null) {
            final boolean t3 = this.flipV[b];
            this.flipV[b] = this.flipV[a];
            this.flipV[a] = t3;
        }
        if (this.textureBounds != null) {
            final float[] t4 = this.textureBounds[b];
            this.textureBounds[b] = this.textureBounds[a];
            this.textureBounds[a] = t4;
        }
        return this;
    }
    
    public Box rotateToSideTex(final EnumFacing dir) {
        switch (dir) {
            case UP: {
                this.swapIcons(0, 1);
                final int[] rotate = this.rotate;
                final int n = 5;
                rotate[n] += 2;
                final int[] rotate2 = this.rotate;
                final int n2 = 4;
                rotate2[n2] += 2;
                final int[] rotate3 = this.rotate;
                final int n3 = 3;
                rotate3[n3] += 2;
                final int[] rotate4 = this.rotate;
                final int n4 = 2;
                rotate4[n4] += 2;
                break;
            }
            case NORTH: {
                this.swapIcons(1, 3);
                this.swapIcons(0, 2);
                final int[] rotate5 = this.rotate;
                final int n5 = 5;
                ++rotate5[n5];
                final int[] rotate6 = this.rotate;
                final int n6 = 4;
                rotate6[n6] += 3;
                final int[] rotate7 = this.rotate;
                final int n7 = 1;
                rotate7[n7] += 2;
                final int[] rotate8 = this.rotate;
                final int n8 = 0;
                rotate8[n8] += 2;
                break;
            }
            case SOUTH: {
                this.swapIcons(1, 2);
                this.swapIcons(0, 3);
                final int[] rotate9 = this.rotate;
                final int n9 = 5;
                rotate9[n9] += 3;
                final int[] rotate10 = this.rotate;
                final int n10 = 4;
                ++rotate10[n10];
                break;
            }
            case WEST: {
                this.swapIcons(1, 5);
                this.swapIcons(0, 4);
                final int[] rotate11 = this.rotate;
                final int n11 = 3;
                rotate11[n11] += 3;
                final int[] rotate12 = this.rotate;
                final int n12 = 2;
                ++rotate12[n12];
                final int[] rotate13 = this.rotate;
                final int n13 = 1;
                rotate13[n13] += 3;
                final int[] rotate14 = this.rotate;
                final int n14 = 0;
                rotate14[n14] += 3;
                break;
            }
            case EAST: {
                this.swapIcons(1, 4);
                this.swapIcons(0, 5);
                final int[] rotate15 = this.rotate;
                final int n15 = 3;
                ++rotate15[n15];
                final int[] rotate16 = this.rotate;
                final int n16 = 2;
                rotate16[n16] += 3;
                final int[] rotate17 = this.rotate;
                final int n17 = 1;
                ++rotate17[n17];
                final int[] rotate18 = this.rotate;
                final int n18 = 0;
                ++rotate18[n18];
                break;
            }
        }
        return this;
    }
    
    public Box rotateToSide(final EnumFacing dir) {
        final Box prev = this.copy();
        this.clearCache();
        this.rotateToSideTex(dir);
        switch (dir) {
            case UP: {
                this.minY = 1.0f - prev.maxY;
                this.maxY = 1.0f - prev.minY;
                break;
            }
            case NORTH: {
                this.minZ = prev.minY;
                this.maxZ = prev.maxY;
                this.minY = prev.minX;
                this.maxY = prev.maxX;
                this.minX = prev.minZ;
                this.maxX = prev.maxZ;
                break;
            }
            case SOUTH: {
                this.minZ = 1.0f - prev.maxY;
                this.maxZ = 1.0f - prev.minY;
                this.minY = prev.minX;
                this.maxY = prev.maxX;
                this.minX = 1.0f - prev.maxZ;
                this.maxX = 1.0f - prev.minZ;
                break;
            }
            case WEST: {
                this.minX = prev.minY;
                this.maxX = prev.maxY;
                this.minY = prev.minX;
                this.maxY = prev.maxX;
                this.minZ = 1.0f - prev.maxZ;
                this.maxZ = 1.0f - prev.minZ;
                break;
            }
            case EAST: {
                this.minX = 1.0f - prev.maxY;
                this.maxX = 1.0f - prev.minY;
                this.minY = prev.minX;
                this.maxY = prev.maxX;
                break;
            }
        }
        return this;
    }
    
    public Box setTexture(final String tex) {
        this.texture = tex;
        return this;
    }
    
    public Box setTextureSides(final Object... tex) {
        int s = -1;
        for (final Object aTex : tex) {
            if (aTex instanceof Integer) {
                s = (int)aTex;
            }
            if (aTex instanceof EnumFacing) {
                s = ((EnumFacing)aTex).func_176745_a();
            }
            else if (aTex instanceof String) {
                if (s == -1) {
                    this.texture = (String)aTex;
                }
                else if (s >= 0 && s < 6) {
                    this.textureSide[s] = (String)aTex;
                    ++s;
                }
            }
        }
        return this;
    }
    
    public boolean isFlush(final EnumFacing side) {
        switch (side) {
            case DOWN: {
                return this.minY <= 0.0f;
            }
            case UP: {
                return this.maxY >= 1.0f;
            }
            case NORTH: {
                return this.minZ <= 0.0f;
            }
            case SOUTH: {
                return this.maxZ >= 1.0f;
            }
            case WEST: {
                return this.minX <= 0.0f;
            }
            case EAST: {
                return this.maxX >= 1.0f;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTex() {
        if (this.sprite != null) {
            return this.sprite;
        }
        if (this.texture != null && (this.sprite = (TextureAtlasSprite)Textures.sprites.get((Object)this.texture)) != null) {
            CachedRenderers.register(this);
            return this.sprite;
        }
        for (int i = 0; i < 6; ++i) {
            if ((this.sprite = this.getTextureSide(i)) != null) {
                CachedRenderers.register(this);
                return this.sprite;
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public List<BakedQuad> getQuads(@Nullable final EnumFacing side) {
        if (side != null && this.invisible[side.ordinal()]) {
            return null;
        }
        List<BakedQuad>[] cache = this.cachedQuads;
        if (cache == null) {
            cache = new List[7];
            for (final EnumFacing face : EnumFacing.values()) {
                cache[face.func_176745_a()] = offsetQuadList(this.makeQuads(face), this.renderOffset);
            }
            cache[6] = offsetQuadList(this.makeQuads(null), this.renderOffset);
            if (!ExtraUtils2.deobf_folder) {
                this.cachedQuads = cache;
            }
        }
        final int i = (side == null) ? 6 : side.func_176745_a();
        return cache[i];
    }
    
    @SideOnly(Side.CLIENT)
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        if (side == null) {
            return null;
        }
        final int index = side.func_176745_a();
        switch (index) {
            case 0:
            case 1: {
                if (this.minX == this.maxX) {
                    return null;
                }
                if (this.minZ == this.maxZ) {
                    return null;
                }
                break;
            }
            case 2:
            case 3: {
                if (this.minX == this.maxX) {
                    return null;
                }
                if (this.minY == this.maxY) {
                    return null;
                }
                break;
            }
            case 4:
            case 5: {
                if (this.minY == this.maxY) {
                    return null;
                }
                if (this.minZ == this.maxZ) {
                    return null;
                }
                break;
            }
        }
        TextureAtlasSprite textureAtlasSprite = this.getTextureSide(index);
        if (textureAtlasSprite == null) {
            textureAtlasSprite = Textures.MISSING_SPRITE;
        }
        return makeFlatSideBakedQuad(this, side, textureAtlasSprite, this.tint, this.color);
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTextureSide(final int index) {
        String tex = this.textureSide[index];
        if (tex == null) {
            tex = this.texture;
        }
        if (tex == null) {
            return null;
        }
        final TextureAtlasSprite textureAtlasSprite = (TextureAtlasSprite)Textures.sprites.get((Object)tex);
        if (textureAtlasSprite == null) {
            return null;
        }
        return textureAtlasSprite;
    }
    
    @SideOnly(Side.CLIENT)
    public float getPos(final int i) {
        switch (i) {
            case 0: {
                return this.minX;
            }
            case 1: {
                return this.maxX;
            }
            case 2: {
                return this.minY;
            }
            case 3: {
                return this.maxY;
            }
            case 4: {
                return this.minZ;
            }
            case 5: {
                return this.maxZ;
            }
            default: {
                throw new RuntimeException(i + " is not valid side");
            }
        }
    }
    
    public void clearCache() {
        ExtraUtils2.proxy.clearClientCache(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientClear() {
        this.sprite = null;
        this.cachedQuads = null;
    }
    
    public Box setInvisible(final boolean... sides) {
        System.arraycopy(sides, 0, this.invisible, 0, sides.length);
        return this;
    }
    
    public Box setInvisible(final int mask) {
        for (int i = 0; i < this.invisible.length; ++i) {
            this.invisible[i] = ((mask & 1 << i) != 0x0);
        }
        return this;
    }
    
    public List<BakedQuad> addReverseQuads(final List<BakedQuad> bakedQuads) {
        if (bakedQuads == null || bakedQuads.isEmpty()) {
            return bakedQuads;
        }
        final List<BakedQuad> rev = new ArrayList<BakedQuad>(bakedQuads.size() * 2);
        rev.addAll(bakedQuads);
        for (final BakedQuad bakedQuad : bakedQuads) {
            rev.add(QuadHelper.reverse(bakedQuad));
        }
        return rev;
    }
    
    public Box setTextureBounds(final float[][] floats) {
        this.textureBounds = floats;
        return this;
    }
    
    public Box setFlipU(final int... sides) {
        this.flipU = new boolean[6];
        for (final int side : sides) {
            this.flipU[side] = true;
        }
        return this;
    }
    
    public Box setFlipV(final int... sides) {
        this.flipV = new boolean[6];
        for (final int side : sides) {
            this.flipV[side] = true;
        }
        return this;
    }
    
    public void setRenderOffset(final float dx, final float dy, final float dz) {
        this.renderOffset = new float[] { dx, dy, dz };
    }
    
    public void setInvisible(final EnumFacing... facing) {
        for (final EnumFacing enumFacing : facing) {
            this.invisible[enumFacing.ordinal()] = true;
        }
    }
    
    public AxisAlignedBB toAABB() {
        return new AxisAlignedBB((double)this.minX, (double)this.minY, (double)this.minZ, (double)this.maxX, (double)this.maxY, (double)this.maxZ);
    }
    
    static {
        fullBox = new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
        uv = new int[][][] { { { 1, 5 }, { 1, 4 }, { 0, 4 }, { 0, 5 } }, { { 0, 5 }, { 0, 4 }, { 1, 4 }, { 1, 5 } }, { { 1, 2 }, { 1, 3 }, { 0, 3 }, { 0, 2 } }, { { 1, 2 }, { 1, 3 }, { 0, 3 }, { 0, 2 } }, { { 4, 2 }, { 5, 2 }, { 5, 3 }, { 4, 3 } }, { { 5, 3 }, { 4, 3 }, { 4, 2 }, { 5, 2 } } };
        sidesVertex = new int[][][] { { { 1, 2, 4 }, { 1, 2, 5 }, { 0, 2, 5 }, { 0, 2, 4 } }, { { 0, 3, 4 }, { 0, 3, 5 }, { 1, 3, 5 }, { 1, 3, 4 } }, { { 0, 2, 4 }, { 0, 3, 4 }, { 1, 3, 4 }, { 1, 2, 4 } }, { { 1, 2, 5 }, { 1, 3, 5 }, { 0, 3, 5 }, { 0, 2, 5 } }, { { 0, 2, 4 }, { 0, 2, 5 }, { 0, 3, 5 }, { 0, 3, 4 } }, { { 1, 3, 4 }, { 1, 3, 5 }, { 1, 2, 5 }, { 1, 2, 4 } } };
        colShade = new int[] { -8421505, -1, -3355444, -3355444, -6710887, -6710887 };
        colShadeMult = new float[] { 0.5f, 1.0f, 0.8f, 0.8f, 0.6f, 0.6f };
        Box.rotAdd = new int[] { 0, 1, 2, 3 };
    }
}
