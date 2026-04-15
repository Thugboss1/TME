// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import javax.annotation.Nonnull;
import java.util.Iterator;

public interface IGridMultiblock extends IGridBlock
{
    @Nonnull
    Iterator<IGridNode> getMultiblockNodes();
}
