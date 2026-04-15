// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import java.util.HashMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.networking.BlockCableBus;
import net.minecraftforge.common.property.IExtendedBlockState;
import appeng.api.util.AEColor;
import java.util.EnumMap;
import appeng.api.util.AECableType;
import java.util.Iterator;
import appeng.api.parts.IPartBakedModel;
import appeng.api.parts.IPartModel;
import java.util.Collection;
import net.minecraft.util.BlockRenderLayer;
import java.util.ArrayList;
import net.minecraftforge.client.MinecraftForgeClient;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CableBusBakedModel implements IBakedModel
{
    private static final Map<CableBusRenderState, List<BakedQuad>> CABLE_MODEL_CACHE;
    private final CableBuilder cableBuilder;
    private final FacadeBuilder facadeBuilder;
    private final Map<ResourceLocation, IBakedModel> partModels;
    private final TextureAtlasSprite particleTexture;
    private final TextureMap textureMap;
    
    CableBusBakedModel(final CableBuilder cableBuilder, final FacadeBuilder facadeBuilder, final Map<ResourceLocation, IBakedModel> partModels, final TextureAtlasSprite particleTexture) {
        this.textureMap = Minecraft.func_71410_x().func_147117_R();
        this.cableBuilder = cableBuilder;
        this.facadeBuilder = facadeBuilder;
        this.partModels = partModels;
        this.particleTexture = particleTexture;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final CableBusRenderState renderState = getRenderingState(state);
        if (renderState == null || side != null) {
            return Collections.emptyList();
        }
        final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (layer == BlockRenderLayer.CUTOUT) {
            final List<BakedQuad> cableModel = CableBusBakedModel.CABLE_MODEL_CACHE.computeIfAbsent(renderState, k -> {
                final List<BakedQuad> model2 = new ArrayList<BakedQuad>();
                this.addCableQuads(renderState, model2);
                return model2;
            });
            quads.addAll(cableModel);
            for (final EnumFacing facing : EnumFacing.values()) {
                final IPartModel partModel = renderState.getAttachments().get(facing);
                if (partModel != null) {
                    for (final ResourceLocation model : partModel.getModels()) {
                        final IBakedModel bakedModel = this.partModels.get(model);
                        if (bakedModel == null) {
                            throw new IllegalStateException("Trying to use an unregistered part model: " + model);
                        }
                        List<BakedQuad> partQuads;
                        if (bakedModel instanceof IPartBakedModel) {
                            partQuads = ((IPartBakedModel)bakedModel).getPartQuads(renderState.getPartFlags().get(facing), rand);
                        }
                        else {
                            partQuads = bakedModel.func_188616_a(state, (EnumFacing)null, rand);
                        }
                        final QuadRotator rotator = new QuadRotator();
                        partQuads = rotator.rotateQuads(partQuads, facing, EnumFacing.UP);
                        quads.addAll(partQuads);
                    }
                }
            }
        }
        this.facadeBuilder.buildFacadeQuads(layer, renderState, rand, quads, this.partModels::get);
        return quads;
    }
    
    private static boolean isStraightLine(final AECableType cableType, final EnumMap<EnumFacing, AECableType> sides) {
        final Iterator<Map.Entry<EnumFacing, AECableType>> it = sides.entrySet().iterator();
        if (!it.hasNext()) {
            return false;
        }
        final Map.Entry<EnumFacing, AECableType> nextConnection = it.next();
        final EnumFacing firstSide = nextConnection.getKey();
        final AECableType firstType = nextConnection.getValue();
        if (!it.hasNext()) {
            return false;
        }
        if (firstSide.func_176734_d() != it.next().getKey()) {
            return false;
        }
        if (it.hasNext()) {
            return false;
        }
        final AECableType secondType = sides.get(firstSide.func_176734_d());
        return firstType == secondType && cableType == firstType && cableType == secondType;
    }
    
    private void addCableQuads(final CableBusRenderState renderState, final List<BakedQuad> quadsOut) {
        final AECableType cableType = renderState.getCableType();
        if (cableType == AECableType.NONE) {
            return;
        }
        final AEColor cableColor = renderState.getCableColor();
        final EnumMap<EnumFacing, AECableType> connectionTypes = renderState.getConnectionTypes();
        final boolean noAttachments = !renderState.getAttachments().values().stream().anyMatch(IPartModel::requireCableConnection);
        if (noAttachments && isStraightLine(cableType, connectionTypes)) {
            final EnumFacing facing = connectionTypes.keySet().iterator().next();
            switch (cableType) {
                case GLASS: {
                    this.cableBuilder.addStraightGlassConnection(facing, cableColor, quadsOut);
                    break;
                }
                case COVERED: {
                    this.cableBuilder.addStraightCoveredConnection(facing, cableColor, quadsOut);
                    break;
                }
                case SMART: {
                    this.cableBuilder.addStraightSmartConnection(facing, cableColor, renderState.getChannelsOnSide().get(facing), quadsOut);
                    break;
                }
                case DENSE_COVERED: {
                    this.cableBuilder.addStraightDenseCoveredConnection(facing, cableColor, quadsOut);
                    break;
                }
                case DENSE_SMART: {
                    this.cableBuilder.addStraightDenseSmartConnection(facing, cableColor, renderState.getChannelsOnSide().get(facing), quadsOut);
                    break;
                }
            }
            return;
        }
        this.cableBuilder.addCableCore(renderState.getCoreType(), cableColor, quadsOut);
        final EnumMap<EnumFacing, Integer> attachmentConnections = renderState.getAttachmentConnections();
        for (final EnumFacing facing2 : attachmentConnections.keySet()) {
            final int distance = attachmentConnections.get(facing2);
            final int channels = renderState.getChannelsOnSide().get(facing2);
            switch (cableType) {
                case GLASS: {
                    this.cableBuilder.addConstrainedGlassConnection(facing2, cableColor, distance, quadsOut);
                    continue;
                }
                case COVERED: {
                    this.cableBuilder.addConstrainedCoveredConnection(facing2, cableColor, distance, quadsOut);
                    continue;
                }
                case SMART: {
                    this.cableBuilder.addConstrainedSmartConnection(facing2, cableColor, distance, channels, quadsOut);
                }
                case DENSE_COVERED:
                case DENSE_SMART: {
                    continue;
                }
            }
        }
        for (final Map.Entry<EnumFacing, AECableType> connection : connectionTypes.entrySet()) {
            final EnumFacing facing3 = connection.getKey();
            final AECableType connectionType = connection.getValue();
            final boolean cableBusAdjacent = renderState.getCableBusAdjacent().contains(facing3);
            final int channels2 = renderState.getChannelsOnSide().get(facing3);
            switch (cableType) {
                case GLASS: {
                    this.cableBuilder.addGlassConnection(facing3, cableColor, connectionType, cableBusAdjacent, quadsOut);
                    continue;
                }
                case COVERED: {
                    this.cableBuilder.addCoveredConnection(facing3, cableColor, connectionType, cableBusAdjacent, quadsOut);
                    continue;
                }
                case SMART: {
                    this.cableBuilder.addSmartConnection(facing3, cableColor, connectionType, cableBusAdjacent, channels2, quadsOut);
                    continue;
                }
                case DENSE_COVERED: {
                    this.cableBuilder.addDenseCoveredConnection(facing3, cableColor, connectionType, cableBusAdjacent, quadsOut);
                    continue;
                }
                case DENSE_SMART: {
                    this.cableBuilder.addDenseSmartConnection(facing3, cableColor, connectionType, cableBusAdjacent, channels2, quadsOut);
                    continue;
                }
            }
        }
    }
    
    public List<TextureAtlasSprite> getParticleTextures(final CableBusRenderState renderState) {
        final CableCoreType coreType = CableCoreType.fromCableType(renderState.getCableType());
        final AEColor cableColor = renderState.getCableColor();
        final List<TextureAtlasSprite> result = new ArrayList<TextureAtlasSprite>();
        if (coreType != null) {
            result.add(this.cableBuilder.getCoreTexture(coreType, cableColor));
        }
        for (final EnumFacing side : renderState.getAttachments().keySet()) {
            final IPartModel partModel = renderState.getAttachments().get(side);
            for (final ResourceLocation model : partModel.getModels()) {
                final IBakedModel bakedModel = this.partModels.get(model);
                if (bakedModel == null) {
                    throw new IllegalStateException("Trying to use an unregistered part model: " + model);
                }
                final TextureAtlasSprite particleTexture = bakedModel.func_177554_e();
                if (this.textureMap.func_174944_f() == particleTexture) {
                    continue;
                }
                result.add(particleTexture);
            }
        }
        return result;
    }
    
    private static CableBusRenderState getRenderingState(final IBlockState state) {
        if (state == null || !(state instanceof IExtendedBlockState)) {
            return null;
        }
        final IExtendedBlockState extendedBlockState = (IExtendedBlockState)state;
        return (CableBusRenderState)extendedBlockState.getValue((IUnlistedProperty)BlockCableBus.RENDER_STATE_PROPERTY);
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.particleTexture;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static {
        CABLE_MODEL_CACHE = new HashMap<CableBusRenderState, List<BakedQuad>>();
    }
}
