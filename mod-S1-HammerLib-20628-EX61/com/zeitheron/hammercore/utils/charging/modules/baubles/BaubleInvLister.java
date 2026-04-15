// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.charging.modules.baubles;

import baubles.api.BaublesApi;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.charging.IPlayerInventoryLister;

class BaubleInvLister implements IPlayerInventoryLister
{
    @Override
    public void listItemHandlers(final EntityPlayer player, final List<IItemHandlerModifiable> handlers) {
        handlers.add((IItemHandlerModifiable)BaublesApi.getBaublesHandler(player));
    }
}
