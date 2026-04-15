// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import java.util.Objects;
import appeng.items.parts.ItemFacade;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import appeng.client.render.cablebus.FacadeBuilder;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class FacadeDispatcherBakedModel extends DelegateBakedModel
{
    private final VertexFormat format;
    private final FacadeBuilder facadeBuilder;
    private final Int2ObjectMap<FacadeBakedItemModel> cache;
    
    public FacadeDispatcherBakedModel(final IBakedModel baseModel, final VertexFormat format, final FacadeBuilder facadeBuilder) {
        super(baseModel);
        this.cache = (Int2ObjectMap<FacadeBakedItemModel>)new Int2ObjectArrayMap();
        this.format = format;
        this.facadeBuilder = facadeBuilder;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return Collections.emptyList();
    }
    
    public boolean func_177556_c() {
        return this.getBaseModel().func_177556_c();
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public ItemOverrideList func_188617_f() {
        return new ItemOverrideList(Collections.emptyList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                if (!(stack.func_77973_b() instanceof ItemFacade)) {
                    return originalModel;
                }
                final ItemFacade itemFacade = (ItemFacade)stack.func_77973_b();
                final ItemStack textureItem = itemFacade.getTextureItem(stack);
                final int hash = Objects.hash(textureItem.func_77973_b().getRegistryName(), textureItem.func_77960_j(), textureItem.func_77978_p());
                FacadeBakedItemModel model = (FacadeBakedItemModel)FacadeDispatcherBakedModel.this.cache.get(hash);
                if (model == null) {
                    model = new FacadeBakedItemModel(FacadeDispatcherBakedModel.this.getBaseModel(), textureItem, FacadeDispatcherBakedModel.this.facadeBuilder);
                    FacadeDispatcherBakedModel.this.cache.put(hash, (Object)model);
                }
                return (IBakedModel)model;
            }
        };
    }
}
