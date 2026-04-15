// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.models;

import java.util.Iterator;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import java.util.Collection;
import java.util.LinkedList;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import javax.annotation.Nullable;
import java.util.function.Function;
import forestry.core.models.DefaultTextureGetter;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import forestry.core.models.ModelManager;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import forestry.core.utils.ModelUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import forestry.storage.items.ItemCrated;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;

@SideOnly(Side.CLIENT)
public class ModelCrate implements IModel
{
    private static final String CUSTOM_CRATES = "forestry:item/crates/";
    private static List<BakedQuad> bakedQuads;
    private final ItemCrated crated;
    private final ItemStack contained;
    
    public static void clearCachedQuads() {
        ModelCrate.bakedQuads.clear();
    }
    
    ModelCrate(final ItemCrated crated) {
        this.crated = crated;
        this.contained = crated.getContained();
    }
    
    @Nullable
    private IBakedModel getCustomContentModel() {
        final ResourceLocation registryName = this.crated.getRegistryName();
        if (registryName == null) {
            return null;
        }
        final String containedName = registryName.func_110623_a().replace("crated.", "");
        final ResourceLocation location = new ResourceLocation("forestry:item/crates/" + containedName);
        if (!ModelUtil.resourceExists(new ResourceLocation(location.func_110624_b(), "models/" + location.func_110623_a() + ".json"))) {
            return null;
        }
        IModel model;
        try {
            model = ModelLoaderRegistry.getModel(location);
        }
        catch (final Exception e) {
            return null;
        }
        return model.bake(ModelManager.getInstance().getDefaultItemState(), DefaultVertexFormats.field_176599_b, (Function)DefaultTextureGetter.INSTANCE);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        if (ModelCrate.bakedQuads.isEmpty()) {
            final IModel crateModel = ModelLoaderRegistry.getModelOrMissing(new ResourceLocation("forestry:item/crate-filled"));
            final IBakedModel bakedModel = crateModel.bake(ModelManager.getInstance().getDefaultItemState(), DefaultVertexFormats.field_176599_b, (Function)DefaultTextureGetter.INSTANCE);
            for (final BakedQuad quad : bakedModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L)) {
                ModelCrate.bakedQuads.add(new BakedQuad(quad.func_178209_a(), 100, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
            }
        }
        final List<BakedQuad> quads = new LinkedList<BakedQuad>(ModelCrate.bakedQuads);
        final IBakedModel contentModel = this.getCustomContentModel();
        IBakedModel model;
        if (contentModel == null) {
            model = (IBakedModel)new ModelCrateBaked(quads, this.contained);
        }
        else {
            quads.addAll(contentModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
            model = (IBakedModel)new ModelCrateBaked(quads);
        }
        return (IBakedModel)new PerspectiveMapWrapper(model, ModelManager.getInstance().getDefaultItemState());
    }
    
    static {
        ModelCrate.bakedQuads = new LinkedList<BakedQuad>();
    }
}
