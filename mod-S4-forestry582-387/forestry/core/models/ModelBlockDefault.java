// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.entity.EntityLivingBase;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import forestry.api.core.IModelBaker;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import forestry.core.models.baker.ModelBaker;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.IModelBakerModel;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.Block;

@SideOnly(Side.CLIENT)
public abstract class ModelBlockDefault<B extends Block, K> implements IBakedModel
{
    @Nullable
    private ItemOverrideList overrideList;
    protected final Class<B> blockClass;
    @Nullable
    protected IModelBakerModel blockModel;
    @Nullable
    protected IModelBakerModel itemModel;
    
    protected ModelBlockDefault(final Class<B> blockClass) {
        this.blockClass = blockClass;
    }
    
    protected IBakedModel bakeModel(final IBlockState state, final K key, final B block) {
        final IModelBaker baker = new ModelBaker();
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState stateExtended = (IExtendedBlockState)state;
            final IBlockAccess world = (IBlockAccess)stateExtended.getValue((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS);
            final BlockPos blockPos = (BlockPos)stateExtended.getValue((IUnlistedProperty)UnlistedBlockPos.POS);
        }
        this.bakeBlock(block, key, baker, false);
        this.onCreateModel(this.blockModel = baker.bakeModel(false));
        return (IBakedModel)this.blockModel;
    }
    
    protected IBakedModel getModel(final IBlockState state) {
        Preconditions.checkArgument(this.blockClass.isInstance(state.func_177230_c()));
        final K worldKey = this.getWorldKey(state);
        final B block = this.blockClass.cast(state.func_177230_c());
        return this.bakeModel(state, worldKey, block);
    }
    
    protected IBakedModel bakeModel(final ItemStack stack, final World world, final K key) {
        final IModelBaker baker = new ModelBaker();
        final Block block = Block.func_149634_a(stack.func_77973_b());
        Preconditions.checkArgument(this.blockClass.isInstance(block));
        final B bBlock = this.blockClass.cast(block);
        this.bakeBlock(bBlock, key, baker, true);
        return (IBakedModel)(this.itemModel = baker.bakeModel(true));
    }
    
    protected IBakedModel getModel(final ItemStack stack, final World world) {
        return this.bakeModel(stack, world, this.getInventoryKey(stack));
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        Preconditions.checkNotNull((Object)state);
        final IBakedModel model = this.getModel(state);
        return model.func_188616_a(state, side, rand);
    }
    
    protected void onCreateModel(final IModelBakerModel model) {
        model.setAmbientOcclusion(true);
    }
    
    public boolean func_177555_b() {
        return (this.itemModel != null || this.blockModel != null) && ((this.blockModel == null) ? this.itemModel.func_177555_b() : this.blockModel.func_177555_b());
    }
    
    public boolean func_177556_c() {
        return this.itemModel != null && this.itemModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return (this.itemModel != null || this.blockModel != null) && ((this.blockModel == null) ? this.itemModel.func_188618_c() : this.blockModel.func_188618_c());
    }
    
    public TextureAtlasSprite func_177554_e() {
        if (this.blockModel != null) {
            return this.blockModel.func_177554_e();
        }
        return Minecraft.func_71410_x().func_147117_R().func_174944_f();
    }
    
    public ItemCameraTransforms func_177552_f() {
        if (this.itemModel == null) {
            return ItemCameraTransforms.field_178357_a;
        }
        return this.itemModel.func_177552_f();
    }
    
    protected ItemOverrideList createOverrides() {
        return new DefaultItemOverrideList();
    }
    
    public ItemOverrideList func_188617_f() {
        if (this.overrideList == null) {
            this.overrideList = this.createOverrides();
        }
        return this.overrideList;
    }
    
    protected abstract K getInventoryKey(final ItemStack p0);
    
    protected abstract K getWorldKey(final IBlockState p0);
    
    protected abstract void bakeBlock(final B p0, final K p1, final IModelBaker p2, final boolean p3);
    
    private class DefaultItemOverrideList extends ItemOverrideList
    {
        public DefaultItemOverrideList() {
            super((List)Collections.emptyList());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable World world, @Nullable final EntityLivingBase entity) {
            if (world == null) {
                world = (World)Minecraft.func_71410_x().field_71441_e;
            }
            return ModelBlockDefault.this.getModel(stack, world);
        }
    }
}
