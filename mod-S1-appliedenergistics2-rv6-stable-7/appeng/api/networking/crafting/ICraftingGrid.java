// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import com.google.common.collect.ImmutableSet;
import java.util.concurrent.Future;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.IGrid;
import com.google.common.collect.ImmutableCollection;
import net.minecraft.world.World;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.networking.IGridCache;

public interface ICraftingGrid extends IGridCache
{
    ImmutableCollection<ICraftingPatternDetails> getCraftingFor(final IAEItemStack p0, final ICraftingPatternDetails p1, final int p2, final World p3);
    
    Future<ICraftingJob> beginCraftingJob(final World p0, final IGrid p1, final IActionSource p2, final IAEItemStack p3, final ICraftingCallback p4);
    
    ICraftingLink submitJob(final ICraftingJob p0, final ICraftingRequester p1, final ICraftingCPU p2, final boolean p3, final IActionSource p4);
    
    ImmutableSet<ICraftingCPU> getCpus();
    
    boolean canEmitFor(final IAEItemStack p0);
    
    boolean isRequesting(final IAEItemStack p0);
    
    long requesting(final IAEItemStack p0);
}
