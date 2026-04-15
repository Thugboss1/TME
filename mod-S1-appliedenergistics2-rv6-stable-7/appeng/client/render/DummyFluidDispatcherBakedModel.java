// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraftforge.client.model.ItemLayerModel;
import java.util.Optional;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import appeng.fluids.items.FluidDummyItem;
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
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class DummyFluidDispatcherBakedModel extends DelegateBakedModel
{
    private final VertexFormat format;
    private final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter;
    
    public DummyFluidDispatcherBakedModel(final IBakedModel baseModel, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        super(baseModel);
        this.format = format;
        this.bakedTextureGetter = bakedTextureGetter;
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
                if (!(stack.func_77973_b() instanceof FluidDummyItem)) {
                    return originalModel;
                }
                final FluidDummyItem itemFacade = (FluidDummyItem)stack.func_77973_b();
                FluidStack fluidStack = itemFacade.getFluidStack(stack);
                if (fluidStack == null) {
                    fluidStack = new FluidStack(FluidRegistry.WATER, 1000);
                }
                final TextureAtlasSprite sprite = DummyFluidDispatcherBakedModel.this.bakedTextureGetter.apply(fluidStack.getFluid().getStill(fluidStack));
                if (sprite == null) {
                    return (IBakedModel)new DummyFluidBakedModel((ImmutableList<BakedQuad>)ImmutableList.of());
                }
                return (IBakedModel)new DummyFluidBakedModel((ImmutableList<BakedQuad>)ItemLayerModel.getQuadsForSprite(0, sprite, DummyFluidDispatcherBakedModel.this.format, (Optional)Optional.empty()));
            }
        };
    }
}
