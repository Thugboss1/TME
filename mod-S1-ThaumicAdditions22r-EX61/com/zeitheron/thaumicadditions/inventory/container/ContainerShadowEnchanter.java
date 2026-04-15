// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import java.util.function.Predicate;
import thaumcraft.common.container.slot.SlotOutput;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerShadowEnchanter extends ItemTransferHelper.TransferableContainer<TileShadowEnchanter>
{
    public ContainerShadowEnchanter(final EntityPlayer player, final TileShadowEnchanter tile) {
        super(player, (Object)tile, 8, 104);
    }
    
    protected void addCustomSlots() {
        this.func_75146_a((Slot)new Slot(((TileShadowEnchanter)this.t).items, 0, 8, 17) {
            public boolean func_75214_a(final ItemStack stack) {
                return !stack.func_190926_b() && stack.func_77956_u();
            }
        });
        this.func_75146_a((Slot)new SlotOutput((IInventory)((TileShadowEnchanter)this.t).items, 1, 152, 17));
    }
    
    protected void addTransfer() {
        this.transfer.addInTransferRule(0, (Predicate)(Slot)this.field_75151_b.get(0)::func_75214_a);
        this.transfer.addOutTransferRule(0, s -> s > 1);
        this.transfer.addOutTransferRule(1, s -> s > 1);
    }
}
