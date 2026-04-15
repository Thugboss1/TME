// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.model.IModel;

public class SimpleRetexturedModel extends BlankModel
{
    public final IModel model;
    @Nullable
    public IBakedModel bakedModel;
    
    public SimpleRetexturedModel(final IModel model) {
        this.model = model;
    }
    
    @Override
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.getModel().func_188616_a(state, side, rand);
    }
    
    @Override
    protected ItemOverrideList createOverrides() {
        return new RetexturedOverrideList(this.model.bake(this.model.getDefaultState(), DefaultVertexFormats.field_176599_b, (Function)DefaultTextureGetter.INSTANCE));
    }
    
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.getModel().func_177554_e();
    }
    
    private IBakedModel getModel() {
        if (this.bakedModel == null) {
            return this.bakedModel = this.model.bake(this.model.getDefaultState(), DefaultVertexFormats.field_176600_a, (Function)DefaultTextureGetter.INSTANCE);
        }
        return this.bakedModel;
    }
    
    private static class RetexturedOverrideList extends ItemOverrideList
    {
        public final IBakedModel bakedModel;
        
        public RetexturedOverrideList(final IBakedModel bakedModel) {
            super((List)Collections.emptyList());
            this.bakedModel = bakedModel;
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
            return this.bakedModel;
        }
    }
}
