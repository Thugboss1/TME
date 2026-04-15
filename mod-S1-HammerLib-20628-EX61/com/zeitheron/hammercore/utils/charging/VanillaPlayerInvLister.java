// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging;

import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

class VanillaPlayerInvLister implements IPlayerInventoryLister
{
    @Override
    public void listItemHandlers(final EntityPlayer player, final List<IItemHandlerModifiable> handlers) {
        handlers.add((IItemHandlerModifiable)new InvWrapper((IInventory)player.field_71071_by));
    }
}
