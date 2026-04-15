// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import net.minecraftforge.common.model.IModelPart;
import java.util.Map;
import java.util.Optional;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.IModelState;

public class CCModelState implements IModelState
{
    private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> map;
    private final Optional<TRSRTransformation> defaultTransform;
    
    public CCModelState(final Map<ItemCameraTransforms.TransformType, TRSRTransformation> map) {
        this(map, Optional.empty());
    }
    
    public CCModelState(final Map<ItemCameraTransforms.TransformType, TRSRTransformation> map, final Optional<TRSRTransformation> defaultTransform) {
        this.map = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.copyOf((Map)map);
        this.defaultTransform = defaultTransform;
    }
    
    public Optional<TRSRTransformation> apply(final Optional<? extends IModelPart> part) {
        if (!part.isPresent() || !(part.get() instanceof ItemCameraTransforms.TransformType) || !this.map.containsKey((Object)part.get())) {
            return this.defaultTransform;
        }
        return Optional.ofNullable(this.map.get((Object)part.get()));
    }
}
