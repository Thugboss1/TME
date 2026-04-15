// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.blockstate;

import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ModelRotation;
import java.util.Map;
import java.util.Optional;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.block.model.Variant;

public class CCFinalVariant extends Variant
{
    private final IModelState state;
    private final boolean smooth;
    private final boolean gui3d;
    private final ImmutableMap<String, String> customData;
    private final ImmutableMap<String, String> textures;
    
    public CCFinalVariant(final ResourceLocation model, final Optional<IModelState> state, final boolean uvLock, final boolean smooth, final boolean gui3d, final int weight, final Map<String, String> textures, final String textureDomain, final Map<String, String> customData) {
        super((model == null) ? new ResourceLocation("builtin/missing") : model, (state.isPresent() && state.get() instanceof ModelRotation) ? ((ModelRotation)state.get()) : ModelRotation.X0_Y0, uvLock, weight);
        this.state = state.orElse((IModelState)TRSRTransformation.identity());
        this.smooth = smooth;
        this.gui3d = gui3d;
        final Map<String, String> newTextures = new HashMap<String, String>();
        for (final Map.Entry<String, String> entry : textures.entrySet()) {
            String prefixedTexture = entry.getValue();
            if (!entry.getValue().contains(":")) {
                prefixedTexture = textureDomain + ":" + prefixedTexture;
            }
            newTextures.put(entry.getKey(), prefixedTexture);
        }
        this.textures = (ImmutableMap<String, String>)ImmutableMap.copyOf((Map)newTextures);
        this.customData = (ImmutableMap<String, String>)ImmutableMap.copyOf((Map)customData);
    }
    
    public IModel process(IModel base) {
        final boolean hasBase = base != ModelLoaderRegistry.getMissingModel();
        if (hasBase) {
            base = base.retexture((ImmutableMap)this.textures).smoothLighting(this.smooth).gui3d(this.gui3d).uvlock(this.func_188049_c()).process((ImmutableMap)this.customData);
        }
        return base;
    }
    
    public IModelState getState() {
        return this.state;
    }
}
