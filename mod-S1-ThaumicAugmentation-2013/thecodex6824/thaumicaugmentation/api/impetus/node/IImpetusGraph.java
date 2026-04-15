// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node;

import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import java.util.Set;
import thecodex6824.thaumicaugmentation.api.graph.IGraph;

public interface IImpetusGraph extends IGraph<IImpetusNode, IImpetusGraph>
{
    Set<IImpetusProvider> findDirectProviders(final IImpetusNode p0);
    
    @Nullable
    IImpetusNode findNodeByPosition(final DimensionalBlockPos p0);
}
