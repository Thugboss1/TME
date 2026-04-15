// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.models;

import forestry.core.models.baker.ModelBakerFace;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.ModelRotation;
import forestry.api.core.IModelBakerModel;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.models.ModelManager;
import java.util.ArrayList;
import net.minecraft.block.Block;
import forestry.core.models.baker.ModelBakerModel;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelBaker;

@SideOnly(Side.CLIENT)
public class AABBModelBaker implements IModelBaker
{
    protected final FaceBakery faceBakery;
    private final List<BoundModelBakerFace> faces;
    private final List<Pair<IBlockState, IBakedModel>> bakedModels;
    private final List<Pair<IBlockState, IBakedModel>> bakedModelsPost;
    protected AxisAlignedBB modelBounds;
    protected final ModelBakerModel currentModel;
    protected int colorIndex;
    
    public AABBModelBaker() {
        this(Block.field_185505_j);
    }
    
    public AABBModelBaker(final AxisAlignedBB modelBounds) {
        this.faceBakery = new FaceBakery();
        this.faces = new ArrayList<BoundModelBakerFace>();
        this.bakedModels = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.bakedModelsPost = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.currentModel = new ModelBakerModel(ModelManager.getInstance().getDefaultBlockState());
        this.colorIndex = -1;
        this.modelBounds = modelBounds;
    }
    
    public void setModelBounds(final AxisAlignedBB modelBounds) {
        this.modelBounds = modelBounds;
    }
    
    public void setColorIndex(final int colorIndex) {
        this.colorIndex = colorIndex;
    }
    
    public void addModel(final TextureAtlasSprite[] textures, final int colorIndex) {
        this.setColorIndex(colorIndex);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            this.addFace(facing, textures[facing.ordinal()]);
        }
    }
    
    public void addModel(final TextureAtlasSprite texture, final int colorIndex) {
        this.addModel(new TextureAtlasSprite[] { texture, texture, texture, texture, texture, texture }, colorIndex);
    }
    
    public void addBlockModel(@Nullable final BlockPos pos, final TextureAtlasSprite[] sprites, final int colorIndex) {
        this.setColorIndex(colorIndex);
        if (pos != null) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            final IBlockState blockState = world.func_180495_p(pos);
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (blockState.func_185894_c((IBlockAccess)world, pos, facing)) {
                    this.addFace(facing, sprites[facing.ordinal()]);
                }
            }
        }
        else {
            for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                this.addFace(facing2, sprites[facing2.ordinal()]);
            }
        }
    }
    
    public void addBlockModel(@Nullable final BlockPos pos, final TextureAtlasSprite sprite, final int colorIndex) {
        this.addBlockModel(pos, new TextureAtlasSprite[] { sprite, sprite, sprite, sprite, sprite, sprite }, colorIndex);
    }
    
    public void addBakedModel(@Nullable final IBlockState state, final IBakedModel model) {
        if (model != null) {
            this.bakedModels.add((Pair<IBlockState, IBakedModel>)Pair.of((Object)state, (Object)model));
        }
    }
    
    public void addBakedModelPost(@Nullable final IBlockState state, final IBakedModel model) {
        this.bakedModelsPost.add((Pair<IBlockState, IBakedModel>)Pair.of((Object)state, (Object)model));
    }
    
    protected float[] getFaceUvs(final EnumFacing face, final Vector3f to, final Vector3f from) {
        float minU = 0.0f;
        float minV = 0.0f;
        float maxU = 0.0f;
        float maxV = 0.0f;
        switch (face) {
            case SOUTH:
            case NORTH: {
                minU = from.x;
                minV = from.y;
                maxU = to.x;
                maxV = to.y;
                break;
            }
            case WEST:
            case EAST: {
                minU = from.z;
                minV = from.y;
                maxU = to.z;
                maxV = to.y;
                break;
            }
            case UP:
            case DOWN: {
                minU = from.x;
                minV = from.z;
                maxU = to.x;
                maxV = to.z;
                break;
            }
            default: {
                minU = 0.0f;
                minV = 0.0f;
                maxU = 16.0f;
                maxV = 16.0f;
                break;
            }
        }
        if (minU < 0.0f || maxU > 16.0f) {
            minU = 0.0f;
            maxU = 16.0f;
        }
        if (minV < 0.0f || maxV > 16.0f) {
            minV = 0.0f;
            maxV = 16.0f;
        }
        minU = 16.0f - minU;
        minV = 16.0f - minV;
        maxU = 16.0f - maxU;
        maxV = 16.0f - maxV;
        return new float[] { minU, minV, maxU, maxV };
    }
    
    public void addFace(final EnumFacing facing, final TextureAtlasSprite sprite) {
        if (sprite == null) {
            return;
        }
        this.faces.add(new BoundModelBakerFace(facing, this.colorIndex, sprite, this.modelBounds));
    }
    
    public IModelBakerModel bakeModel(final boolean flip) {
        ModelRotation mr = ModelRotation.X0_Y0;
        if (flip) {
            mr = ModelRotation.X0_Y180;
        }
        for (final Pair<IBlockState, IBakedModel> bakedModel : this.bakedModels) {
            this.currentModel.addModelQuads((Pair)bakedModel);
        }
        for (final Pair<IBlockState, IBakedModel> bakedModel : this.bakedModelsPost) {
            this.currentModel.addModelQuadsPost((Pair)bakedModel);
        }
        for (final BoundModelBakerFace face : this.faces) {
            final AxisAlignedBB modelBounds = face.modelBounds;
            final Vector3f from = new Vector3f((float)modelBounds.field_72340_a * 16.0f, (float)modelBounds.field_72338_b * 16.0f, (float)modelBounds.field_72339_c * 16.0f);
            final Vector3f to = new Vector3f((float)modelBounds.field_72336_d * 16.0f, (float)modelBounds.field_72337_e * 16.0f, (float)modelBounds.field_72334_f * 16.0f);
            final EnumFacing myFace = face.face;
            final float[] uvs = this.getFaceUvs(myFace, to, from);
            final BlockFaceUV uv = new BlockFaceUV(uvs, 0);
            final BlockPartFace bpf = new BlockPartFace(myFace, face.colorIndex, "", uv);
            final BakedQuad bf = this.faceBakery.func_178414_a(from, to, bpf, face.spite, myFace, mr, (BlockPartRotation)null, true, true);
            this.currentModel.addQuad(myFace, bf);
        }
        return (IModelBakerModel)this.currentModel;
    }
    
    public void setModelState(@Nullable final IModelState modelState) {
        this.currentModel.setModelState(modelState);
    }
    
    public void setParticleSprite(final TextureAtlasSprite particleSprite) {
        this.currentModel.setParticleSprite(particleSprite);
    }
    
    private static class BoundModelBakerFace extends ModelBakerFace
    {
        protected final AxisAlignedBB modelBounds;
        
        public BoundModelBakerFace(final EnumFacing face, final int colorIndex, final TextureAtlasSprite sprite, final AxisAlignedBB modelBounds) {
            super(face, colorIndex, sprite);
            this.modelBounds = modelBounds;
        }
    }
}
