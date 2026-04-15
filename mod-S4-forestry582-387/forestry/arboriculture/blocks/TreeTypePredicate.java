// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import javax.annotation.Nullable;
import forestry.arboriculture.genetics.TreeDefinition;
import com.google.common.base.Predicate;

public class TreeTypePredicate implements Predicate<TreeDefinition>
{
    private final int minMeta;
    private final int maxMeta;
    
    public TreeTypePredicate(final int blockNumber, final int variantsPerBlock) {
        this.minMeta = blockNumber * variantsPerBlock;
        this.maxMeta = this.minMeta + variantsPerBlock - 1;
    }
    
    public boolean apply(@Nullable final TreeDefinition treeDefinition) {
        return treeDefinition != null && treeDefinition.getMetadata() >= this.minMeta && treeDefinition.getMetadata() <= this.maxMeta;
    }
}
