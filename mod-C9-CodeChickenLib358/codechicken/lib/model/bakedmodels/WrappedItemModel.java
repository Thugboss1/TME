// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.util.registry.IRegistry;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.model.ModelRegistryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.function.Supplier;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.IBakedModel;

public abstract class WrappedItemModel implements IBakedModel
{
    protected IBakedModel wrapped;
    @Nullable
    protected EntityLivingBase entity;
    @Nullable
    protected World world;
    private ItemOverrideList overrideList;
    
    public WrappedItemModel(final Supplier<ModelResourceLocation> wrappedModel) {
        this.overrideList = new ItemOverrideList() {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                WrappedItemModel.this.entity = entity;
                WrappedItemModel.this.world = ((world == null) ? ((entity == null) ? null : entity.field_70170_p) : null);
                return originalModel;
            }
        };
        ModelRegistryHelper.registerPreBakeCallback(modelRegistry -> this.wrapped = (IBakedModel)modelRegistry.func_82594_a(wrappedModel.get()));
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return new ArrayList<BakedQuad>();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return null;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    protected void renderWrapped(final ItemStack stack) {
        final IBakedModel model = this.wrapped.func_188617_f().handleItemState(this.wrapped, stack, this.world, this.entity);
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        renderItem.func_191961_a(model, stack);
    }
}
