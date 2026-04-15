// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging;

import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public interface IPlayerInventoryLister
{
    void listItemHandlers(final EntityPlayer p0, final List<IItemHandlerModifiable> p1);
}
