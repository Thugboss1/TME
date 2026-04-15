// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import appeng.api.AEInjectable;

@AEInjectable
public interface IPartModels
{
    void registerModels(final Collection<ResourceLocation> p0);
    
    default void registerModels(final ResourceLocation... partModels) {
        this.registerModels(Arrays.asList(partModels));
    }
}
