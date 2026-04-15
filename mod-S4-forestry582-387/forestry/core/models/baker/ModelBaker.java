// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models.baker;

import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.ModelRotation;
import forestry.api.core.IModelBakerModel;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.core.models.ModelManager;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelBaker;

@SideOnly(Side.CLIENT)
public final class ModelBaker implements IModelBaker
{
    private static final float[] UVS;
    private static final FaceBakery FACE_BAKERY;
    private static final Vector3f POS_FROM;
    private static final Vector3f POS_TO;
    private final List<ModelBakerFace> faces;
    private final List<Pair<IBlockState, IBakedModel>> bakedModels;
    private final List<Pair<IBlockState, IBakedModel>> bakedModelsPost;
    protected final ModelBakerModel currentModel;
    protected int colorIndex;
    
    public ModelBaker() {
        this.faces = new ArrayList<ModelBakerFace>();
        this.bakedModels = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.bakedModelsPost = new ArrayList<Pair<IBlockState, IBakedModel>>();
        this.currentModel = new ModelBakerModel(ModelManager.getInstance().getDefaultBlockState());
        this.colorIndex = -1;
    }
    
    @Override
    public void setColorIndex(final int colorIndex) {
        this.colorIndex = colorIndex;
    }
    
    @Override
    public void addModel(final TextureAtlasSprite[] textures, final int colorIndex) {
        this.setColorIndex(colorIndex);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            this.addFace(facing, textures[facing.ordinal()]);
        }
    }
    
    @Override
    public void addModel(final TextureAtlasSprite texture, final int colorIndex) {
        this.addModel(new TextureAtlasSprite[] { texture, texture, texture, texture, texture, texture }, colorIndex);
    }
    
    @Override
    public void addBlockModel(@Nullable final BlockPos pos, final TextureAtlasSprite[] textures, final int colorIndex) {
        this.setColorIndex(colorIndex);
        if (pos != null) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            final IBlockState state = world.func_180495_p(pos);
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (state.func_185894_c((IBlockAccess)world, pos, facing)) {
                    this.addFace(facing, textures[facing.ordinal()]);
                }
            }
        }
        else {
            for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                this.addFace(facing2, textures[facing2.ordinal()]);
            }
        }
    }
    
    @Override
    public void addBlockModel(@Nullable final BlockPos pos, final TextureAtlasSprite texture, final int colorIndex) {
        this.addBlockModel(pos, new TextureAtlasSprite[] { texture, texture, texture, texture, texture, texture }, colorIndex);
    }
    
    @Override
    public void addBakedModel(@Nullable final IBlockState state, final IBakedModel model) {
        this.bakedModels.add((Pair<IBlockState, IBakedModel>)Pair.of((Object)state, (Object)model));
    }
    
    @Override
    public void addBakedModelPost(@Nullable final IBlockState state, final IBakedModel model) {
        this.bakedModelsPost.add((Pair<IBlockState, IBakedModel>)Pair.of((Object)state, (Object)model));
    }
    
    @Override
    public void addFace(final EnumFacing facing, final TextureAtlasSprite sprite) {
        if (sprite != Minecraft.func_71410_x().func_147117_R().field_94249_f) {
            this.faces.add(new ModelBakerFace(facing, this.colorIndex, sprite));
        }
    }
    
    @Override
    public IModelBakerModel bakeModel(final boolean flip) {
        ModelRotation modelRotation = ModelRotation.X0_Y0;
        if (flip) {
            modelRotation = ModelRotation.X0_Y180;
        }
        for (final Pair<IBlockState, IBakedModel> bakedModel : this.bakedModels) {
            this.currentModel.addModelQuads(bakedModel);
        }
        for (final Pair<IBlockState, IBakedModel> bakedModel : this.bakedModelsPost) {
            this.currentModel.addModelQuadsPost(bakedModel);
        }
        for (final ModelBakerFace face : this.faces) {
            final EnumFacing facing = face.face;
            final BlockFaceUV uvFace = new BlockFaceUV(ModelBaker.UVS, 0);
            final BlockPartFace partFace = new BlockPartFace(facing, face.colorIndex, "", uvFace);
            final BakedQuad quad = ModelBaker.FACE_BAKERY.func_178414_a(ModelBaker.POS_FROM, ModelBaker.POS_TO, partFace, face.spite, facing, modelRotation, (BlockPartRotation)null, true, true);
            this.currentModel.addQuad(facing, quad);
        }
        return this.currentModel;
    }
    
    @Override
    public void setModelState(@Nullable final IModelState modelState) {
        this.currentModel.setModelState(modelState);
    }
    
    @Override
    public void setParticleSprite(final TextureAtlasSprite particleSprite) {
        this.currentModel.setParticleSprite(particleSprite);
    }
    
    static {
        UVS = new float[] { 0.0f, 0.0f, 16.0f, 16.0f, 0.0f, 0.0f, 16.0f, 16.0f };
        FACE_BAKERY = new FaceBakery();
        POS_FROM = new Vector3f(0.0f, 0.0f, 0.0f);
        POS_TO = new Vector3f(16.0f, 16.0f, 16.0f);
    }
}
