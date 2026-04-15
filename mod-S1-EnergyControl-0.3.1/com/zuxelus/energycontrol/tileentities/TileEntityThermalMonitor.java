// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.blocks.RemoteThermalMonitor;
import com.zuxelus.energycontrol.blocks.ThermalMonitor;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.EnergyControlConfig;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityInventory;

public class TileEntityThermalMonitor extends TileEntityInventory implements ITickable, ITilePacketHandler
{
    private int heatLevel;
    private boolean invertRedstone;
    protected int status;
    private boolean poweredBlock;
    protected int updateTicker;
    protected int tickRate;
    
    public TileEntityThermalMonitor() {
        super("tile.thermal_monitor.name");
        this.invertRedstone = false;
        this.heatLevel = 500;
        this.updateTicker = 0;
        this.tickRate = EnergyControlConfig.thermalMonitorRefreshPeriod;
        this.status = -1;
    }
    
    public int getHeatLevel() {
        return this.heatLevel;
    }
    
    public void setHeatLevel(final int value) {
        final int old = this.heatLevel;
        this.heatLevel = value;
        if (!this.field_145850_b.field_72995_K && this.heatLevel != old) {
            this.notifyBlockUpdate();
        }
    }
    
    public boolean getInvertRedstone() {
        return this.invertRedstone;
    }
    
    public void setInvertRedstone(final boolean value) {
        final boolean old = this.invertRedstone;
        this.invertRedstone = value;
        if (!this.field_145850_b.field_72995_K && this.invertRedstone != old) {
            this.notifyBlockUpdate();
        }
    }
    
    public int getStatus() {
        return this.status;
    }
    
    public void setStatus(final int newStatus) {
        this.status = newStatus;
    }
    
    public boolean getPowered() {
        return this.poweredBlock;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("value")) {
                    this.setHeatLevel(tag.func_74762_e("value"));
                    break;
                }
                break;
            }
            case 2: {
                if (tag.func_74764_b("value")) {
                    this.setInvertRedstone(tag.func_74762_e("value") == 1);
                    break;
                }
                break;
            }
        }
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        tag.func_74768_a("status", this.status);
        tag.func_74757_a("poweredBlock", this.poweredBlock);
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("heatLevel")) {
            this.heatLevel = tag.func_74762_e("heatLevel");
        }
        if (tag.func_74764_b("invert")) {
            this.invertRedstone = tag.func_74767_n("invert");
        }
        if (tag.func_74764_b("status")) {
            this.setStatus(tag.func_74762_e("status"));
        }
        if (tag.func_74764_b("poweredBlock")) {
            this.poweredBlock = tag.func_74767_n("poweredBlock");
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74768_a("heatLevel", this.heatLevel);
        tag.func_74757_a("invert", this.invertRedstone);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void func_145843_s() {
        this.field_145850_b.func_175685_c(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c(), false);
        super.func_145843_s();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.updateTicker-- > 0) {
            return;
        }
        this.updateTicker = this.tickRate;
        this.checkStatus();
    }
    
    protected void checkStatus() {
        final int heat = CrossModLoader.getHeat(this.field_145850_b, this.field_174879_c);
        final int newStatus = (heat == -1) ? -2 : ((heat >= this.heatLevel) ? 1 : 0);
        if (newStatus != this.status) {
            this.status = newStatus;
            this.notifyBlockUpdate();
            this.field_145850_b.func_175685_c(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c(), false);
        }
    }
    
    public void notifyBlockUpdate() {
        final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
        final Block block = iblockstate.func_177230_c();
        if (block instanceof ThermalMonitor || block instanceof RemoteThermalMonitor) {
            final boolean newValue = this.status >= 0 && ((this.status == 1) ? (!this.invertRedstone) : this.invertRedstone);
            if (this.poweredBlock != newValue) {
                this.poweredBlock = newValue;
                this.field_145850_b.func_175685_c(this.field_174879_c, block, false);
            }
            this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate, iblockstate, 2);
        }
    }
    
    protected boolean hasRotation() {
        return true;
    }
    
    public int func_70302_i_() {
        return 0;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
}
