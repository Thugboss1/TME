// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import com.zuxelus.energycontrol.blocks.SeedAnalyzer;
import net.minecraft.block.state.IBlockState;
import ic2.api.item.IC2Items;
import net.minecraft.item.ItemStack;
import ic2.api.crops.ICropSeed;
import ic2.api.item.ElectricItem;
import ic2.api.item.IElectricItem;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.info.Info;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.energy.tile.IEnergySink;
import com.zuxelus.zlib.containers.slots.ISlotItemFilter;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityInventory;

public class TileEntitySeedAnalyzer extends TileEntityInventory implements ITickable, ITilePacketHandler, ISlotItemFilter, IEnergySink
{
    public static final byte SLOT_IN = 0;
    public static final byte SLOT_OUT = 1;
    public static final byte SLOT_DISCHARGER = 2;
    private static final double CONSUMPTION = 5.0;
    public static final int TIER = 1;
    public static final int CAPACITY = 10000;
    public static final int[] COST_TO_UPGRADE;
    private double energy;
    private double production;
    private int productionMax;
    private boolean addedToEnet;
    private boolean active;
    
    public TileEntitySeedAnalyzer() {
        super("tile.seed_analyzer.name");
        this.addedToEnet = false;
        this.active = false;
        this.energy = 0.0;
        this.production = 0.0;
        this.productionMax = 0;
    }
    
    public double getEnergy() {
        return this.energy;
    }
    
    public int getEnergyFactor() {
        return (int)Math.round(this.energy / 10000.0 * 14.0);
    }
    
    public double getProduction() {
        return this.production;
    }
    
    public int getProductionMax() {
        return this.productionMax;
    }
    
    public int getProductionFactor() {
        return (int)Math.round(this.production / this.productionMax * 24.0);
    }
    
    public boolean getActive() {
        return this.active;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("energy") && tag.func_74764_b("production") && tag.func_74764_b("productionMax")) {
                    this.energy = tag.func_74769_h("energy");
                    this.production = tag.func_74769_h("production");
                    this.productionMax = tag.func_74762_e("productionMax");
                    break;
                }
                break;
            }
        }
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        NBTTagCompound tag = new NBTTagCompound();
        tag = this.writeProperties(tag);
        tag.func_74757_a("active", this.active);
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        this.updateActive();
        tag.func_74757_a("active", this.active);
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("energy")) {
            this.energy = tag.func_74769_h("energy");
        }
        if (tag.func_74764_b("production")) {
            this.production = tag.func_74769_h("production");
        }
        if (tag.func_74764_b("productionMax")) {
            this.productionMax = tag.func_74762_e("productionMax");
        }
        if (tag.func_74764_b("active")) {
            this.active = tag.func_74767_n("active");
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74780_a("energy", this.energy);
        tag.func_74780_a("production", this.production);
        tag.func_74768_a("productionMax", this.productionMax);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void onLoad() {
        if (!this.addedToEnet && !this.field_145850_b.field_72995_K && Info.isIc2Available()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
            this.addedToEnet = true;
            this.updateActive();
        }
    }
    
    public void func_145843_s() {
        this.onChunkUnload();
        super.func_145843_s();
    }
    
    public void onChunkUnload() {
        if (this.addedToEnet && !this.field_145850_b.field_72995_K && Info.isIc2Available()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
            this.addedToEnet = false;
        }
    }
    
    public void func_73660_a() {
        if (!this.addedToEnet) {
            this.onLoad();
        }
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final ItemStack stack = this.func_70301_a(2);
        if (!stack.func_190926_b() && this.energy < 10000.0 && stack.func_77973_b() instanceof IElectricItem) {
            final IElectricItem ielectricitem = (IElectricItem)stack.func_77973_b();
            final double old = this.energy;
            if (ielectricitem.canProvideEnergy(stack)) {
                this.energy += ElectricItem.manager.discharge(stack, 10000.0 - this.energy, 1, false, false, false);
            }
            if (old == 0.0 && this.energy >= 5.0) {
                this.updateState();
            }
        }
        if (!this.active) {
            return;
        }
        if (this.energy < 5.0) {
            this.energy = 0.0;
            this.production = 0.0;
            this.updateState();
            return;
        }
        if (this.productionMax > 0) {
            this.energy -= 5.0;
            this.production += 5.0;
            if (this.production >= this.productionMax) {
                final ItemStack seed = this.func_70301_a(0);
                ((ICropSeed)seed.func_77973_b()).incrementScannedFromStack(seed);
                this.func_70299_a(1, seed);
                this.func_70299_a(0, ItemStack.field_190927_a);
                this.production = 0.0;
                this.productionMax = 0;
                this.updateState();
            }
        }
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K) {
            return;
        }
        this.updateState();
    }
    
    private void updateActive() {
        this.active = false;
        this.productionMax = 0;
        if (this.energy < 5.0) {
            return;
        }
        final ItemStack out = this.func_70301_a(1);
        if (!out.func_190926_b()) {
            return;
        }
        final ItemStack stack = this.func_70301_a(0);
        if (stack.func_190926_b() || stack.func_77973_b() != IC2Items.getItem("crop_seed_bag").func_77973_b()) {
            return;
        }
        final int level = ((ICropSeed)stack.func_77973_b()).getScannedFromStack(stack);
        if (level == 4) {
            this.func_70299_a(1, this.func_70301_a(0));
            this.func_70299_a(0, ItemStack.field_190927_a);
            final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate, iblockstate, 2);
            return;
        }
        this.productionMax = TileEntitySeedAnalyzer.COST_TO_UPGRADE[level];
        this.active = true;
    }
    
    private void updateState() {
        final boolean old = this.active;
        this.updateActive();
        if (this.active == old) {
            return;
        }
        this.production = 0.0;
        final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
        final Block block = iblockstate.func_177230_c();
        if (!(block instanceof SeedAnalyzer) || (boolean)iblockstate.func_177229_b((IProperty)SeedAnalyzer.ACTIVE) == this.active) {
            return;
        }
        final IBlockState newState = block.func_176223_P().func_177226_a((IProperty)SeedAnalyzer.field_185512_D, iblockstate.func_177229_b((IProperty)SeedAnalyzer.field_185512_D)).func_177226_a((IProperty)SeedAnalyzer.ACTIVE, (Comparable)this.active);
        this.field_145850_b.func_180501_a(this.field_174879_c, newState, 3);
    }
    
    public int func_70302_i_() {
        return 3;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int index, final ItemStack stack) {
        switch (index) {
            case 0: {
                return stack.func_77973_b() == IC2Items.getItem("crop_seed_bag").func_77973_b();
            }
            case 2: {
                return stack.func_77973_b() instanceof IElectricItem && ((IElectricItem)stack.func_77973_b()).getTier(stack) <= 1;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return new int[] { 0, 1, 2 };
    }
    
    @Override
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return slot == 0 && side == EnumFacing.UP && stack.func_77973_b() == IC2Items.getItem("crop_seed_bag").func_77973_b();
    }
    
    @Override
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        if (slot != 1 || side == EnumFacing.UP) {
            return false;
        }
        final ItemStack crop = this.func_70301_a(slot);
        if (crop.func_190926_b() || crop.func_77973_b() != IC2Items.getItem("crop_seed_bag").func_77973_b()) {
            return false;
        }
        final ICropSeed seed = (ICropSeed)crop.func_77973_b();
        if (side == EnumFacing.DOWN) {
            return seed.getScannedFromStack(crop) == 4;
        }
        return seed.getScannedFromStack(crop) < 4;
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
        return true;
    }
    
    public double getDemandedEnergy() {
        return Math.max(0.0, 10000.0 - this.energy);
    }
    
    public int getSinkTier() {
        return 1;
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        final double old = this.energy;
        this.energy += amount;
        double left = 0.0;
        if (this.energy > 10000.0) {
            left = this.energy - 10000.0;
            this.energy = 10000.0;
        }
        if (this.energy >= 5.0 && old < 5.0 && !this.field_145850_b.field_72995_K) {
            this.updateState();
        }
        return left;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    static {
        COST_TO_UPGRADE = new int[] { 10, 90, 900, 9000 };
    }
}
