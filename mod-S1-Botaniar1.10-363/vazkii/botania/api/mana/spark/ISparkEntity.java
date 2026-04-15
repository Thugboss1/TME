// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana.spark;

import java.util.Collection;

public interface ISparkEntity
{
    ISparkAttachable getAttachedTile();
    
    Collection<ISparkEntity> getTransfers();
    
    void registerTransfer(final ISparkEntity p0);
    
    SparkUpgradeType getUpgrade();
    
    void setUpgrade(final SparkUpgradeType p0);
    
    boolean areIncomingTransfersDone();
}
