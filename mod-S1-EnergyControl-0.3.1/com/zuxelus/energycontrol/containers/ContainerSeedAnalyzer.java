// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import java.util.Iterator;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IContainerListener;
import com.zuxelus.zlib.containers.slots.SlotDischargeable;
import net.minecraft.inventory.Slot;
import com.zuxelus.zlib.containers.slots.SlotFilter;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerSeedAnalyzer extends ContainerBase<TileEntitySeedAnalyzer>
{
    private double lastEnergy;
    private double lastProduction;
    
    public ContainerSeedAnalyzer(final EntityPlayer player, final TileEntitySeedAnalyzer te) {
        super((IInventory)te);
        this.lastEnergy = -1.0;
        this.lastProduction = -1.0;
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 0, 56, 17));
        this.func_75146_a((Slot)new SlotFilter((IInventory)te, 1, 116, 35));
        this.func_75146_a((Slot)new SlotDischargeable((IInventory)te, 2, 56, 53, 1));
        this.addPlayerInventorySlots(player, 166);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        final double energy = ((TileEntitySeedAnalyzer)this.te).getEnergy();
        final double production = ((TileEntitySeedAnalyzer)this.te).getProduction();
        for (final IContainerListener listener : this.field_75149_d) {
            if (this.lastEnergy != energy || this.lastProduction != production) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("type", 1);
                tag.func_74780_a("energy", energy);
                tag.func_74780_a("production", production);
                tag.func_74768_a("productionMax", ((TileEntitySeedAnalyzer)this.te).getProductionMax());
                NetworkHelper.updateClientTileEntity(listener, ((TileEntitySeedAnalyzer)this.te).func_174877_v(), tag);
            }
        }
        this.lastEnergy = energy;
        this.lastProduction = production;
    }
}
