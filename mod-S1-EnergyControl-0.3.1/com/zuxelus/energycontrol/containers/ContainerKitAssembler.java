// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import java.util.Iterator;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IContainerListener;
import com.zuxelus.zlib.containers.slots.SlotTransformer;
import com.zuxelus.zlib.containers.slots.SlotDischargeable;
import com.zuxelus.zlib.containers.slots.SlotFilter;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerKitAssembler extends ContainerBase<TileEntityKitAssembler>
{
    private double lastEnergy;
    private double lastProduction;
    
    public ContainerKitAssembler(final EntityPlayer player, final TileEntityKitAssembler te) {
        super((IInventory)te);
        this.lastEnergy = -1.0;
        this.lastProduction = -1.0;
        this.func_75146_a((Slot)new SlotCard((IInventory)te, 0, 8, 17));
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 1, 62, 17));
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 2, 62, 35));
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 3, 62, 53));
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 4, 121, 35));
        this.func_75146_a((Slot)new SlotDischargeable((IInventory)te, 5, 8, 53, 1));
        this.func_75146_a((Slot)new SlotTransformer((IInventory)te, 6, 8, 35));
        this.addPlayerInventorySlots(player, 166);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final double energy = ((TileEntityKitAssembler)this.te).getEnergy();
        final double production = ((TileEntityKitAssembler)this.te).getProduction();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastEnergy != energy || this.lastProduction != production) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("type", 1);
                tag.func_74780_a("energy", energy);
                tag.func_74780_a("production", production);
                tag.func_74768_a("time", ((TileEntityKitAssembler)this.te).getRecipeTime());
                NetworkHelper.updateClientTileEntity(listener, ((TileEntityKitAssembler)this.te).func_174877_v(), tag);
            }
        }
        this.lastEnergy = energy;
        this.lastProduction = production;
    }
}
