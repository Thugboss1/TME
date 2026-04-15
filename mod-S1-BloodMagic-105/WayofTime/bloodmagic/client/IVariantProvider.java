// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client;

import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

public interface IVariantProvider
{
    default void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)((this instanceof Block) ? "normal" : "inventory"));
    }
}
