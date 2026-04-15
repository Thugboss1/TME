// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.client.Minecraft;
import appeng.items.misc.ItemEncodedPattern;
import org.lwjgl.input.Keyboard;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.IBakedModel;

class ItemEncodedPatternBakedModel implements IBakedModel
{
    private final IBakedModel baseModel;
    private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private final CustomOverrideList overrides;
    
    ItemEncodedPatternBakedModel(final IBakedModel baseModel, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
        this.baseModel = baseModel;
        this.transforms = transforms;
        this.overrides = new CustomOverrideList();
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.baseModel.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.baseModel.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    @Deprecated
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrides;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        if (this.baseModel instanceof IBakedModel) {
            return (Pair<? extends IBakedModel, Matrix4f>)this.baseModel.handlePerspective(cameraTransformType);
        }
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, cameraTransformType);
    }
    
    private class ShiftHoldingModelWrapper implements IBakedModel
    {
        private final IBakedModel outputModel;
        
        private ShiftHoldingModelWrapper(final IBakedModel outputModel) {
            this.outputModel = outputModel;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            IBakedModel selectedModel;
            if (cameraTransformType == ItemCameraTransforms.TransformType.GUI) {
                selectedModel = this.outputModel;
            }
            else {
                selectedModel = ItemEncodedPatternBakedModel.this.baseModel;
            }
            if (selectedModel.func_177556_c() != ItemEncodedPatternBakedModel.this.baseModel.func_177556_c()) {
                GlStateManager.func_179145_e();
            }
            if (selectedModel instanceof IBakedModel) {
                return (Pair<? extends IBakedModel, Matrix4f>)selectedModel.handlePerspective(cameraTransformType);
            }
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, ItemEncodedPatternBakedModel.this.transforms, cameraTransformType);
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return ItemEncodedPatternBakedModel.this.baseModel.func_188616_a(state, side, rand);
        }
        
        public boolean func_177555_b() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_188618_c();
        }
        
        public TextureAtlasSprite func_177554_e() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_177554_e();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_177552_f();
        }
        
        public ItemOverrideList func_188617_f() {
            return ItemEncodedPatternBakedModel.this.baseModel.func_188617_f();
        }
    }
    
    private class CustomOverrideList extends ItemOverrideList
    {
        CustomOverrideList() {
            super((List)ItemEncodedPatternBakedModel.this.baseModel.func_188617_f().getOverrides());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            final boolean shiftHeld = Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
            if (shiftHeld) {
                final ItemEncodedPattern iep = (ItemEncodedPattern)stack.func_77973_b();
                final ItemStack output = iep.getOutput(stack);
                if (!output.func_190926_b()) {
                    IBakedModel realModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(output);
                    realModel = realModel.func_188617_f().handleItemState(realModel, output, world, entity);
                    return (IBakedModel)new ShiftHoldingModelWrapper(realModel);
                }
            }
            return ItemEncodedPatternBakedModel.this.baseModel.func_188617_f().handleItemState(originalModel, stack, world, entity);
        }
    }
}
