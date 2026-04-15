// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api.module;

import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;

public interface IMagicBeesInitialisationEvent
{
    @Nonnull
    Block getBlock(final String p0);
    
    @Nonnull
    Item getItem(final String p0);
    
    @Nonnull
    Block getBlock(final String p0, final String p1);
    
    @Nonnull
    Item getItem(final String p0, final String p1);
}
