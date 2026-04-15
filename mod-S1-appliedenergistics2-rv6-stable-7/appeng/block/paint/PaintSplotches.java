// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.paint;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import appeng.helpers.Splotch;
import java.util.List;

class PaintSplotches
{
    private final List<Splotch> splotches;
    
    PaintSplotches(final Collection<Splotch> splotches) {
        this.splotches = (List<Splotch>)ImmutableList.copyOf((Collection)splotches);
    }
    
    List<Splotch> getSplotches() {
        return this.splotches;
    }
}
