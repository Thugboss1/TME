// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.tile;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import thelm.packagedauto.energy.EnergyStorage;
import thelm.packagedauto.inventory.InventoryTileBase;
import thelm.packagedauto.client.gui.IGuiProvider;
import net.minecraft.world.IWorldNameable;
import net.minecraft.tileentity.TileEntity;

public abstract class TileBase extends TileEntity implements IWorldNameable, IGuiProvider
{
    protected InventoryTileBase inventory;
    protected EnergyStorage energyStorage;
    public String customName;
    protected UUID ownerUUID;
    @Deprecated
    protected int placerID;
    
    public TileBase() {
        this.inventory = new InventoryTileBase(this, 0);
        this.energyStorage = new EnergyStorage(this, 0);
        this.customName = "";
        this.ownerUUID = null;
        this.placerID = -1;
    }
    
    public InventoryTileBase getInventory() {
        return this.inventory;
    }
    
    public void setInventory(final InventoryTileBase inventory) {
        this.inventory = inventory;
    }
    
    public EnergyStorage getEnergyStorage() {
        return this.energyStorage;
    }
    
    public void setEnergyStorage(final EnergyStorage energyStorage) {
        this.energyStorage = energyStorage;
    }
    
    public void setOwner(final EntityPlayer owner) {
        this.ownerUUID = owner.func_110124_au();
    }
    
    public UUID getOwnerUUID() {
        return this.ownerUUID;
    }
    
    protected abstract String getLocalizedName();
    
    public String func_70005_c_() {
        return this.customName.isEmpty() ? this.getLocalizedName() : this.customName;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public boolean func_145818_k_() {
        return !this.customName.isEmpty();
    }
    
    public void setCustomName(final String name) {
        if (!name.isEmpty()) {
            this.customName = name;
        }
    }
    
    public int getComparatorSignal() {
        return ItemHandlerHelper.calcRedstoneFromInventory((IItemHandler)this.inventory.getWrapperForDirection(null));
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readSyncNBT(nbt);
        this.inventory.readFromNBT(nbt);
        this.energyStorage.readFromNBT(nbt);
        this.ownerUUID = null;
        if (nbt.func_186855_b("OwnerUUID")) {
            this.ownerUUID = nbt.func_186857_a("OwnerUUID");
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.writeSyncNBT(nbt);
        this.inventory.writeToNBT(nbt);
        this.energyStorage.writeToNBT(nbt);
        if (this.ownerUUID != null) {
            nbt.func_186854_a("OwnerUUID", this.ownerUUID);
        }
        return nbt;
    }
    
    public void readSyncNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("Name")) {
            this.customName = nbt.func_74779_i("Name");
        }
    }
    
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbt) {
        if (!this.customName.isEmpty()) {
            nbt.func_74778_a("Name", this.customName);
        }
        return nbt;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readSyncNBT(pkt.func_148857_g());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, -10, this.func_189517_E_());
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        this.readSyncNBT(tag);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = super.func_189517_E_();
        nbt.func_82580_o("ForgeData");
        nbt.func_82580_o("ForgeCaps");
        this.writeSyncNBT(nbt);
        return nbt;
    }
    
    public void syncTile(final boolean rerender) {
        if (this.field_145850_b != null && this.field_145850_b.func_175667_e(this.field_174879_c)) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2 + (rerender ? 4 : 0));
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (capability == CapabilityEnergy.ENERGY && this.energyStorage.getMaxEnergyStored() > 0) || super.hasCapability((Capability)capability, from);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.inventory.getWrapperForDirection(facing);
        }
        if (capability == CapabilityEnergy.ENERGY && this.energyStorage.getMaxEnergyStored() > 0) {
            return (T)this.energyStorage;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
