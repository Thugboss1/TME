// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.property;

import javax.annotation.Nullable;
import binnie.extratrees.genetics.ETTreeDefinition;
import com.google.common.base.Predicate;

public class TreeTypePredicate implements Predicate<ETTreeDefinition>
{
    private final int minMeta;
    private final int maxMeta;
    
    public TreeTypePredicate(final int blockNumber, final int variantsPerBlock) {
        this.minMeta = blockNumber * variantsPerBlock;
        this.maxMeta = this.minMeta + variantsPerBlock - 1;
    }
    
    public boolean apply(@Nullable final ETTreeDefinition treeDefinition) {
        return treeDefinition != null && treeDefinition.getMetadata() >= this.minMeta && treeDefinition.getMetadata() <= this.maxMeta;
    }
}
