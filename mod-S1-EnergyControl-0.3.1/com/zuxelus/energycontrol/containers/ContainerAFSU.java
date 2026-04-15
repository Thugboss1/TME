// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import java.util.Iterator;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.inventory.IContainerListener;
import com.zuxelus.zlib.containers.slots.SlotArmor;
import com.zuxelus.zlib.containers.slots.SlotDischargeable;
import net.minecraft.inventory.Slot;
import com.zuxelus.zlib.containers.slots.SlotChargeable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerAFSU extends ContainerBase<TileEntityAFSU>
{
    private static final EntityEquipmentSlot[] armorSlots;
    private double lastEnergy;
    
    public ContainerAFSU(final EntityPlayer player, final TileEntityAFSU te) {
        super((IInventory)te);
        this.lastEnergy = -1.0;
        this.func_75146_a((Slot)new SlotChargeable((IInventory)te, 0, 26, 17));
        this.func_75146_a((Slot)new SlotDischargeable((IInventory)te, 1, 26, 53, 5));
        for (int col = 0; col < ContainerAFSU.armorSlots.length; ++col) {
            this.func_75146_a((Slot)new SlotArmor(player.field_71071_by, ContainerAFSU.armorSlots[col], 8 + col * 18, 84));
        }
        this.addPlayerInventorySlots(player, 196);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final double energy = ((TileEntityAFSU)this.te).getEnergy();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastEnergy != energy) {
                NetworkHelper.updateClientTileEntity(listener, ((TileEntityAFSU)this.te).func_174877_v(), 1, energy);
            }
        }
        this.lastEnergy = energy;
    }
    
    private static EntityEquipmentSlot[] getArmorSlots() {
        final EntityEquipmentSlot[] values = EntityEquipmentSlot.values();
        int count = 0;
        for (final EntityEquipmentSlot slot : values) {
            if (slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
                ++count;
            }
        }
        final EntityEquipmentSlot[] ret = new EntityEquipmentSlot[count];
        for (int i = 0; i < ret.length; ++i) {
            for (final EntityEquipmentSlot slot2 : values) {
                if (slot2.func_188453_a() == EntityEquipmentSlot.Type.ARMOR && slot2.func_188454_b() == i) {
                    ret[i] = slot2;
                    break;
                }
            }
        }
        for (int i = 0; i < ret.length; ++i) {
            if (ret[i] == null) {
                throw new RuntimeException("Can't find an armor mapping for idx " + i);
            }
        }
        return ret;
    }
    
    static {
        armorSlots = getArmorSlots();
    }
}
