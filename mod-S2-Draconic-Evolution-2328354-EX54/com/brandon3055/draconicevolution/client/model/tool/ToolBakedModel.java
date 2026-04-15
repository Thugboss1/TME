// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model.tool;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import codechicken.lib.util.TransformUtils;
import com.brandon3055.draconicevolution.DEConfig;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.function.BiFunction;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.function.Supplier;
import codechicken.lib.model.bakedmodels.AbstractBakedPropertiesModel;

public class ToolBakedModel extends AbstractBakedPropertiesModel
{
    private Supplier<IBakedModel> simpleModel;
    private Supplier<IBakedModel> fancyModel;
    private BiFunction<ItemCameraTransforms.TransformType, IModelState, IModelState> fancyOverrideProcessor;
    
    public ToolBakedModel(final ModelProperties properties, final Supplier<IBakedModel> simpleModel, final Supplier<IBakedModel> fancyModel, final BiFunction<ItemCameraTransforms.TransformType, IModelState, IModelState> fancyOverrideProcessor) {
        super(properties);
        this.simpleModel = simpleModel;
        this.fancyModel = fancyModel;
        this.fancyOverrideProcessor = fancyOverrideProcessor;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.simpleModel.get().func_188616_a(state, side, rand);
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType transformType) {
        IBakedModel model;
        if (DEConfig.disable3DModels) {
            model = (IBakedModel)this;
        }
        else {
            model = this.fancyModel.get();
        }
        IModelState state = null;
        Label_0073: {
            switch (transformType) {
                case GROUND: {
                    state = (IModelState)TransformUtils.DEFAULT_ITEM;
                    break Label_0073;
                }
                case GUI: {
                    model = (IBakedModel)this;
                    break;
                }
            }
            state = (IModelState)TransformUtils.DEFAULT_TOOL;
        }
        if (!DEConfig.disable3DModels && this.fancyOverrideProcessor != null) {
            state = this.fancyOverrideProcessor.apply(transformType, state);
        }
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective(model, state, transformType);
    }
}
