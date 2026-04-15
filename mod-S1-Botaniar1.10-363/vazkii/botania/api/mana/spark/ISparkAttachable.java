// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana.spark;

import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaReceiver;

public interface ISparkAttachable extends IManaReceiver
{
    boolean canAttachSpark(final ItemStack p0);
    
    void attachSpark(final ISparkEntity p0);
    
    int getAvailableSpaceForMana();
    
    ISparkEntity getAttachedSpark();
    
    boolean areIncomingTranfersDone();
}
