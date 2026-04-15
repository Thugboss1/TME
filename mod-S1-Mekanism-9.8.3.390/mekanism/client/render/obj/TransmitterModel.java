// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.obj;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.HashSet;
import org.apache.commons.lang3.tuple.Pair;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import com.google.common.collect.UnmodifiableIterator;
import mekanism.common.config.MekanismConfig;
import java.util.Objects;
import mekanism.common.block.property.PropertyConnection;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.property.IExtendedBlockState;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import java.util.HashMap;
import javax.vecmath.Matrix4f;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Set;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;

public class TransmitterModel extends OBJBakedModelBase
{
    public static Map<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private static Set<TransmitterModel> modelInstances;
    private static TextureAtlasSprite[] transporter_center;
    private static TextureAtlasSprite[] transporter_center_color;
    private static TextureAtlasSprite[] transporter_side;
    private static TextureAtlasSprite[] transporter_side_color;
    private Map<Integer, List<BakedQuad>> modelCache;
    private TransmitterModel itemCache;
    private IBlockState tempState;
    private ItemStack tempStack;
    private TextureAtlasSprite particle;
    private TransmitterOverride override;
    
    public TransmitterModel(final IBakedModel base, final OBJModel model, final IModelState state, final VertexFormat format, final ImmutableMap<String, TextureAtlasSprite> textures, final Map<ItemCameraTransforms.TransformType, Matrix4f> transform) {
        super(base, model, state, format, textures, transform);
        this.modelCache = new HashMap<Integer, List<BakedQuad>>();
        this.override = new TransmitterOverride();
        this.particle = (TextureAtlasSprite)this.textureMap.getOrDefault((Object)"None_Center", this.textureMap.getOrDefault((Object)"CentreMaterial", (Object)this.tempSprite));
        TransmitterModel.modelInstances.add(this);
    }
    
    private static TRSRTransformation get(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        return new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null);
    }
    
    public static void registerIcons(final TextureMap map) {
        TransmitterModel.transporter_center[0] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/LogisticalTransporterGlass"));
        TransmitterModel.transporter_center_color[0] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/LogisticalTransporterGlassColored"));
        TransmitterModel.transporter_side[0] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/LogisticalTransporterVerticalGlass"));
        TransmitterModel.transporter_side_color[0] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/LogisticalTransporterVerticalGlassColored"));
        TransmitterModel.transporter_center[1] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/opaque/LogisticalTransporterGlass"));
        TransmitterModel.transporter_center_color[1] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/opaque/LogisticalTransporterGlassColored"));
        TransmitterModel.transporter_side[1] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/opaque/LogisticalTransporterVerticalGlass"));
        TransmitterModel.transporter_side_color[1] = map.func_174942_a(new ResourceLocation("mekanism", "blocks/models/multipart/opaque/LogisticalTransporterVerticalGlassColored"));
    }
    
    public static void clearCache() {
        for (final TransmitterModel model : TransmitterModel.modelInstances) {
            model.modelCache.clear();
            model.itemCache = null;
        }
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.override;
    }
    
    @Nonnull
    @Override
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side != null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        if (state != null && this.tempState == null) {
            final IExtendedBlockState extended = (IExtendedBlockState)state;
            final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
            final PropertyColor colorProp = (PropertyColor)extended.getValue((IUnlistedProperty)PropertyColor.INSTANCE);
            int color = -1;
            if (colorProp != null && colorProp.color != null) {
                color = colorProp.color.ordinal();
            }
            final OBJModel.OBJState obj = (OBJModel.OBJState)extended.getValue((IUnlistedProperty)OBJModel.OBJProperty.INSTANCE);
            if (layer != BlockRenderLayer.TRANSLUCENT) {
                color = -1;
            }
            try {
                final int hash = Objects.hash(layer.ordinal(), color, PropertyConnection.INSTANCE.valueToString((PropertyConnection)extended.getValue((IUnlistedProperty)PropertyConnection.INSTANCE)));
                if (obj.getVisibilityMap().containsKey("OBJModel.Group.All.Key") || obj.getVisibilityMap().containsKey("OBJModel.Group.All.Except.Key")) {
                    this.updateStateVisibilityMap(obj);
                }
                if (!this.modelCache.containsKey(hash)) {
                    final TransmitterModel model = new TransmitterModel(this.baseModel, this.getModel(), (IModelState)obj, this.vertexFormat, this.textureMap, this.transformationMap);
                    model.tempState = state;
                    this.modelCache.put(hash, model.func_188616_a(state, side, rand));
                }
                return this.modelCache.get(hash);
            }
            catch (final Exception ex) {}
        }
        return super.func_188616_a(state, side, rand);
    }
    
    public float[] getOverrideColor(final OBJModel.Face f, final String groupName) {
        if (this.tempState != null) {
            final PropertyColor prop = (PropertyColor)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyColor.INSTANCE);
            if (MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT && prop != null && prop.color != null) {
                return new float[] { prop.color.getColor(0), prop.color.getColor(1), prop.color.getColor(2), 1.0f };
            }
        }
        return null;
    }
    
    @Nonnull
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.particle;
    }
    
    public TextureAtlasSprite getOverrideTexture(final OBJModel.Face f, final String groupName) {
        if (this.tempState != null) {
            final EnumFacing side = EnumFacing.func_176737_a(f.getNormal().x, f.getNormal().y, f.getNormal().z);
            final PropertyColor prop = (PropertyColor)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyColor.INSTANCE);
            final PropertyConnection connection = (PropertyConnection)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyConnection.INSTANCE);
            final boolean sideIconOverride = connection != null && this.getIconStatus(side, connection) > 0;
            if (MinecraftForgeClient.getRenderLayer() == BlockRenderLayer.TRANSLUCENT) {
                final int opaqueVal = MekanismConfig.current().client.opaqueTransmitters.val() ? 1 : 0;
                if (prop != null && prop.color != null) {
                    return (!sideIconOverride && f.getMaterialName().contains("Center")) ? TransmitterModel.transporter_center_color[opaqueVal] : TransmitterModel.transporter_side_color[opaqueVal];
                }
                return (!sideIconOverride && f.getMaterialName().contains("Center")) ? TransmitterModel.transporter_center[opaqueVal] : TransmitterModel.transporter_side[opaqueVal];
            }
            else if (groupName.endsWith("NONE") && sideIconOverride) {
                for (final String s : this.getModel().getMatLib().getMaterialNames()) {
                    if (s.contains("Texture.Name")) {
                        continue;
                    }
                    if (!s.contains("Center") && !s.contains("Centre") && MekanismConfig.current().client.opaqueTransmitters.val() == s.contains("Opaque")) {
                        return (TextureAtlasSprite)this.textureMap.get((Object)s);
                    }
                }
            }
            else if (MekanismConfig.current().client.opaqueTransmitters.val()) {
                return (TextureAtlasSprite)this.textureMap.get((Object)(f.getMaterialName() + "_Opaque"));
            }
        }
        return null;
    }
    
    public boolean shouldRotate(final OBJModel.Face f, final String groupName) {
        if (this.tempState != null) {
            final EnumFacing side = EnumFacing.func_176737_a(f.getNormal().x, f.getNormal().y, f.getNormal().z);
            final PropertyConnection connection = (PropertyConnection)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyConnection.INSTANCE);
            return connection != null && groupName.endsWith("NONE") && this.getIconStatus(side, connection) == 2;
        }
        return false;
    }
    
    public byte getIconStatus(final EnumFacing side, final PropertyConnection connection) {
        final TileEntitySidedPipe.ConnectionType type = TileEntitySidedPipe.getConnectionType(side, connection.connectionByte, connection.transmitterConnections, connection.connectionTypes);
        if (type == TileEntitySidedPipe.ConnectionType.NONE) {
            if (connection.renderCenter) {
                return 0;
            }
            if (connection.connectionByte == 3 && side != EnumFacing.DOWN && side != EnumFacing.UP) {
                return 1;
            }
            if (connection.connectionByte == 12 && (side == EnumFacing.DOWN || side == EnumFacing.UP)) {
                return 1;
            }
            if (connection.connectionByte == 12 && (side == EnumFacing.EAST || side == EnumFacing.WEST)) {
                return 2;
            }
            if (connection.connectionByte == 48 && side != EnumFacing.EAST && side != EnumFacing.WEST) {
                return 2;
            }
        }
        return 0;
    }
    
    @Nonnull
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)TransmitterModel.transforms.get(cameraTransformType).getMatrix());
    }
    
    static {
        TransmitterModel.transforms = (Map<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder().put((Object)ItemCameraTransforms.TransformType.GUI, (Object)get(0.0f, 0.0f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 45.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 225.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.25f)).put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.NONE, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f)).build();
        TransmitterModel.modelInstances = new HashSet<TransmitterModel>();
        TransmitterModel.transporter_center = new TextureAtlasSprite[2];
        TransmitterModel.transporter_center_color = new TextureAtlasSprite[2];
        TransmitterModel.transporter_side = new TextureAtlasSprite[2];
        TransmitterModel.transporter_side_color = new TextureAtlasSprite[2];
    }
    
    private class TransmitterOverride extends ItemOverrideList
    {
        public TransmitterOverride() {
            super((List)new ArrayList());
        }
        
        @Nonnull
        public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            if (TransmitterModel.this.itemCache == null) {
                final List<String> visible = new ArrayList<String>();
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    visible.add(side.func_176610_l() + ((side.func_176740_k() == EnumFacing.Axis.Y) ? "NORMAL" : "NONE"));
                }
                TransmitterModel.this.itemCache = new TransmitterModel(TransmitterModel.this.baseModel, TransmitterModel.this.getModel(), (IModelState)new OBJModel.OBJState((List)visible, true), TransmitterModel.this.vertexFormat, TransmitterModel.this.textureMap, TransmitterModel.this.transformationMap);
                TransmitterModel.this.itemCache.tempStack = stack;
            }
            return (IBakedModel)TransmitterModel.this.itemCache;
        }
    }
}
