// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import java.util.Random;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.decorative.solid.BlockQuartzGlass;
import appeng.decorative.solid.GlassState;
import java.util.Collections;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.function.Function;
import com.google.common.base.Strings;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

class GlassBakedModel implements IBakedModel
{
    private static final byte[][][] OFFSETS;
    static final ResourceLocation TEXTURE_A;
    static final ResourceLocation TEXTURE_B;
    static final ResourceLocation TEXTURE_C;
    static final ResourceLocation TEXTURE_D;
    static final ResourceLocation[] TEXTURES_FRAME;
    private final TextureAtlasSprite[] glassTextures;
    private final TextureAtlasSprite[] frameTextures;
    private final VertexFormat vertexFormat;
    
    private static ResourceLocation[] generateTexturesFrame() {
        return IntStream.range(1, 16).mapToObj((IntFunction<?>)Integer::toBinaryString).map(s -> Strings.padStart(s, 4, '0')).map(s -> {
            new ResourceLocation("appliedenergistics2:blocks/glass/quartz_glass_frame" + s);
            return;
        }).toArray(ResourceLocation[]::new);
    }
    
    public GlassBakedModel(final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        this.glassTextures = new TextureAtlasSprite[] { bakedTextureGetter.apply(GlassBakedModel.TEXTURE_A), bakedTextureGetter.apply(GlassBakedModel.TEXTURE_B), bakedTextureGetter.apply(GlassBakedModel.TEXTURE_C), bakedTextureGetter.apply(GlassBakedModel.TEXTURE_D) };
        this.vertexFormat = format;
        this.frameTextures = new TextureAtlasSprite[16];
        for (int i = 0; i < GlassBakedModel.TEXTURES_FRAME.length; ++i) {
            this.frameTextures[1 + i] = bakedTextureGetter.apply(GlassBakedModel.TEXTURES_FRAME[i]);
        }
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (!(state instanceof IExtendedBlockState) || side == null) {
            return Collections.emptyList();
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        final GlassState glassState = (GlassState)extState.getValue((IUnlistedProperty)BlockQuartzGlass.GLASS_STATE);
        if (glassState == null) {
            return Collections.emptyList();
        }
        final int cx = Math.abs(glassState.getX() % 10);
        final int cy = Math.abs(glassState.getY() % 10);
        final int cz = Math.abs(glassState.getZ() % 10);
        int u = GlassBakedModel.OFFSETS[cx][cy][cz] % 4;
        int v = GlassBakedModel.OFFSETS[9 - cx][9 - cy][9 - cz] % 4;
        final int texIdx = Math.abs((GlassBakedModel.OFFSETS[cx][cy][cz] + (glassState.getX() + glassState.getY() + glassState.getZ())) % 4);
        if (texIdx < 2) {
            u /= 2;
            v /= 2;
        }
        final TextureAtlasSprite glassTexture = this.glassTextures[texIdx];
        final List<BakedQuad> quads = new ArrayList<BakedQuad>(5);
        final List<Vec3d> corners = RenderHelper.getFaceCorners(side);
        quads.add(this.createQuad(side, corners, glassTexture, (float)u, (float)v));
        final int edgeBitmask = makeBitmask(glassState, side);
        final TextureAtlasSprite sideSprite = this.frameTextures[edgeBitmask];
        if (sideSprite != null) {
            quads.add(this.createQuad(side, corners, sideSprite, 0.0f, 0.0f));
        }
        return quads;
    }
    
    private static int makeBitmask(final GlassState state, final EnumFacing side) {
        switch (side) {
            case DOWN: {
                return makeBitmask(state, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.WEST);
            }
            case UP: {
                return makeBitmask(state, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.EAST);
            }
            case NORTH: {
                return makeBitmask(state, EnumFacing.UP, EnumFacing.WEST, EnumFacing.DOWN, EnumFacing.EAST);
            }
            case SOUTH: {
                return makeBitmask(state, EnumFacing.UP, EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.WEST);
            }
            case WEST: {
                return makeBitmask(state, EnumFacing.UP, EnumFacing.SOUTH, EnumFacing.DOWN, EnumFacing.NORTH);
            }
            case EAST: {
                return makeBitmask(state, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.DOWN, EnumFacing.SOUTH);
            }
            default: {
                throw new IllegalArgumentException("Unsupported side!");
            }
        }
    }
    
    private static int makeBitmask(final GlassState state, final EnumFacing up, final EnumFacing right, final EnumFacing down, final EnumFacing left) {
        int bitmask = 0;
        if (!state.isFlushWith(up)) {
            bitmask |= 0x1;
        }
        if (!state.isFlushWith(right)) {
            bitmask |= 0x2;
        }
        if (!state.isFlushWith(down)) {
            bitmask |= 0x4;
        }
        if (!state.isFlushWith(left)) {
            bitmask |= 0x8;
        }
        return bitmask;
    }
    
    private BakedQuad createQuad(final EnumFacing side, final List<Vec3d> corners, final TextureAtlasSprite sprite, final float uOffset, final float vOffset) {
        return this.createQuad(side, corners.get(0), corners.get(1), corners.get(2), corners.get(3), sprite, uOffset, vOffset);
    }
    
    private BakedQuad createQuad(final EnumFacing side, final Vec3d c1, final Vec3d c2, final Vec3d c3, final Vec3d c4, final TextureAtlasSprite sprite, final float uOffset, final float vOffset) {
        final Vec3d normal = new Vec3d(side.func_176730_m());
        final float u1 = MathHelper.func_76131_a(0.0f - uOffset, 0.0f, 16.0f);
        final float u2 = MathHelper.func_76131_a(16.0f - uOffset, 0.0f, 16.0f);
        final float v1 = MathHelper.func_76131_a(0.0f - vOffset, 0.0f, 16.0f);
        final float v2 = MathHelper.func_76131_a(16.0f - vOffset, 0.0f, 16.0f);
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(this.vertexFormat);
        builder.setTexture(sprite);
        this.putVertex(builder, normal, c1.field_72450_a, c1.field_72448_b, c1.field_72449_c, sprite, u1, v1);
        this.putVertex(builder, normal, c2.field_72450_a, c2.field_72448_b, c2.field_72449_c, sprite, u1, v2);
        this.putVertex(builder, normal, c3.field_72450_a, c3.field_72448_b, c3.field_72449_c, sprite, u2, v2);
        this.putVertex(builder, normal, c4.field_72450_a, c4.field_72448_b, c4.field_72449_c, sprite, u2, v1);
        return (BakedQuad)builder.build();
    }
    
    private void putVertex(final UnpackedBakedQuad.Builder builder, final Vec3d normal, final double x, final double y, final double z, final TextureAtlasSprite sprite, float u, float v) {
        for (int e = 0; e < this.vertexFormat.func_177345_h(); ++e) {
            switch (this.vertexFormat.func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    builder.put(e, new float[] { (float)x, (float)y, (float)z, 1.0f });
                    break;
                }
                case COLOR: {
                    builder.put(e, new float[] { 1.0f, 1.0f, 1.0f, 1.0f });
                    break;
                }
                case UV: {
                    if (this.vertexFormat.func_177348_c(e).func_177369_e() == 0) {
                        u = sprite.func_94214_a((double)u);
                        v = sprite.func_94207_b((double)v);
                        builder.put(e, new float[] { u, v, 0.0f, 1.0f });
                        break;
                    }
                }
                case NORMAL: {
                    builder.put(e, new float[] { (float)normal.field_72450_a, (float)normal.field_72448_b, (float)normal.field_72449_c, 0.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.frameTextures[this.frameTextures.length - 1];
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    private static byte[][][] generateOffsets() {
        final Random r = new Random(924L);
        final byte[][][] offset = new byte[10][10][10];
        for (int x = 0; x < 10; ++x) {
            for (int y = 0; y < 10; ++y) {
                r.nextBytes(offset[x][y]);
            }
        }
        return offset;
    }
    
    static {
        OFFSETS = generateOffsets();
        TEXTURE_A = new ResourceLocation("appliedenergistics2:blocks/glass/quartz_glass_a");
        TEXTURE_B = new ResourceLocation("appliedenergistics2:blocks/glass/quartz_glass_b");
        TEXTURE_C = new ResourceLocation("appliedenergistics2:blocks/glass/quartz_glass_c");
        TEXTURE_D = new ResourceLocation("appliedenergistics2:blocks/glass/quartz_glass_d");
        TEXTURES_FRAME = generateTexturesFrame();
    }
}
