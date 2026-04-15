// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node;

import java.util.Deque;
import java.util.Map;

public class ConsumeResult
{
    public final long energyConsumed;
    public final Map<Deque<IImpetusNode>, Long> paths;
    
    public ConsumeResult(final long l, final Map<Deque<IImpetusNode>, Long> r) {
        this.energyConsumed = l;
        this.paths = r;
    }
}
