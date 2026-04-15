// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import net.minecraft.inventory.IContainerListener;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import com.zuxelus.zlib.containers.slots.SlotFilter;
import net.minecraft.inventory.Slot;
import com.zuxelus.zlib.containers.slots.SlotDischargeable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerSeedLibrary extends ContainerBase<TileEntitySeedLibrary>
{
    public ContainerSeedLibrary(final EntityPlayer player, final TileEntitySeedLibrary te) {
        super((IInventory)te);
        this.func_75146_a((Slot)new SlotDischargeable((IInventory)te, 0, 8, 110, 1));
        for (int i = 1; i < 9; ++i) {
            this.func_75146_a((Slot)new SlotFilter((IInventory)te, i, 8 + i * 18, 110));
        }
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 9, 38, 16));
        this.addPlayerInventorySlots(player, 224);
    }
    
    public ItemStack func_184996_a(final int i, final int j, final ClickType k, final EntityPlayer entityplayer) {
        if (i == 9) {
            final ItemStack seed = entityplayer.field_71071_by.func_70445_o();
            ((TileEntitySeedLibrary)this.te).getGUIFilter().setCropFromSeed(seed);
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(i, j, k, entityplayer);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        ((TileEntitySeedLibrary)this.te).updateGUIFilter();
        ((TileEntitySeedLibrary)this.te).updateSeedCount();
    }
}
