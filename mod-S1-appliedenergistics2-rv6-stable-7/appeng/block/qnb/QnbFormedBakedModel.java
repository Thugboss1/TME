// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Set;
import java.util.EnumSet;
import appeng.client.render.cablebus.CubeBuilder;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import appeng.api.AEApi;
import java.util.function.Function;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

class QnbFormedBakedModel implements IBakedModel
{
    private static final ResourceLocation TEXTURE_LINK;
    private static final ResourceLocation TEXTURE_RING;
    private static final ResourceLocation TEXTURE_RING_LIGHT;
    private static final ResourceLocation TEXTURE_RING_LIGHT_CORNER;
    private static final ResourceLocation TEXTURE_CABLE_GLASS;
    private static final ResourceLocation TEXTURE_COVERED_CABLE;
    private static final float DEFAULT_RENDER_MIN = 2.0f;
    private static final float DEFAULT_RENDER_MAX = 14.0f;
    private static final float CORNER_POWERED_RENDER_MIN = 3.9f;
    private static final float CORNER_POWERED_RENDER_MAX = 12.1f;
    private static final float CENTER_POWERED_RENDER_MIN = -0.01f;
    private static final float CENTER_POWERED_RENDER_MAX = 16.01f;
    private final VertexFormat vertexFormat;
    private final IBakedModel baseModel;
    private final Block linkBlock;
    private final TextureAtlasSprite linkTexture;
    private final TextureAtlasSprite ringTexture;
    private final TextureAtlasSprite glassCableTexture;
    private final TextureAtlasSprite coveredCableTexture;
    private final TextureAtlasSprite lightTexture;
    private final TextureAtlasSprite lightCornerTexture;
    
    public QnbFormedBakedModel(final VertexFormat vertexFormat, final IBakedModel baseModel, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        this.vertexFormat = vertexFormat;
        this.baseModel = baseModel;
        this.linkTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_LINK);
        this.ringTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_RING);
        this.glassCableTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_CABLE_GLASS);
        this.coveredCableTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_COVERED_CABLE);
        this.lightTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_RING_LIGHT);
        this.lightCornerTexture = bakedTextureGetter.apply(QnbFormedBakedModel.TEXTURE_RING_LIGHT_CORNER);
        this.linkBlock = AEApi.instance().definitions().blocks().quantumLink().maybeBlock().orElse(null);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (!(state instanceof IExtendedBlockState)) {
            return this.baseModel.func_188616_a(state, side, rand);
        }
        final IExtendedBlockState extendedBlockState = (IExtendedBlockState)state;
        final QnbFormedState formedState = (QnbFormedState)extendedBlockState.getValue((IUnlistedProperty)BlockQuantumBase.FORMED_STATE);
        return this.getQuads(formedState, state, side, rand);
    }
    
    private List<BakedQuad> getQuads(final QnbFormedState formedState, final IBlockState state, final EnumFacing side, final long rand) {
        final CubeBuilder builder = new CubeBuilder(this.vertexFormat);
        if (state.func_177230_c() == this.linkBlock) {
            final Set<EnumFacing> sides = formedState.getAdjacentQuantumBridges();
            this.renderCableAt(builder, 1.76f, this.glassCableTexture, 2.256f, sides);
            this.renderCableAt(builder, 3.008f, this.coveredCableTexture, 3.0f, sides);
            builder.setTexture(this.linkTexture);
            builder.addCube(2.0f, 2.0f, 2.0f, 14.0f, 14.0f, 14.0f);
        }
        else if (formedState.isCorner()) {
            this.renderCableAt(builder, 3.008f, this.coveredCableTexture, 0.8f, formedState.getAdjacentQuantumBridges());
            builder.setTexture(this.ringTexture);
            builder.addCube(2.0f, 2.0f, 2.0f, 14.0f, 14.0f, 14.0f);
            if (formedState.isPowered()) {
                builder.setTexture(this.lightCornerTexture);
                builder.setRenderFullBright(true);
                for (final EnumFacing facing : EnumFacing.values()) {
                    final float xOffset = Math.abs(facing.func_82601_c() * 0.01f);
                    final float yOffset = Math.abs(facing.func_96559_d() * 0.01f);
                    final float zOffset = Math.abs(facing.func_82599_e() * 0.01f);
                    builder.setDrawFaces(EnumSet.of(facing));
                    builder.addCube(2.0f - xOffset, 2.0f - yOffset, 2.0f - zOffset, 14.0f + xOffset, 14.0f + yOffset, 14.0f + zOffset);
                }
            }
        }
        else {
            builder.setTexture(this.ringTexture);
            builder.addCube(0.0f, 2.0f, 2.0f, 16.0f, 14.0f, 14.0f);
            builder.addCube(2.0f, 0.0f, 2.0f, 14.0f, 16.0f, 14.0f);
            builder.addCube(2.0f, 2.0f, 0.0f, 14.0f, 14.0f, 16.0f);
            if (formedState.isPowered()) {
                builder.setTexture(this.lightTexture);
                builder.setRenderFullBright(true);
                for (final EnumFacing facing : EnumFacing.values()) {
                    final float xOffset = Math.abs(facing.func_82601_c() * 0.01f);
                    final float yOffset = Math.abs(facing.func_96559_d() * 0.01f);
                    final float zOffset = Math.abs(facing.func_82599_e() * 0.01f);
                    builder.setDrawFaces(EnumSet.of(facing));
                    builder.addCube(-xOffset, -yOffset, -zOffset, 16.0f + xOffset, 16.0f + yOffset, 16.0f + zOffset);
                }
            }
        }
        return builder.getOutput();
    }
    
    private void renderCableAt(final CubeBuilder builder, final float thickness, final TextureAtlasSprite texture, final float pull, final Set<EnumFacing> connections) {
        builder.setTexture(texture);
        if (connections.contains(EnumFacing.WEST)) {
            builder.addCube(0.0f, 8.0f - thickness, 8.0f - thickness, 8.0f - thickness - pull, 8.0f + thickness, 8.0f + thickness);
        }
        if (connections.contains(EnumFacing.EAST)) {
            builder.addCube(8.0f + thickness + pull, 8.0f - thickness, 8.0f - thickness, 16.0f, 8.0f + thickness, 8.0f + thickness);
        }
        if (connections.contains(EnumFacing.NORTH)) {
            builder.addCube(8.0f - thickness, 8.0f - thickness, 0.0f, 8.0f + thickness, 8.0f + thickness, 8.0f - thickness - pull);
        }
        if (connections.contains(EnumFacing.SOUTH)) {
            builder.addCube(8.0f - thickness, 8.0f - thickness, 8.0f + thickness + pull, 8.0f + thickness, 8.0f + thickness, 16.0f);
        }
        if (connections.contains(EnumFacing.DOWN)) {
            builder.addCube(8.0f - thickness, 0.0f, 8.0f - thickness, 8.0f + thickness, 8.0f - thickness - pull, 8.0f + thickness);
        }
        if (connections.contains(EnumFacing.UP)) {
            builder.addCube(8.0f - thickness, 8.0f + thickness + pull, 8.0f - thickness, 8.0f + thickness, 16.0f, 8.0f + thickness);
        }
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.baseModel.func_188617_f();
    }
    
    public static List<ResourceLocation> getRequiredTextures() {
        return (List<ResourceLocation>)ImmutableList.of((Object)QnbFormedBakedModel.TEXTURE_LINK, (Object)QnbFormedBakedModel.TEXTURE_RING, (Object)QnbFormedBakedModel.TEXTURE_CABLE_GLASS, (Object)QnbFormedBakedModel.TEXTURE_COVERED_CABLE, (Object)QnbFormedBakedModel.TEXTURE_RING_LIGHT, (Object)QnbFormedBakedModel.TEXTURE_RING_LIGHT_CORNER);
    }
    
    static {
        TEXTURE_LINK = new ResourceLocation("appliedenergistics2", "blocks/quantum_link");
        TEXTURE_RING = new ResourceLocation("appliedenergistics2", "blocks/quantum_ring");
        TEXTURE_RING_LIGHT = new ResourceLocation("appliedenergistics2", "blocks/quantum_ring_light");
        TEXTURE_RING_LIGHT_CORNER = new ResourceLocation("appliedenergistics2", "blocks/quantum_ring_light_corner");
        TEXTURE_CABLE_GLASS = new ResourceLocation("appliedenergistics2", "parts/cable/glass/transparent");
        TEXTURE_COVERED_CABLE = new ResourceLocation("appliedenergistics2", "parts/cable/covered/transparent");
    }
}
