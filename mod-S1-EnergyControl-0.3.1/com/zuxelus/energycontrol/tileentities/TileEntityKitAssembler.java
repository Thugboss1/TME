// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import com.zuxelus.energycontrol.blocks.KitAssembler;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.init.Items;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.info.Info;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.recipes.KitAssemblerRecipe;
import com.zuxelus.zlib.containers.EnergyStorage;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.hbm.interfaces.IConsumer;
import net.minecraftforge.energy.IEnergyStorage;
import ic2.api.energy.tile.IEnergySink;
import com.zuxelus.zlib.containers.slots.ISlotItemFilter;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityItemHandler;

@Optional.InterfaceList({ @Optional.Interface(modid = "ic2", iface = "ic2.api.energy.tile.IEnergySink"), @Optional.Interface(modid = "hbm", iface = "com.hbm.interfaces.IConsumer"), @Optional.Interface(modid = "thermalexpansion", iface = "cofh.redstoneflux.api.IEnergyReceiver") })
public class TileEntityKitAssembler extends TileEntityItemHandler implements ITickable, ITilePacketHandler, ISlotItemFilter, IEnergySink, IEnergyStorage, IConsumer, IEnergyReceiver
{
    public static final byte SLOT_INFO = 0;
    public static final byte SLOT_CARD1 = 1;
    public static final byte SLOT_ITEM = 2;
    public static final byte SLOT_CARD2 = 3;
    public static final byte SLOT_RESULT = 4;
    public static final byte SLOT_DISCHARGER = 5;
    public static final byte SLOT_TRANSFORMER = 6;
    private EnergyStorage storage;
    private int buffer;
    private static final int CONSUMPTION = 5;
    private int upgrades;
    private KitAssemblerRecipe recipe;
    private int recipeTime;
    public static final int CAPACITY = 5000;
    public static final int OUTPUT = 32;
    private double production;
    private boolean addedToEnet;
    private boolean active;
    
    public TileEntityKitAssembler() {
        super("tile.kit_assembler.name");
        this.storage = new EnergyStorage(5000, 32, 32, 0);
        this.addedToEnet = false;
        this.active = false;
        this.production = 0.0;
    }
    
    public double getEnergy() {
        return this.storage.getEnergyStored();
    }
    
    public int getEnergyFactor() {
        return Math.round(this.storage.getEnergyStored() * 52.0f / 5000.0f);
    }
    
    public double getProduction() {
        return this.production;
    }
    
    public int getProductionFactor() {
        if (this.recipeTime == 0) {
            return 0;
        }
        return (int)Math.round(this.production * 24.0 / this.recipeTime);
    }
    
    public int getRecipeTime() {
        if (this.recipe == null) {
            return 0;
        }
        return this.recipe.time;
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 4: {
                if (!tag.func_74764_b("slot") || !tag.func_74764_b("title")) {
                    break;
                }
                final ItemStack stack = this.func_70301_a(tag.func_74762_e("slot"));
                if (ItemCardMain.isCard(stack)) {
                    new ItemCardReader(stack).setTitle(tag.func_74779_i("title"));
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
                if (tag.func_74764_b("energy") && tag.func_74764_b("production")) {
                    this.storage.setEnergy(tag.func_74762_e("energy"));
                    this.production = tag.func_74769_h("production");
                }
                if (tag.func_74764_b("time")) {
                    this.recipeTime = tag.func_74762_e("time");
                    break;
                }
                this.recipeTime = 0;
                break;
            }
        }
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
        this.updateActive();
        tag.func_74757_a("active", this.active);
        return tag;
    }
    
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("energy")) {
            this.storage.setEnergy(tag.func_74762_e("energy"));
        }
        if (tag.func_74764_b("buffer")) {
            this.buffer = tag.func_74762_e("buffer");
        }
        if (tag.func_74764_b("production")) {
            this.production = tag.func_74769_h("production");
        }
        if (tag.func_74764_b("active")) {
            this.active = tag.func_74767_n("active");
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74768_a("energy", this.storage.getEnergyStored());
        tag.func_74768_a("buffer", this.buffer);
        tag.func_74780_a("production", this.production);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    @Optional.Method(modid = "ic2")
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
    
    @Optional.Method(modid = "ic2")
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
        this.handleDischarger(5);
        if (!this.active) {
            return;
        }
        final int energyNeeded = 5 * (int)Math.pow(2.0, this.upgrades);
        if (this.storage.getEnergyStored() >= energyNeeded) {
            this.storage.extractEnergy(energyNeeded, false);
            this.production += Math.pow(2.0, this.upgrades);
            if (this.recipe != null && this.production >= this.recipe.time) {
                final ItemStack stack1 = this.func_70301_a(1);
                final ItemStack stack2 = this.func_70301_a(2);
                final ItemStack stack3 = this.func_70301_a(3);
                final ItemStack result = this.func_70301_a(4);
                stack1.func_190918_g(this.recipe.count1);
                stack2.func_190918_g(this.recipe.count2);
                stack3.func_190918_g(this.recipe.count3);
                if (result.func_190926_b()) {
                    this.func_70299_a(4, this.recipe.output.func_77946_l());
                }
                else {
                    result.func_190917_f(this.recipe.output.func_190916_E());
                }
                this.production = 0.0;
                this.updateState();
            }
        }
        else {
            this.storage.setEnergy(0);
            this.production = 0.0;
            this.updateState();
        }
    }
    
    private void handleDischarger(final int slot) {
        int needed = Math.min(32 * (int)Math.pow(4.0, this.upgrades), this.storage.getMaxEnergyStored() - this.storage.getEnergyStored());
        if (needed <= 0) {
            return;
        }
        if (this.buffer > 0) {
            this.buffer -= this.storage.receiveEnergy(this.buffer, false);
        }
        needed = Math.min(32 * (int)Math.pow(4.0, this.upgrades), this.storage.getMaxEnergyStored() - this.storage.getEnergyStored());
        final ItemStack stack = this.func_70301_a(slot);
        if (!stack.func_190926_b() && needed > 0) {
            if (stack.func_77973_b().equals(Items.field_151129_at)) {
                this.buffer += 2000;
                this.buffer -= this.storage.receiveEnergy(this.buffer, false);
                this.func_70299_a(slot, new ItemStack(Items.field_151133_ar));
                return;
            }
            final IEnergyStorage stackStorage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (stackStorage != null) {
                if (this.storage.receiveEnergy(stackStorage.extractEnergy(needed, false), false) > 0) {
                    this.active = true;
                }
            }
            else if (CrossModLoader.isElectricItem(stack)) {
                final double old = this.storage.getEnergyStored();
                this.storage.receiveEnergy((int)CrossModLoader.dischargeItem(stack, needed, this.getSinkTier()), false);
                if (!this.active && this.storage.getEnergyStored() > old) {
                    this.func_70296_d();
                }
            }
        }
    }
    
    public void notifyBlockUpdate() {
        final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate, iblockstate, 2);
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
        final ItemStack stack = this.func_70301_a(6);
        this.upgrades = stack.func_190916_E();
        this.storage.setMax(32 * (int)Math.pow(4.0, this.upgrades));
        final int energyNeeded = 5 * (int)Math.pow(2.0, this.upgrades);
        if (this.storage.getEnergyStored() < energyNeeded) {
            return;
        }
        if (this.recipe == null) {
            final KitAssemblerRecipe newRecipe = KitAssemblerRecipe.findRecipe(this);
            if (newRecipe == null) {
                return;
            }
            this.recipe = newRecipe;
        }
        else if (!this.recipe.isSuitable(this)) {
            final KitAssemblerRecipe newRecipe = KitAssemblerRecipe.findRecipe(this);
            if (newRecipe == null) {
                this.recipe = null;
                return;
            }
            this.recipe = newRecipe;
        }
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
        if (!(block instanceof KitAssembler) || (boolean)iblockstate.func_177229_b((IProperty)KitAssembler.ACTIVE) == this.active) {
            return;
        }
        final IBlockState newState = block.func_176223_P().func_177226_a((IProperty)KitAssembler.field_185512_D, iblockstate.func_177229_b((IProperty)KitAssembler.field_185512_D)).func_177226_a((IProperty)KitAssembler.ACTIVE, (Comparable)this.active);
        this.field_145850_b.func_180501_a(this.field_174879_c, newState, 3);
    }
    
    public int func_70302_i_() {
        return 7;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.isItemValid(slot, stack);
    }
    
    @Override
    public boolean isItemValid(final int slot, final ItemStack stack) {
        switch (slot) {
            case 1:
            case 2:
            case 3: {
                return true;
            }
            case 0: {
                return ItemCardMain.isCard(stack);
            }
            case 5: {
                return stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null) != null || CrossModLoader.isElectricItem(stack) || stack.func_77973_b().equals(Items.field_151129_at);
            }
            case 6: {
                return stack.func_77969_a(CrossModLoader.getCrossMod("ic2").getItemStack("transformer"));
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
        return true;
    }
    
    public double getDemandedEnergy() {
        return Math.max(0, this.storage.getMaxEnergyStored() - this.storage.getEnergyStored());
    }
    
    public int getSinkTier() {
        return 1 + this.upgrades;
    }
    
    public double injectEnergy(final EnumFacing directionFrom, double amount, final double voltage) {
        double left = 0.0;
        final int input = 32 * (int)Math.pow(4.0, this.upgrades);
        if (amount > input) {
            left = amount - input;
            amount = input;
        }
        left += amount - this.storage.receiveEnergy((int)amount, false);
        return left;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public <T> T getCapability(final Capability<T> cap, final EnumFacing side) {
        if (cap == CapabilityEnergy.ENERGY) {
            return (T)this;
        }
        return super.getCapability(cap, side);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        final int energyReceived = Math.min(5000 - this.getEnergyStored(), Math.min(32, maxReceive));
        return this.storage.receiveEnergy(energyReceived, simulate);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return this.storage.getEnergyStored();
    }
    
    public int getMaxEnergyStored() {
        return this.storage.getMaxEnergyStored();
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return true;
    }
    
    public long getMaxPower() {
        return this.storage.getMaxEnergyStored();
    }
    
    public long getPower() {
        return this.storage.getEnergyStored();
    }
    
    public void setPower(final long energyReceived) {
        this.storage.setEnergy((int)energyReceived);
    }
    
    public int getEnergyStored(final EnumFacing side) {
        return this.storage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing side) {
        return this.storage.getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing side) {
        return true;
    }
    
    public int receiveEnergy(final EnumFacing side, final int maxReceive, final boolean simulate) {
        final int energyReceived = Math.min(5000 - this.getEnergyStored(), Math.min(32, maxReceive));
        return this.storage.receiveEnergy(energyReceived, simulate);
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        if (side == EnumFacing.UP) {
            return new int[] { 1, 2, 3 };
        }
        if (side == EnumFacing.DOWN) {
            return new int[] { 4 };
        }
        return super.func_180463_a(side);
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return side == EnumFacing.UP && (slot == 1 || slot == 2 || slot == 3);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return side == EnumFacing.DOWN && slot == 4;
    }
}
