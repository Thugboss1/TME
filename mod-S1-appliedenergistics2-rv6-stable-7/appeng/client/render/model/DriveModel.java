// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import java.util.EnumMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import appeng.block.storage.DriveSlotState;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.IModel;

public class DriveModel implements IModel
{
    private static final ResourceLocation MODEL_BASE;
    private static final Map<DriveSlotState, ResourceLocation> MODELS_CELLS;
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableList.builder().add((Object)DriveModel.MODEL_BASE).addAll((Iterable)DriveModel.MODELS_CELLS.values()).build();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)Collections.emptyList();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final EnumMap<DriveSlotState, IBakedModel> cellModels = new EnumMap<DriveSlotState, IBakedModel>(DriveSlotState.class);
        IModel baseModel;
        try {
            baseModel = ModelLoaderRegistry.getModel(DriveModel.MODEL_BASE);
            for (final DriveSlotState slotState : DriveModel.MODELS_CELLS.keySet()) {
                final IModel model = ModelLoaderRegistry.getModel((ResourceLocation)DriveModel.MODELS_CELLS.get(slotState));
                cellModels.put(slotState, model.bake(state, format, (Function)bakedTextureGetter));
            }
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        final IBakedModel bakedBase = baseModel.bake(state, format, (Function)bakedTextureGetter);
        return (IBakedModel)new DriveBakedModel(bakedBase, cellModels);
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2:block/drive_base");
        MODELS_CELLS = (Map)ImmutableMap.of((Object)DriveSlotState.EMPTY, (Object)new ResourceLocation("appliedenergistics2:block/drive_cell_empty"), (Object)DriveSlotState.OFFLINE, (Object)new ResourceLocation("appliedenergistics2:block/drive_cell_off"), (Object)DriveSlotState.ONLINE, (Object)new ResourceLocation("appliedenergistics2:block/drive_cell_on"), (Object)DriveSlotState.TYPES_FULL, (Object)new ResourceLocation("appliedenergistics2:block/drive_cell_types_full"), (Object)DriveSlotState.FULL, (Object)new ResourceLocation("appliedenergistics2:block/drive_cell_full"));
    }
}
