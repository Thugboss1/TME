// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.client.renderer.vertex.VertexFormat;
import com.google.common.collect.ImmutableSet;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import java.util.EnumMap;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.util.math.Vec3d;

public class RenderResizableCuboid
{
    public static final Vec3d VEC_ONE;
    public static final Vec3d VEC_ZERO;
    public static final Vec3d VEC_HALF;
    public static final RenderResizableCuboid INSTANCE;
    private static final Map<EnumFacing, Vec3d> aoMap;
    private static final int U_MIN = 0;
    private static final int U_MAX = 1;
    private static final int V_MIN = 2;
    private static final int V_MAX = 3;
    protected RenderManager manager;
    
    public RenderResizableCuboid() {
        this.manager = Minecraft.func_71410_x().func_175598_ae();
    }
    
    public static Vec3d withValue(final Vec3d vector, final EnumFacing.Axis axis, final double value) {
        if (axis == EnumFacing.Axis.X) {
            return new Vec3d(value, vector.field_72448_b, vector.field_72449_c);
        }
        if (axis == EnumFacing.Axis.Y) {
            return new Vec3d(vector.field_72450_a, value, vector.field_72449_c);
        }
        if (axis == EnumFacing.Axis.Z) {
            return new Vec3d(vector.field_72450_a, vector.field_72448_b, value);
        }
        throw new RuntimeException("Was given a null axis! That was probably not intentional, consider this a bug! (Vector = " + vector + ")");
    }
    
    public static BlockPos convertFloor(final Vec3d vec) {
        return new BlockPos(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
    }
    
    public static Vec3d convert(final Vec3i vec3i) {
        return new Vec3d((double)vec3i.func_177958_n(), (double)vec3i.func_177956_o(), (double)vec3i.func_177952_p());
    }
    
    public static Vec3d convert(final EnumFacing face) {
        if (face == null) {
            return RenderResizableCuboid.VEC_ZERO;
        }
        return new Vec3d((double)face.func_82601_c(), (double)face.func_96559_d(), (double)face.func_82599_e());
    }
    
    public static EnumFacing[] getNeighbours(final EnumFacing face) {
        final EnumFacing[] faces = new EnumFacing[4];
        int ordinal = 0;
        for (final EnumFacing next : EnumFacing.field_82609_l) {
            if (next.func_176740_k() != face.func_176740_k()) {
                faces[ordinal] = next;
                ++ordinal;
            }
        }
        return faces;
    }
    
    public static void setWorldRendererRGB(final BufferBuilder wr, final Vec3d color) {
        wr.func_181666_a((float)color.field_72450_a, (float)color.field_72448_b, (float)color.field_72449_c, 1.0f);
    }
    
    public static Vec3d vec3(final double value) {
        return new Vec3d(value, value, value);
    }
    
    public static Vec3d multiply(final Vec3d vec, final double multiple) {
        return new Vec3d(vec.field_72450_a * multiple, vec.field_72448_b * multiple, vec.field_72449_c * multiple);
    }
    
    public static Vec3d convertMiddle(final Vec3i vec3i) {
        return convert(vec3i).func_178787_e(RenderResizableCuboid.VEC_HALF);
    }
    
    public static double getValue(final Vec3d vector, final EnumFacing.Axis axis) {
        if (axis == EnumFacing.Axis.X) {
            return vector.field_72450_a;
        }
        if (axis == EnumFacing.Axis.Y) {
            return vector.field_72448_b;
        }
        if (axis == EnumFacing.Axis.Z) {
            return vector.field_72449_c;
        }
        throw new RuntimeException("Was given a null axis! That was probably not intentional, consider this a bug! (Vector = " + vector + ")");
    }
    
    public void renderCubeFromCentre(final MekanismRenderer.Model3D cuboid) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(-cuboid.sizeX()) / 2.0f, (float)(-cuboid.sizeY()) / 2.0f, (float)(-cuboid.sizeZ()) / 2.0f);
        this.renderCube(cuboid, EnumShadeArgument.NONE, null, null, null);
        GlStateManager.func_179121_F();
    }
    
    public void renderCube(final MekanismRenderer.Model3D cuboid) {
        this.renderCube(cuboid, EnumShadeArgument.NONE, null, null, null);
    }
    
    public void renderCube(final MekanismRenderer.Model3D cube, final EnumShadeArgument shadeTypes, final IBlockLocation formula, IFacingLocation faceFormula, final IBlockAccess world) {
        if (faceFormula == null) {
            faceFormula = DefaultFacingLocation.INSTANCE;
        }
        final TextureAtlasSprite[] sprites = cube.textures;
        int[] flips = cube.textureFlips;
        if (flips == null) {
            flips = new int[6];
        }
        final Vec3d textureStart = new Vec3d(cube.textureStartX / 16.0, cube.textureStartY / 16.0, cube.textureStartZ / 16.0);
        final Vec3d textureSize = new Vec3d(cube.textureSizeX / 16.0, cube.textureSizeY / 16.0, cube.textureSizeZ / 16.0);
        final Vec3d textureOffset = new Vec3d(cube.textureOffsetX / 16.0, cube.textureOffsetY / 16.0, cube.textureOffsetZ / 16.0);
        final Vec3d size = new Vec3d(cube.sizeX(), cube.sizeY(), cube.sizeZ());
        this.manager.field_78724_e.func_110577_a(TextureMap.field_110575_b);
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder wr = tess.func_178180_c();
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179140_f();
        wr.func_181668_a(7, shadeTypes.vertexFormat);
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (cube.shouldSideRender(face)) {
                this.renderCuboidFace(wr, face, sprites, flips, textureStart, textureSize, size, textureOffset, shadeTypes, formula, faceFormula, world);
            }
        }
        tess.func_78381_a();
        GlStateManager.func_179145_e();
        GlStateManager.func_179118_c();
    }
    
    private void renderCuboidFace(final BufferBuilder wr, EnumFacing face, final TextureAtlasSprite[] sprites, final int[] flips, final Vec3d textureStart, final Vec3d textureSize, final Vec3d size, final Vec3d textureOffset, final EnumShadeArgument shadeTypes, final IBlockLocation locationFormula, final IFacingLocation faceFormula, final IBlockAccess access) {
        final int ordinal = face.ordinal();
        if (sprites[ordinal] == null) {
            return;
        }
        final Vec3d textureEnd = textureStart.func_178787_e(textureSize);
        final float[] uv = this.getUVArray(sprites[ordinal], flips[ordinal], face, textureStart, textureEnd);
        final List<RenderInfo> renderInfoList = this.getRenderInfos(uv, face, size, textureSize, textureOffset);
        final EnumFacing.Axis u = (face.func_176740_k() == EnumFacing.Axis.X) ? EnumFacing.Axis.Z : EnumFacing.Axis.X;
        final EnumFacing.Axis v = (face.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.Axis.Z : EnumFacing.Axis.Y;
        final double other = (face.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) ? getValue(size, face.func_176740_k()) : 0.0;
        face = ((face.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) ? face : face.func_176734_d());
        final EnumFacing opposite = face.func_176734_d();
        for (final RenderInfo ri : renderInfoList) {
            this.renderPoint(wr, face, u, v, other, ri, true, false, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, face, u, v, other, ri, true, true, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, face, u, v, other, ri, false, true, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, face, u, v, other, ri, false, false, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, opposite, u, v, other, ri, false, false, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, opposite, u, v, other, ri, false, true, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, opposite, u, v, other, ri, true, true, locationFormula, faceFormula, access, shadeTypes);
            this.renderPoint(wr, opposite, u, v, other, ri, true, false, locationFormula, faceFormula, access, shadeTypes);
        }
    }
    
    private void renderPoint(final BufferBuilder wr, final EnumFacing face, final EnumFacing.Axis u, final EnumFacing.Axis v, final double other, final RenderInfo ri, final boolean minU, final boolean minV, final IBlockLocation locationFormula, final IFacingLocation faceFormula, final IBlockAccess access, final EnumShadeArgument shadeTypes) {
        final int U_ARRAY = minU ? 0 : 1;
        final int n = minV ? 2 : 3;
        Vec3d vertex = withValue(RenderResizableCuboid.VEC_ZERO, u, ri.xyz[U_ARRAY]);
        vertex = withValue(vertex, v, ri.xyz[n]);
        vertex = withValue(vertex, face.func_176740_k(), other);
        wr.func_181662_b(vertex.field_72450_a, vertex.field_72448_b, vertex.field_72449_c);
        wr.func_187315_a((double)ri.uv[U_ARRAY], (double)ri.uv[n]);
        if (shadeTypes.isEnabled(EnumShadeType.FACE)) {
            setWorldRendererRGB(wr, RenderResizableCuboid.aoMap.get(faceFormula.transformToWorld(face)));
        }
        if (shadeTypes.isEnabled(EnumShadeType.AMBIENT_OCCLUSION)) {
            this.applyLocalAO(wr, faceFormula.transformToWorld(face), locationFormula, access, shadeTypes, vertex);
        }
        else if (shadeTypes.isEnabled(EnumShadeType.LIGHT)) {
            final Vec3d transVertex = locationFormula.transformToWorld(vertex);
            final BlockPos pos = convertFloor(transVertex);
            final IBlockState block = access.func_180495_p(pos);
            final int combindedLight = block.func_185889_a(access, pos);
            wr.func_187314_a(combindedLight >> 16 & 0xFFFF, combindedLight & 0xFFFF);
        }
        wr.func_181675_d();
    }
    
    private void applyLocalAO(final BufferBuilder wr, final EnumFacing face, final IBlockLocation locationFormula, final IBlockAccess access, final EnumShadeArgument shadeTypes, final Vec3d vertex) {
        final boolean allAround = false;
        final int numPositions = allAround ? 7 : 5;
        final int[] skyLight = new int[numPositions];
        final int[] blockLight = new int[numPositions];
        final float[] colorMultiplier = new float[numPositions];
        final double[] distances = new double[numPositions];
        double totalDist = 0.0;
        final Vec3d transVertex = locationFormula.transformToWorld(vertex);
        BlockPos pos = convertFloor(transVertex);
        IBlockState state = access.func_180495_p(pos);
        int combindedLight = state.func_185889_a(access, pos);
        skyLight[0] = combindedLight / 65536;
        blockLight[0] = combindedLight % 65536;
        colorMultiplier[0] = state.func_185892_j();
        distances[0] = transVertex.func_72438_d(convertMiddle((Vec3i)pos));
        int index = 0;
        final EnumFacing[] array;
        final EnumFacing[] testArray = array = (allAround ? EnumFacing.field_82609_l : getNeighbours(face));
        for (final EnumFacing otherFace : array) {
            final Vec3d nearestOther = vertex.func_178787_e(convert(otherFace));
            pos = convertFloor(locationFormula.transformToWorld(nearestOther));
            state = access.func_180495_p(pos);
            combindedLight = state.func_185889_a(access, pos);
            ++index;
            skyLight[index] = combindedLight / 65536;
            blockLight[index] = combindedLight % 65536;
            colorMultiplier[index] = state.func_185892_j();
            distances[index] = 1.0 / (transVertex.func_72438_d(convertMiddle((Vec3i)pos)) + 0.1);
            totalDist += distances[index];
        }
        double avgBlockLight = 0.0;
        double avgSkyLight = 0.0;
        float avgColorMultiplier = 0.0f;
        for (int i = 0; i < numPositions; ++i) {
            final double part = distances[i] / totalDist;
            avgBlockLight += blockLight[i] * part;
            avgSkyLight += skyLight[i] * part;
            avgColorMultiplier += (float)(colorMultiplier[i] * part);
        }
        if (shadeTypes.isEnabled(EnumShadeType.LIGHT)) {
            final int capBlockLight = (int)avgBlockLight;
            final int capSkyLight = (int)avgSkyLight;
            wr.func_187314_a(capBlockLight, capSkyLight);
        }
        Vec3d color;
        if (shadeTypes.isEnabled(EnumShadeType.FACE)) {
            color = RenderResizableCuboid.aoMap.get(face);
        }
        else {
            color = RenderResizableCuboid.VEC_ONE;
        }
        color = multiply(color, avgColorMultiplier);
        setWorldRendererRGB(wr, color);
    }
    
    public void renderCubeStatic(final List<BakedQuad> quads, final MekanismRenderer.Model3D cuboid) {
        final TextureAtlasSprite[] sprites = cuboid.textures;
        int[] flips = cuboid.textureFlips;
        if (flips == null) {
            flips = new int[6];
        }
        final double textureStartX = cuboid.textureStartX / 16.0;
        final double textureStartY = cuboid.textureStartY / 16.0;
        final double textureStartZ = cuboid.textureStartZ / 16.0;
        final double textureSizeX = cuboid.textureSizeX / 16.0;
        final double textureSizeY = cuboid.textureSizeY / 16.0;
        final double textureSizeZ = cuboid.textureSizeZ / 16.0;
        final double textureEndX = textureSizeX + textureStartX;
        final double textureEndY = textureSizeY + textureStartY;
        final double textureEndZ = textureSizeZ + textureStartZ;
        final double textureOffsetX = cuboid.textureOffsetX / 16.0;
        final double textureOffsetY = cuboid.textureOffsetY / 16.0;
        final double textureOffsetZ = cuboid.textureOffsetZ / 16.0;
        final double sizeX = cuboid.sizeX();
        final double sizeY = cuboid.sizeY();
        final double sizeZ = cuboid.sizeZ();
        if (sprites[0] != null) {
            final float[] uv = this.getUVArray(sprites[0], flips[0], textureStartX, textureEndX, textureStartZ, textureEndZ);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeX, sizeZ, textureSizeX, textureSizeZ, textureOffsetX, textureOffsetZ)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.Y);
                final double[][] arr = { { ri.xyz[1], cuboid.posY, ri.xyz[2], -1.0, ri.uv[1], ri.uv[2], 0.0 }, { ri.xyz[1], cuboid.posY, ri.xyz[3], -1.0, ri.uv[1], ri.uv[3], 0.0 }, { ri.xyz[0], cuboid.posY, ri.xyz[3], -1.0, ri.uv[0], ri.uv[3], 0.0 }, { ri.xyz[0], cuboid.posY, ri.xyz[2], -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.DOWN, sprites[0]);
            }
        }
        if (sprites[1] != null) {
            final float[] uv = this.getUVArray(sprites[1], flips[1], textureStartX, textureEndX, textureStartZ, textureEndZ);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeX, sizeZ, textureSizeX, textureSizeZ, textureOffsetX, textureOffsetZ)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.Y);
                final double[][] arr = { { ri.xyz[1], sizeY + cuboid.posY, ri.xyz[2], -1.0, ri.uv[1], ri.uv[2], 0.0 }, { ri.xyz[1], sizeY + cuboid.posY, ri.xyz[3], -1.0, ri.uv[1], ri.uv[3], 0.0 }, { ri.xyz[0], sizeY + cuboid.posY, ri.xyz[3], -1.0, ri.uv[0], ri.uv[3], 0.0 }, { ri.xyz[0], sizeY + cuboid.posY, ri.xyz[2], -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.UP, sprites[1]);
            }
        }
        if (sprites[2] != null) {
            final float[] uv = this.getUVArray(sprites[2], flips[2], textureStartX, textureEndX, textureStartY, textureEndY);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeX, sizeY, textureSizeX, textureSizeY, textureOffsetX, textureOffsetY)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.Z);
                final double[][] arr = { { ri.xyz[1], ri.xyz[2], cuboid.posZ, -1.0, ri.uv[1], ri.uv[2], 0.0 }, { ri.xyz[1], ri.xyz[3], cuboid.posZ, -1.0, ri.uv[1], ri.uv[3], 0.0 }, { ri.xyz[0], ri.xyz[3], cuboid.posZ, -1.0, ri.uv[0], ri.uv[3], 0.0 }, { ri.xyz[0], ri.xyz[2], cuboid.posZ, -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.NORTH, sprites[2]);
            }
        }
        if (sprites[3] != null) {
            final float[] uv = this.getUVArray(sprites[3], flips[3], textureStartX, textureEndX, textureStartY, textureEndY);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeX, sizeY, textureSizeX, textureSizeY, textureOffsetX, textureOffsetY)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.Z);
                final double[][] arr = { { ri.xyz[1], ri.xyz[2], cuboid.posZ + sizeZ, -1.0, ri.uv[1], ri.uv[2], 0.0 }, { ri.xyz[1], ri.xyz[3], cuboid.posZ + sizeZ, -1.0, ri.uv[1], ri.uv[3], 0.0 }, { ri.xyz[0], ri.xyz[3], cuboid.posZ + sizeZ, -1.0, ri.uv[0], ri.uv[3], 0.0 }, { ri.xyz[0], ri.xyz[2], cuboid.posZ + sizeZ, -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.SOUTH, sprites[3]);
            }
        }
        if (sprites[4] != null) {
            final float[] uv = this.getUVArray(sprites[4], flips[4], textureStartZ, textureEndZ, textureStartY, textureEndY);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeZ, sizeY, textureSizeZ, textureSizeY, textureOffsetZ, textureOffsetY)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.X);
                final double[][] arr = { { cuboid.posX, ri.xyz[2], ri.xyz[1], -1.0, ri.uv[1], ri.uv[2], 0.0 }, { cuboid.posX, ri.xyz[3], ri.xyz[1], -1.0, ri.uv[1], ri.uv[3], 0.0 }, { cuboid.posX, ri.xyz[3], ri.xyz[0], -1.0, ri.uv[0], ri.uv[3], 0.0 }, { cuboid.posX, ri.xyz[2], ri.xyz[0], -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.WEST, sprites[4]);
            }
        }
        if (sprites[5] != null) {
            final float[] uv = this.getUVArray(sprites[5], flips[5], textureStartZ, textureEndZ, textureStartY, textureEndY);
            for (RenderInfo ri : this.getRenderInfos(uv, sizeZ, sizeY, textureSizeZ, textureSizeY, textureOffsetZ, textureOffsetY)) {
                ri = ri.offset(cuboid, EnumFacing.Axis.X);
                final double[][] arr = { { cuboid.posX + sizeX, ri.xyz[2], ri.xyz[1], -1.0, ri.uv[1], ri.uv[2], 0.0 }, { cuboid.posX + sizeX, ri.xyz[3], ri.xyz[1], -1.0, ri.uv[1], ri.uv[3], 0.0 }, { cuboid.posX + sizeX, ri.xyz[3], ri.xyz[0], -1.0, ri.uv[0], ri.uv[3], 0.0 }, { cuboid.posX + sizeX, ri.xyz[2], ri.xyz[0], -1.0, ri.uv[0], ri.uv[2], 0.0 } };
                this.convertToDoubleQuads(quads, arr, EnumFacing.EAST, sprites[5]);
            }
        }
    }
    
    private void convertToDoubleQuads(final List<BakedQuad> quads, final double[][] points, final EnumFacing face, final TextureAtlasSprite sprite) {
        BakedQuad quad = this.convertToQuad(points, face, sprite);
        quads.add(quad);
        final double[][] otherPoints = { points[3], points[2], points[1], points[0] };
        quad = this.convertToQuad(otherPoints, face, sprite);
        quads.add(quad);
    }
    
    private BakedQuad convertToQuad(final double[][] points, final EnumFacing face, final TextureAtlasSprite sprite) {
        final int[] list = new int[points.length * points[0].length];
        for (int i = 0; i < points.length; ++i) {
            final double[] arr = points[i];
            for (int j = 0; j < arr.length; ++j) {
                final double d = arr[j];
                int used;
                if (j == 3 || j == 6) {
                    used = (int)d;
                }
                else {
                    used = Float.floatToRawIntBits((float)d);
                }
                list[i * arr.length + j] = used;
            }
        }
        return new BakedQuad(list, -1, face, sprite, true, DefaultVertexFormats.field_176599_b);
    }
    
    private float[] getUVArray(final TextureAtlasSprite sprite, final int flips, final double startU, final double endU, final double startV, final double endV) {
        final float minU = sprite.func_94214_a(startU * 16.0);
        final float maxU = sprite.func_94214_a(endU * 16.0);
        final float minV = sprite.func_94207_b(startV * 16.0);
        final float maxV = sprite.func_94207_b(endV * 16.0);
        final float[] uvarray = { minU, maxU, minV, maxV };
        if (flips % 2 == 1) {
            final float holder = uvarray[0];
            uvarray[0] = uvarray[1];
            uvarray[1] = holder;
        }
        if (flips >> 1 == 1) {
            final float holder = uvarray[2];
            uvarray[2] = uvarray[3];
            uvarray[3] = holder;
        }
        return uvarray;
    }
    
    private float[] getUVArray(final TextureAtlasSprite sprite, final int flips, final EnumFacing face, final Vec3d start, final Vec3d end) {
        final EnumFacing.Axis u = (face.func_176740_k() == EnumFacing.Axis.X) ? EnumFacing.Axis.Z : EnumFacing.Axis.X;
        final EnumFacing.Axis v = (face.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.Axis.Z : EnumFacing.Axis.Y;
        final float minU = sprite.func_94214_a(getValue(start, u) * 16.0);
        final float maxU = sprite.func_94214_a(getValue(end, u) * 16.0);
        final float minV = sprite.func_94207_b(getValue(start, v) * 16.0);
        final float maxV = sprite.func_94207_b(getValue(end, v) * 16.0);
        final float[] uvarray = { minU, maxU, minV, maxV };
        if (flips % 2 == 1) {
            final float holder = uvarray[0];
            uvarray[0] = uvarray[1];
            uvarray[1] = holder;
        }
        if (flips >> 1 == 1) {
            final float holder = uvarray[2];
            uvarray[2] = uvarray[3];
            uvarray[3] = holder;
        }
        return uvarray;
    }
    
    private List<RenderInfo> getRenderInfos(final float[] uv, final EnumFacing face, final Vec3d size, final Vec3d texSize, final Vec3d texOffset) {
        final EnumFacing.Axis u = (face.func_176740_k() == EnumFacing.Axis.X) ? EnumFacing.Axis.Z : EnumFacing.Axis.X;
        final EnumFacing.Axis v = (face.func_176740_k() == EnumFacing.Axis.Y) ? EnumFacing.Axis.Z : EnumFacing.Axis.Y;
        final double sizeU = getValue(size, u);
        final double sizeV = getValue(size, v);
        final double textureSizeU = getValue(texSize, u);
        final double textureSizeV = getValue(texSize, v);
        final double textureOffsetU = getValue(texOffset, u);
        final double textureOffsetV = getValue(texOffset, v);
        return this.getRenderInfos(uv, sizeU, sizeV, textureSizeU, textureSizeV, textureOffsetU, textureOffsetV);
    }
    
    private List<RenderInfo> getRenderInfos(final float[] uv, final double sizeU, final double sizeV, final double textureSizeU, final double textureSizeV, final double textureOffsetU, final double textureOffsetV) {
        final List<RenderInfo> infos = new ArrayList<RenderInfo>();
        boolean firstU = true;
        for (double u = 0.0; u < sizeU; u += textureSizeU) {
            final float[] uvCu = Arrays.copyOf(uv, 4);
            double addU = textureSizeU;
            boolean lowerU = false;
            if (firstU && textureOffsetU != 0.0) {
                uvCu[0] += (uvCu[1] - uvCu[0]) * (float)textureOffsetU;
                addU -= textureOffsetU;
                lowerU = true;
            }
            if (u + addU > sizeU) {
                addU = sizeU - u;
                if (firstU && textureOffsetU != 0.0) {
                    uvCu[1] = uvCu[0] + (uvCu[1] - uvCu[0]) * (float)(addU / (textureSizeU - textureOffsetU));
                }
                else {
                    uvCu[1] = uvCu[0] + (uvCu[1] - uvCu[0]) * (float)(addU / textureSizeU);
                }
            }
            firstU = false;
            boolean firstV = true;
            for (double v = 0.0; v < sizeV; v += textureSizeV) {
                final float[] uvCv = Arrays.copyOf(uvCu, 4);
                double addV = textureSizeV;
                boolean lowerV = false;
                if (firstV && textureOffsetV != 0.0) {
                    uvCv[2] += (uvCv[3] - uvCv[2]) * (float)textureOffsetV;
                    addV -= textureOffsetV;
                    lowerV = true;
                }
                if (v + addV > sizeV) {
                    addV = sizeV - v;
                    if (firstV && textureOffsetV != 0.0) {
                        uvCv[3] = uvCv[2] + (uvCv[3] - uvCv[2]) * (float)(addV / (textureSizeV - textureOffsetV));
                    }
                    else {
                        uvCv[3] = uvCv[2] + (uvCv[3] - uvCv[2]) * (float)(addV / textureSizeV);
                    }
                }
                final double[] xyz = { u, u + addU, v, v + addV };
                infos.add(new RenderInfo(uvCv, xyz));
                if (lowerV) {
                    v -= textureOffsetV;
                }
                firstV = false;
            }
            if (lowerU) {
                u -= textureOffsetU;
            }
        }
        return infos;
    }
    
    static {
        VEC_ONE = vec3(1.0);
        VEC_ZERO = vec3(0.0);
        VEC_HALF = vec3(0.5);
        INSTANCE = new RenderResizableCuboid();
        (aoMap = new EnumMap<EnumFacing, Vec3d>(EnumFacing.class)).put(EnumFacing.UP, vec3(1.0));
        RenderResizableCuboid.aoMap.put(EnumFacing.DOWN, vec3(0.5));
        RenderResizableCuboid.aoMap.put(EnumFacing.NORTH, vec3(0.8));
        RenderResizableCuboid.aoMap.put(EnumFacing.SOUTH, vec3(0.8));
        RenderResizableCuboid.aoMap.put(EnumFacing.EAST, vec3(0.6));
        RenderResizableCuboid.aoMap.put(EnumFacing.WEST, vec3(0.6));
    }
    
    public enum DefaultFacingLocation implements IFacingLocation
    {
        INSTANCE;
        
        @Override
        public EnumFacing transformToWorld(final EnumFacing face) {
            return face;
        }
    }
    
    public enum EnumShadeType
    {
        FACE(DefaultVertexFormats.field_181714_n), 
        LIGHT(DefaultVertexFormats.field_181716_p), 
        AMBIENT_OCCLUSION(DefaultVertexFormats.field_181714_n);
        
        private final VertexFormatElement element;
        
        private EnumShadeType(final VertexFormatElement element) {
            this.element = element;
        }
    }
    
    public enum EnumShadeArgument
    {
        NONE(new EnumShadeType[0]), 
        FACE(new EnumShadeType[] { EnumShadeType.FACE }), 
        FACE_LIGHT(new EnumShadeType[] { EnumShadeType.FACE, EnumShadeType.LIGHT }), 
        FACE_OCCLUDE(new EnumShadeType[] { EnumShadeType.FACE, EnumShadeType.AMBIENT_OCCLUSION }), 
        FACE_LIGHT_OCCLUDE(new EnumShadeType[] { EnumShadeType.FACE, EnumShadeType.LIGHT, EnumShadeType.AMBIENT_OCCLUSION }), 
        LIGHT(new EnumShadeType[] { EnumShadeType.LIGHT }), 
        LIGHT_OCCLUDE(new EnumShadeType[] { EnumShadeType.LIGHT, EnumShadeType.AMBIENT_OCCLUSION }), 
        OCCLUDE(new EnumShadeType[] { EnumShadeType.AMBIENT_OCCLUSION });
        
        public final ImmutableSet<EnumShadeType> types;
        final VertexFormat vertexFormat;
        
        private EnumShadeArgument(final EnumShadeType[] types) {
            (this.vertexFormat = new VertexFormat()).func_181721_a(DefaultVertexFormats.field_181713_m);
            this.vertexFormat.func_181721_a(DefaultVertexFormats.field_181715_o);
            for (final EnumShadeType type : types) {
                if (!this.vertexFormat.func_177343_g().contains(type.element)) {
                    this.vertexFormat.func_181721_a(type.element);
                }
            }
            this.types = (ImmutableSet<EnumShadeType>)ImmutableSet.copyOf((Object[])types);
        }
        
        public boolean isEnabled(final EnumShadeType type) {
            return this.types.contains((Object)type);
        }
    }
    
    private static final class RenderInfo
    {
        private final float[] uv;
        private final double[] xyz;
        
        public RenderInfo(final float[] uv, final double[] xyz) {
            this.uv = uv;
            this.xyz = xyz;
        }
        
        public RenderInfo offset(final MekanismRenderer.Model3D ent, final EnumFacing.Axis axis) {
            switch (axis) {
                case X: {
                    return new RenderInfo(this.uv, new double[] { this.xyz[0] + ent.posZ, this.xyz[1] + ent.posZ, this.xyz[2] + ent.posY, this.xyz[3] + ent.posY });
                }
                case Y: {
                    return new RenderInfo(this.uv, new double[] { this.xyz[0] + ent.posX, this.xyz[1] + ent.posX, this.xyz[2] + ent.posZ, this.xyz[3] + ent.posZ });
                }
                case Z: {
                    return new RenderInfo(this.uv, new double[] { this.xyz[0] + ent.posX, this.xyz[1] + ent.posX, this.xyz[2] + ent.posY, this.xyz[3] + ent.posY });
                }
                default: {
                    return new RenderInfo(this.uv, this.xyz);
                }
            }
        }
    }
    
    public interface IFacingLocation
    {
        EnumFacing transformToWorld(final EnumFacing p0);
    }
    
    public interface IBlockLocation
    {
        Vec3d transformToWorld(final Vec3d p0);
    }
}
