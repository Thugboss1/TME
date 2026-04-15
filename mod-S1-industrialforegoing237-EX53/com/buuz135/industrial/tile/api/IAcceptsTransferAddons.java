// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.api;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.item.addon.movility.TransferAddon;

public interface IAcceptsTransferAddons
{
    boolean canAcceptAddon(final TransferAddon p0);
    
    default void workTransferAddon(final TileEntity tileEntity, final ItemStackHandler addons) {
        for (int i = 0; i < addons.getSlots(); ++i) {
            final ItemStack item = addons.getStackInSlot(i);
            if (!item.func_190926_b() && item.func_77973_b() instanceof TransferAddon) {
                final TransferAddon addon = (TransferAddon)item.func_77973_b();
                if (addon.actionTransfer(tileEntity.func_145831_w(), tileEntity.func_174877_v(), addon.getFacingFromMeta(item), addon.getTransferAmount(item))) {
                    break;
                }
            }
        }
    }
}
