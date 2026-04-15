// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.property;

import javax.annotation.Nullable;
import binnie.extratrees.wood.EnumETLog;
import com.google.common.base.Predicate;

public class ETWoodTypePredicate implements Predicate<EnumETLog>
{
    private final int minWoodTypeMeta;
    private final int maxWoodTypeMeta;
    private final boolean isLog;
    
    public ETWoodTypePredicate(final int blockNumber, final int variantsPerBlock, final boolean isLog) {
        this.minWoodTypeMeta = blockNumber * variantsPerBlock;
        this.maxWoodTypeMeta = this.minWoodTypeMeta + variantsPerBlock - 1;
        this.isLog = isLog;
    }
    
    public boolean apply(@Nullable final EnumETLog woodType) {
        return woodType != null && (this.isLog || woodType.hasProducts()) && woodType.getMetadata() >= this.minWoodTypeMeta && woodType.getMetadata() <= this.maxWoodTypeMeta;
    }
}
