// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import javax.annotation.Nonnull;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public interface IPartModel
{
    default boolean requireCableConnection() {
        return true;
    }
    
    @Nonnull
    default List<ResourceLocation> getModels() {
        return Collections.emptyList();
    }
}
