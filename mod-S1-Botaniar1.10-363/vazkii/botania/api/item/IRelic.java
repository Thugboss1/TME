// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.UUID;

public interface IRelic
{
    void bindToUUID(final UUID p0, final ItemStack p1);
    
    @Nullable
    UUID getSoulbindUUID(final ItemStack p0);
    
    boolean hasUUID(final ItemStack p0);
    
    @Nullable
    default ResourceLocation getAdvancement() {
        return null;
    }
}
