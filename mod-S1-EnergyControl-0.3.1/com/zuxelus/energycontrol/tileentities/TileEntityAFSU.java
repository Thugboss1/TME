// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.util.EnumFacing;
import ic2.api.item.IElectricItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Optional;
import ic2.api.tile.IEnergyStorage;
import net.minecraft.util.ITickable;

@Optional.InterfaceList({ @Optional.Interface(modid = "galacticraftcore", iface = "micdoodle8.mods.galacticraft.api.power.IEnergyHandlerGC"), @Optional.Interface(modid = "galacticraftcore", iface = "micdoodle8.mods.galacticraft.api.transmission.tile.IElectrical") })
public class TileEntityAFSU extends TileEntityEnergyStorage implements ITickable, IEnergyStorage
{
    public static final int TIER = 5;
    public static final int CAPACITY = 400000000;
    public static final int OUTPUT = 8192;
    public static final int SLOT_CHARGER = 0;
    public static final int SLOT_DISCHARGER = 1;
    private byte redstoneMode;
    private boolean poweredBlock;
    
    public TileEntityAFSU() {
        super("tile.afsu.name", 5, 8192, 400000000);
        this.redstoneMode = 0;
    }
    
    public byte getRedstoneMode() {
        return this.redstoneMode;
    }
    
    public void setRedstoneMode(final byte value) {
        final byte old = this.redstoneMode;
        this.redstoneMode = value;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && this.redstoneMode != old) {
            this.notifyBlockUpdate();
        }
    }
    
    public boolean getPowered() {
        return this.poweredBlock;
    }
    
    protected boolean shouldEmitRedstone() {
        switch (this.redstoneMode) {
            case 1: {
                return this.energy >= this.capacity - this.output * 20.0;
            }
            case 2: {
                return this.energy > this.output && this.energy < this.capacity - this.output;
            }
            case 3: {
                return this.energy < this.capacity - this.output;
            }
            case 4: {
                return this.energy < this.output;
            }
            default: {
                return false;
            }
        }
    }
    
    protected boolean shouldEmitEnergy() {
        final boolean redstone = this.field_145850_b.func_175640_z(this.field_174879_c);
        if (this.redstoneMode == 5) {
            return !redstone;
        }
        return this.redstoneMode != 6 || !redstone || this.energy > this.capacity - this.output * 20.0;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("value")) {
                    this.setRedstoneMode((byte)tag.func_74769_h("value"));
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
                    this.energy = tag.func_74769_h("value");
                    break;
                }
                break;
            }
        }
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        this.allowEmit = this.shouldEmitEnergy();
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        this.setRedstoneMode(tag.func_74771_c("redstoneMode"));
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74774_a("redstoneMode", this.redstoneMode);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.onLoad();
        this.handleDischarger(1);
        this.handleCharger(0);
        this.updateState();
    }
    
    public void updateState() {
        final boolean old = this.poweredBlock;
        this.poweredBlock = this.shouldEmitRedstone();
        if (!this.field_145850_b.field_72995_K && (this.poweredBlock != old || this.allowEmit != this.shouldEmitEnergy())) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (this.poweredBlock != old) {
                this.field_145850_b.func_175685_c(this.field_174879_c, state.func_177230_c(), false);
            }
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public int func_70302_i_() {
        return 2;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IElectricItem)) {
            return false;
        }
        final IElectricItem item = (IElectricItem)stack.func_77973_b();
        return (item.canProvideEnergy(stack) || slot == 0) && item.getTier(stack) <= 5;
    }
    
    public int getStored() {
        return (int)this.getEnergy();
    }
    
    public void setStored(final int energy) {
    }
    
    public int addEnergy(int amount) {
        amount = (int)Math.min(this.capacity - this.energy, amount);
        this.energy += amount;
        return amount;
    }
    
    public int getCapacity() {
        return (int)this.capacity;
    }
    
    public double getOutputEnergyUnitsPerTick() {
        return 8192.0;
    }
    
    public boolean isTeleporterCompatible(final EnumFacing side) {
        return true;
    }
}
