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
import net.minecraft.util.ITickable;

public class TileEntityAverageCounter extends TileEntityEnergyStorage implements ITickable
{
    private static final int BASE_PACKET_SIZE = 32;
    protected static final int DATA_POINTS = 220;
    private boolean init;
    protected double[] data;
    protected int index;
    protected int updateTicker;
    protected int tickRate;
    protected short prevPeriod;
    public short period;
    protected double clientAverage;
    
    public TileEntityAverageCounter() {
        super("tile.average_counter.name", 1, 32, 64);
        this.clientAverage = -1.0;
        this.data = new double[220];
        this.index = 0;
        this.tickRate = 20;
        this.updateTicker = this.tickRate;
        final short n = 1;
        this.period = n;
        this.prevPeriod = n;
    }
    
    public double getClientAverage() {
        if (this.clientAverage == -1.0) {
            return this.getAverage();
        }
        return this.clientAverage;
    }
    
    private double getAverage() {
        final int start = 220 + this.index - this.period * 20;
        double sum = 0.0;
        for (int i = 0; i < this.period * 20; ++i) {
            sum += this.data[(start + i) % 220];
        }
        return this.clientAverage = sum / this.period / 20.0;
    }
    
    private void setPeriod(final short p) {
        this.period = p;
        if (!this.field_145850_b.field_72995_K && this.prevPeriod != this.period) {
            this.notifyBlockUpdate();
        }
        this.prevPeriod = this.period;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (!tag.func_74764_b("value")) {
                    break;
                }
                final int event = tag.func_74762_e("value");
                if (event == 0) {
                    for (int i = 0; i < 220; ++i) {
                        this.data[i] = 0.0;
                    }
                    this.updateTicker = this.tickRate;
                    this.index = 0;
                    break;
                }
                this.setPeriod((short)event);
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
                    this.clientAverage = tag.func_74769_h("value");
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
        this.index = tag.func_74762_e("dataIndex");
        this.updateTicker = tag.func_74762_e("updateTicker");
        final short func_74765_d = tag.func_74765_d("period");
        this.period = func_74765_d;
        this.prevPeriod = func_74765_d;
        for (int i = 0; i < 220; ++i) {
            this.data[i] = tag.func_74769_h("point-" + i);
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74768_a("dataIndex", this.index);
        tag.func_74768_a("updateTicker", this.updateTicker);
        tag.func_74777_a("period", this.period);
        for (int i = 0; i < 220; ++i) {
            tag.func_74780_a("point-" + i, this.data[i]);
        }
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
        final double[] data = this.data;
        final int index = this.index;
        data[index] += amount;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.index = (this.index + 1) % 220;
        this.data[this.index] = 0.0;
        this.getAverage();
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
