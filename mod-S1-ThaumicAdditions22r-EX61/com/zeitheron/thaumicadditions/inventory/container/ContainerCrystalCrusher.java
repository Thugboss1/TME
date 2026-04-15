// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.container.slot.SlotOutput;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileCrystalCrusher;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerCrystalCrusher extends ItemTransferHelper.TransferableContainer<TileCrystalCrusher>
{
    public ContainerCrystalCrusher(final EntityPlayer player, final TileCrystalCrusher t) {
        super(player, (Object)t, 8, 82);
    }
    
    protected void addCustomSlots() {
        this.func_75146_a((Slot)new SlotCrystalEssence((IInventory)this.t, 0, 44, 32));
        this.func_75146_a((Slot)new SlotOutput((IInventory)this.t, 1, 116, 32));
    }
    
    protected void addTransfer() {
        this.transfer.addInTransferRule(0, stack -> stack.func_77973_b() == ItemsTC.crystalEssence);
        this.transfer.addOutTransferRule(0, i -> i > 1);
        this.transfer.addOutTransferRule(1, i -> i > 1);
    }
    
    public static class SlotCrystalEssence extends Slot
    {
        public SlotCrystalEssence(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
            super(inventoryIn, index, xPosition, yPosition);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return !stack.func_190926_b() && stack.func_77973_b() == ItemsTC.crystalEssence;
        }
    }
}
