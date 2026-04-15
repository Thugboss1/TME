// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;

public interface IMultiblock<T extends SynchronizedData<T>>
{
    T getSynchronizedData();
    
    boolean onActivate(final EntityPlayer p0, final EnumHand p1, final ItemStack p2);
    
    void doUpdate();
}
