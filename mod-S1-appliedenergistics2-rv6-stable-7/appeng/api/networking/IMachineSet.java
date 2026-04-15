// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import javax.annotation.Nonnull;
import appeng.api.util.IReadOnlyCollection;

public interface IMachineSet extends IReadOnlyCollection<IGridNode>
{
    @Nonnull
    Class<? extends IGridHost> getMachineClass();
}
