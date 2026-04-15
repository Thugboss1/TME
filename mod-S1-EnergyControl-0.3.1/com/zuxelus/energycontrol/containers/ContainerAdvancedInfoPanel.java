// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import net.minecraft.entity.player.EntityPlayerMP;
import com.zuxelus.energycontrol.containers.slots.SlotRange;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerAdvancedInfoPanel extends ContainerBase<TileEntityAdvancedInfoPanel>
{
    private EntityPlayer player;
    
    public ContainerAdvancedInfoPanel(final EntityPlayer player, final TileEntityAdvancedInfoPanel te) {
        super((IInventory)te);
        this.player = player;
        this.func_75146_a((Slot)new SlotCard(te, 0, 8, 42) {
            public void func_75218_e() {
                if (te.func_145831_w().field_72995_K) {
                    ContainerAdvancedInfoPanel.this.func_75142_b();
                }
            }
        });
        this.func_75146_a((Slot)new SlotCard(te, 1, 26, 42) {
            public void func_75218_e() {
                if (te.func_145831_w().field_72995_K) {
                    ContainerAdvancedInfoPanel.this.func_75142_b();
                }
            }
        });
        this.func_75146_a((Slot)new SlotCard(te, 2, 44, 42) {
            public void func_75218_e() {
                if (te.func_145831_w().field_72995_K) {
                    ContainerAdvancedInfoPanel.this.func_75142_b();
                }
            }
        });
        this.func_75146_a((Slot)new SlotRange((IInventory)te, 3, 62, 42));
        this.addPlayerInventorySlots(player, 223);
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
