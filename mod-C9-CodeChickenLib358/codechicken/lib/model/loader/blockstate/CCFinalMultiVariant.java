// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.blockstate;

import codechicken.lib.model.forgemodel.CCMultiModel;
import codechicken.lib.model.forgemodel.StateOverrideIModel;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import java.util.Iterator;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.common.model.IModelState;
import java.util.List;
import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraft.client.renderer.block.model.Variant;

public class CCFinalMultiVariant extends Variant
{
    private Variant baseVariant;
    private ModelProperties baseProperties;
    private List<Variant> finalVariants;
    private IModelState state;
    
    public CCFinalMultiVariant(final CCVariant baseVariant, final String textureDomain, final Map<String, CCVariant> subModels) {
        super((baseVariant.model == null) ? new ResourceLocation("builtin/missing") : baseVariant.model, (baseVariant.state.get() instanceof ModelRotation) ? ((ModelRotation)baseVariant.state.get()) : ModelRotation.X0_Y0, (boolean)baseVariant.uvLock.orElse(false), (int)baseVariant.weight.orElse(1));
        this.finalVariants = new LinkedList<Variant>();
        this.state = baseVariant.state.get();
        this.baseVariant = makeFinalVariant(baseVariant, textureDomain);
        this.baseProperties = new ModelProperties(baseVariant.smooth.orElse(true), baseVariant.gui3d.orElse(true));
        for (final CCVariant subModel : subModels.values()) {
            this.finalVariants.add(makeFinalVariant(baseVariant.copy().with(subModel), textureDomain));
        }
    }
    
    public IModel process(IModel base) {
        final boolean hasBase = base != ModelLoaderRegistry.getMissingModel();
        if (hasBase) {
            base = this.baseVariant.process(base);
        }
        final List<IModel> subModels = new LinkedList<IModel>();
        for (final Variant variant : this.finalVariants) {
            if (!variant.func_188046_a().equals((Object)new ResourceLocation("builtin/missing"))) {
                final IModel subModel = ModelLoaderRegistry.getModelOrLogError(variant.func_188046_a(), "Unable to load subModel's Model: " + variant.func_188046_a());
                subModels.add(variant.process((IModel)new StateOverrideIModel(subModel, variant.getState())));
            }
        }
        return (IModel)new CCMultiModel(hasBase ? base : null, this.baseProperties, subModels);
    }
    
    public IModelState getState() {
        return this.state;
    }
    
    private static Variant makeFinalVariant(final CCVariant variant, final String textureDomain) {
        final boolean uvLock = variant.uvLock.orElse(false);
        final boolean smooth = variant.smooth.orElse(true);
        final boolean gui3d = variant.gui3d.orElse(true);
        final int weight = variant.weight.orElse(1);
        if (variant.hasModel() && !variant.hasTextures() && !variant.hasCustomData() && variant.state.get() instanceof ModelRotation) {
            return new Variant(variant.model, (ModelRotation)variant.state.get(), uvLock, weight);
        }
        return new CCFinalVariant(variant.model, variant.state, uvLock, smooth, gui3d, weight, variant.textures, textureDomain, variant.customData);
    }
}
