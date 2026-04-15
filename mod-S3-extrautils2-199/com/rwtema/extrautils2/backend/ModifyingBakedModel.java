// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.compatibility.ICompatPerspectiveAwareModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ModifyingBakedModel implements IBakedModel
{
    IBakedModel base;
    IQuadReDesigner designer;
    HashMap<EnumFacing, List<BakedQuad>> quads;
    
    private ModifyingBakedModel(final IBakedModel base, final IQuadReDesigner designer) {
        this.quads = new HashMap<EnumFacing, List<BakedQuad>>();
        this.base = base;
        this.designer = designer;
    }
    
    public static ModifyingBakedModel create(final IBakedModel base, final IQuadReDesigner designer) {
        if (base instanceof ICompatPerspectiveAwareModel) {
            return new ModifyingBakedModelPersp((ICompatPerspectiveAwareModel)base, designer);
        }
        return new ModifyingBakedModel(base, designer);
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.quads.computeIfAbsent(side, enumFacing -> this.designer.redesign(this.base.func_188616_a(state, enumFacing, rand), this.base, state, enumFacing, rand));
    }
    
    public boolean func_177555_b() {
        return this.base.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.base.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.base.func_188618_c();
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.base.func_177554_e();
    }
    
    @Nonnull
    @Deprecated
    public ItemCameraTransforms func_177552_f() {
        return this.base.func_177552_f();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        final ItemOverrideList overrides = this.base.func_188617_f();
        return new ItemOverrideList(Lists.newArrayList()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nonnull final World world, @Nonnull final EntityLivingBase entity) {
                final IBakedModel iBakedModel = overrides.handleItemState(originalModel, stack, world, entity);
                if (iBakedModel == ModifyingBakedModel.this.base) {
                    return (IBakedModel)ModifyingBakedModel.this;
                }
                return (IBakedModel)ModifyingBakedModel.create(iBakedModel, ModifyingBakedModel.this.designer);
            }
        };
    }
    
    private static class ModifyingBakedModelPersp extends ModifyingBakedModel implements ICompatPerspectiveAwareModel
    {
        private final ICompatPerspectiveAwareModel basePersp;
        
        private ModifyingBakedModelPersp(final ICompatPerspectiveAwareModel base, final IQuadReDesigner designer) {
            super((IBakedModel)base, designer, null);
            this.basePersp = base;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)this.basePersp.handlePerspective(cameraTransformType);
            final IBakedModel model = (IBakedModel)pair.getLeft();
            ModifyingBakedModel m;
            if (model == this.basePersp) {
                m = this;
            }
            else {
                m = ModifyingBakedModel.create(model, this.designer);
            }
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)m, pair.getRight());
        }
    }
    
    public interface IQuadReDesigner
    {
        @Nonnull
        List<BakedQuad> redesign(@Nonnull final List<BakedQuad> p0, final IBakedModel p1, final IBlockState p2, final EnumFacing p3, final long p4);
    }
}
