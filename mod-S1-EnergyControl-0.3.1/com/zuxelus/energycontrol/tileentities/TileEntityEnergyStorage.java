// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.minecraft.item.ItemStack;
import ic2.api.item.ElectricItem;
import ic2.api.item.IElectricItem;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.info.Info;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Optional;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import com.zuxelus.zlib.containers.slots.ISlotItemFilter;
import ic2.api.energy.tile.IEnergySource;
import ic2.api.energy.tile.IEnergySink;
import com.zuxelus.zlib.tileentities.TileEntityInventory;

@Optional.InterfaceList({ @Optional.Interface(modid = "ic2", iface = "ic2.api.energy.tile.IEnergySink"), @Optional.Interface(modid = "ic2", iface = "ic2.api.energy.tile.IEnergySource") })
public abstract class TileEntityEnergyStorage extends TileEntityInventory implements IEnergySink, IEnergySource, ISlotItemFilter, ITilePacketHandler
{
    protected boolean addedToEnet;
    protected boolean allowEmit;
    protected int tier;
    protected int output;
    protected double energy;
    protected double capacity;
    
    public TileEntityEnergyStorage(final String name, final int tier, final int output, final int capacity) {
        super(name);
        this.addedToEnet = false;
        this.allowEmit = true;
        this.energy = 0.0;
        this.tier = tier;
        this.output = output;
        this.capacity = capacity;
    }
    
    public double getEnergy() {
        return this.energy;
    }
    
    public int getOutput() {
        return this.output;
    }
    
    public void setFacing(final int meta) {
        this.onChunkUnload();
        super.setFacing(meta);
        this.onLoad();
    }
    
    public void setEnergy(final double value) {
        this.energy = Math.min(value, this.capacity);
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        this.energy = tag.func_74769_h("energy");
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74780_a("energy", this.energy);
        return tag;
    }
    
    public void onLoad() {
        if (!this.addedToEnet && this.field_145850_b != null && !this.field_145850_b.field_72995_K && Info.isIc2Available()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
            this.addedToEnet = true;
        }
    }
    
    public void func_145843_s() {
        this.onChunkUnload();
        super.func_145843_s();
    }
    
    public void onChunkUnload() {
        if (this.addedToEnet && this.field_145850_b != null && !this.field_145850_b.field_72995_K && Info.isIc2Available()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
            this.addedToEnet = false;
        }
    }
    
    protected void handleDischarger(final int slot) {
        final ItemStack stack = this.func_70301_a(slot);
        if (!stack.func_190926_b() && this.energy < this.capacity && stack.func_77973_b() instanceof IElectricItem) {
            final IElectricItem ielectricitem = (IElectricItem)stack.func_77973_b();
            if (ielectricitem.canProvideEnergy(stack)) {
                this.energy += ElectricItem.manager.discharge(stack, this.capacity - this.energy, this.tier, false, false, false);
            }
        }
    }
    
    protected void handleCharger(final int slot) {
        final ItemStack stack = this.func_70301_a(slot);
        if (!stack.func_190926_b() && this.energy > 0.0 && stack.func_77973_b() instanceof IElectricItem) {
            final IElectricItem item = (IElectricItem)stack.func_77973_b();
            final int tier = item.getTier(stack);
            double amount = ElectricItem.manager.charge(stack, Double.POSITIVE_INFINITY, tier, true, true);
            amount = Math.min(amount, this.energy);
            if (amount > 0.0) {
                this.energy -= ElectricItem.manager.charge(stack, amount, tier, false, false);
            }
        }
    }
    
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
        return side == this.getFacing();
    }
    
    public void drawEnergy(final double amount) {
        this.energy -= amount;
    }
    
    public double getOfferedEnergy() {
        return this.allowEmit ? ((this.energy >= this.output) ? this.output : 0.0) : 0.0;
    }
    
    public int getSourceTier() {
        return this.tier;
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
        return side != this.getFacing();
    }
    
    public double getDemandedEnergy() {
        return Math.min(this.capacity - this.energy, this.output);
    }
    
    public int getSinkTier() {
        return this.tier;
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        if (this.energy >= this.capacity) {
            return amount;
        }
        this.energy += amount;
        return 0.0;
    }
}
