// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.paint;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Iterator;
import appeng.helpers.Splotch;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.client.render.cablebus.CubeBuilder;
import java.util.ArrayList;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.function.Function;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

class PaintBakedModel implements IBakedModel
{
    private static final ResourceLocation TEXTURE_PAINT1;
    private static final ResourceLocation TEXTURE_PAINT2;
    private static final ResourceLocation TEXTURE_PAINT3;
    private final VertexFormat vertexFormat;
    private final TextureAtlasSprite[] textures;
    
    PaintBakedModel(final VertexFormat vertexFormat, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        this.vertexFormat = vertexFormat;
        this.textures = new TextureAtlasSprite[] { bakedTextureGetter.apply(PaintBakedModel.TEXTURE_PAINT1), bakedTextureGetter.apply(PaintBakedModel.TEXTURE_PAINT2), bakedTextureGetter.apply(PaintBakedModel.TEXTURE_PAINT3) };
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side != null) {
            return Collections.emptyList();
        }
        if (!(state instanceof IExtendedBlockState)) {
            final List<BakedQuad> quads = new ArrayList<BakedQuad>(1);
            final CubeBuilder builder = new CubeBuilder(this.vertexFormat, quads);
            builder.setTexture(this.textures[0]);
            builder.addCube(0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f);
            return quads;
        }
        final IExtendedBlockState extendedBlockState = (IExtendedBlockState)state;
        final PaintSplotches splotchesState = (PaintSplotches)extendedBlockState.getValue((IUnlistedProperty)BlockPaint.SPLOTCHES);
        if (splotchesState == null) {
            return Collections.emptyList();
        }
        final List<Splotch> splotches = splotchesState.getSplotches();
        final CubeBuilder builder2 = new CubeBuilder(this.vertexFormat);
        float offsetConstant = 0.001f;
        for (final Splotch s : splotches) {
            if (s.isLumen()) {
                builder2.setColorRGB(s.getColor().whiteVariant);
                builder2.setRenderFullBright(true);
            }
            else {
                builder2.setColorRGB(s.getColor().mediumVariant);
                builder2.setRenderFullBright(false);
            }
            float offset = offsetConstant;
            offsetConstant += 0.001f;
            final float buffer = 0.1f;
            float pos_x = s.x();
            float pos_y = s.y();
            pos_x = Math.max(0.1f, Math.min(0.9f, pos_x));
            pos_y = Math.max(0.1f, Math.min(0.9f, pos_y));
            final TextureAtlasSprite ico = this.textures[s.getSeed() % this.textures.length];
            builder2.setTexture(ico);
            builder2.setCustomUv(s.getSide().func_176734_d(), 0.0f, 0.0f, 16.0f, 16.0f);
            switch (s.getSide()) {
                case UP: {
                    offset = 1.0f - offset;
                    builder2.addQuad(EnumFacing.DOWN, pos_x - 0.1f, offset, pos_y - 0.1f, pos_x + 0.1f, offset, pos_y + 0.1f);
                    continue;
                }
                case DOWN: {
                    builder2.addQuad(EnumFacing.UP, pos_x - 0.1f, offset, pos_y - 0.1f, pos_x + 0.1f, offset, pos_y + 0.1f);
                    continue;
                }
                case EAST: {
                    offset = 1.0f - offset;
                    builder2.addQuad(EnumFacing.WEST, offset, pos_x - 0.1f, pos_y - 0.1f, offset, pos_x + 0.1f, pos_y + 0.1f);
                    continue;
                }
                case WEST: {
                    builder2.addQuad(EnumFacing.EAST, offset, pos_x - 0.1f, pos_y - 0.1f, offset, pos_x + 0.1f, pos_y + 0.1f);
                    continue;
                }
                case SOUTH: {
                    offset = 1.0f - offset;
                    builder2.addQuad(EnumFacing.NORTH, pos_x - 0.1f, pos_y - 0.1f, offset, pos_x + 0.1f, pos_y + 0.1f, offset);
                    continue;
                }
                case NORTH: {
                    builder2.addQuad(EnumFacing.SOUTH, pos_x - 0.1f, pos_y - 0.1f, offset, pos_x + 0.1f, pos_y + 0.1f, offset);
                    continue;
                }
            }
        }
        return builder2.getOutput();
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.textures[0];
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static List<ResourceLocation> getRequiredTextures() {
        return (List<ResourceLocation>)ImmutableList.of((Object)PaintBakedModel.TEXTURE_PAINT1, (Object)PaintBakedModel.TEXTURE_PAINT2, (Object)PaintBakedModel.TEXTURE_PAINT3);
    }
    
    static {
        TEXTURE_PAINT1 = new ResourceLocation("appliedenergistics2", "blocks/paint1");
        TEXTURE_PAINT2 = new ResourceLocation("appliedenergistics2", "blocks/paint2");
        TEXTURE_PAINT3 = new ResourceLocation("appliedenergistics2", "blocks/paint3");
    }
}
