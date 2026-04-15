// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import net.minecraft.entity.player.EntityPlayerMP;
import com.zuxelus.energycontrol.containers.slots.SlotTouch;
import com.zuxelus.energycontrol.containers.slots.SlotColor;
import com.zuxelus.energycontrol.containers.slots.SlotRange;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerInfoPanel extends ContainerBase<TileEntityInfoPanel>
{
    private EntityPlayer player;
    
    public ContainerInfoPanel(final EntityPlayer player, final TileEntityInfoPanel te) {
        super((IInventory)te);
        this.player = player;
        this.func_75146_a((Slot)new SlotCard(te, 0, 8, 42) {
            public void func_75218_e() {
                if (te.func_145831_w().field_72995_K) {
                    ContainerInfoPanel.this.func_75142_b();
                }
            }
        });
        this.func_75146_a((Slot)new SlotRange((IInventory)te, 1, 8, 60));
        this.func_75146_a((Slot)new SlotColor(te, 2, 8, 78) {
            public void func_75218_e() {
                if (te.func_145831_w().field_72995_K) {
                    ContainerInfoPanel.this.func_75142_b();
                }
            }
        });
        this.func_75146_a((Slot)new SlotTouch((IInventory)te, 3, 8, 96));
        this.addPlayerInventorySlots(player, 201);
    }
    
    public void func_75142_b() {
        if (this.player instanceof EntityPlayerMP && ((EntityPlayerMP)this.player).field_71137_h) {
            ((EntityPlayerMP)this.player).field_71137_h = false;
            super.func_75142_b();
            ((EntityPlayerMP)this.player).field_71137_h = true;
        }
        else {
            super.func_75142_b();
        }
    }
}
