// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.item.ItemStack;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import ic2.api.info.Info;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;

public class TileEntityEnergyCounter extends TileEntityEnergyStorage
{
    private static final int BASE_PACKET_SIZE = 32;
    private boolean init;
    protected int updateTicker;
    protected int tickRate;
    public double counter;
    
    public TileEntityEnergyCounter() {
        super("tile.energy_counter.name", 1, 32, 64);
        this.counter = 0.0;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("value")) {
                    this.counter = tag.func_74762_e("value");
                    break;
                }
                break;
            }
        }
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("value")) {
                    this.counter = tag.func_74769_h("value");
                    break;
                }
                break;
            }
        }
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        NBTTagCompound tag = new NBTTagCompound();
        tag = this.writeProperties(tag);
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        this.counter = tag.func_74769_h("counter");
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74780_a("counter", this.counter);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    @Override
    public void onLoad() {
        super.onLoad();
        if (!this.init) {
            this.init = true;
            this.refreshData();
        }
    }
    
    @Override
    public void drawEnergy(final double amount) {
        super.drawEnergy(amount);
        this.counter += amount;
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.refreshData();
    }
    
    private void refreshData() {
        int upgradeCountTransormer = 0;
        final ItemStack stack = this.func_70301_a(0);
        if (!stack.func_190926_b() && stack.func_77969_a(CrossModLoader.getCrossMod("ic2").getItemStack("transformer"))) {
            upgradeCountTransormer = stack.func_190916_E();
        }
        upgradeCountTransormer = Math.min(upgradeCountTransormer, 4);
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            this.output = 32 * (int)Math.pow(4.0, upgradeCountTransormer);
            this.capacity = this.output * 2;
            this.tier = upgradeCountTransormer + 1;
            if (Info.isIc2Available()) {
                if (this.addedToEnet) {
                    final EnergyTileUnloadEvent event = new EnergyTileUnloadEvent((IEnergyTile)this);
                    MinecraftForge.EVENT_BUS.post((Event)event);
                }
                this.addedToEnet = false;
                final EnergyTileLoadEvent event2 = new EnergyTileLoadEvent((IEnergyTile)this);
                MinecraftForge.EVENT_BUS.post((Event)event2);
                this.addedToEnet = true;
            }
        }
    }
    
    public int func_70302_i_() {
        return 1;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int slotIndex, final ItemStack stack) {
        return stack.func_77969_a(CrossModLoader.getCrossMod("ic2").getItemStack("transformer"));
    }
    
    @Override
    public double getOfferedEnergy() {
        return this.allowEmit ? ((this.energy >= this.output) ? this.output : this.energy) : 0.0;
    }
}
