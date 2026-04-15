// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import javax.annotation.Nullable;
import forestry.api.arboriculture.IWoodType;
import com.google.common.base.Predicate;

public class WoodTypePredicate implements Predicate<IWoodType>
{
    private final int minWoodTypeMeta;
    private final int maxWoodTypeMeta;
    
    public WoodTypePredicate(final int blockNumber, final int variantsPerBlock) {
        this.minWoodTypeMeta = blockNumber * variantsPerBlock;
        this.maxWoodTypeMeta = this.minWoodTypeMeta + variantsPerBlock - 1;
    }
    
    public boolean apply(@Nullable final IWoodType woodType) {
        return woodType != null && woodType.getMetadata() >= this.minWoodTypeMeta && woodType.getMetadata() <= this.maxWoodTypeMeta;
    }
}
