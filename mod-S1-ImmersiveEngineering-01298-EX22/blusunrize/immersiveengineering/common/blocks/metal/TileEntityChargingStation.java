// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorageAdvanced;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityChargingStation extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IIEInventory, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IComparatorOverride, IEBlockInterfaces.IPlayerInteraction
{
    public FluxStorageAdvanced energyStorage;
    public EnumFacing facing;
    public NonNullList<ItemStack> inventory;
    private boolean charging;
    public int comparatorOutput;
    EnergyHelper.IEForgeEnergyWrapper wrapperDown;
    EnergyHelper.IEForgeEnergyWrapper wrapperDir;
    IItemHandler insertionHandler;
    
    public TileEntityChargingStation() {
        this.energyStorage = new FluxStorageAdvanced(32000);
        this.facing = EnumFacing.NORTH;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.charging = true;
        this.comparatorOutput = 0;
        this.wrapperDown = new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.DOWN);
        this.wrapperDir = new EnergyHelper.IEForgeEnergyWrapper(this, this.facing.func_176734_d());
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(1, this);
    }
    
    public void func_73660_a() {
        if (EnergyHelper.isFluxItem((ItemStack)this.inventory.get(0))) {
            if (this.field_145850_b.field_72995_K && this.charging) {
                float charge = 0.0f;
                final float max = (float)EnergyHelper.getMaxEnergyStored((ItemStack)this.inventory.get(0));
                if (max > 0.0f) {
                    charge = EnergyHelper.getEnergyStored((ItemStack)this.inventory.get(0)) / max;
                }
                for (int i = 0; i < 3; ++i) {
                    final long time = this.field_145850_b.func_82737_E();
                    if (charge >= 1.0f || (time % 12L >= i * 4 && time % 12L <= i * 4 + 2)) {
                        final int shift = i - 1;
                        final double x = this.func_174877_v().func_177958_n() + 0.5 + ((this.facing == EnumFacing.WEST) ? -0.46875 : ((this.facing == EnumFacing.EAST) ? 0.46875 : ((this.facing == EnumFacing.NORTH) ? (-0.1875 * shift) : (0.1875 * shift))));
                        final double y = this.func_174877_v().func_177956_o() + 0.25;
                        final double z = this.func_174877_v().func_177952_p() + 0.5 + ((this.facing == EnumFacing.NORTH) ? -0.46875 : ((this.facing == EnumFacing.SOUTH) ? 0.46875 : ((this.facing == EnumFacing.EAST) ? (-0.1875 * shift) : (0.1875 * shift))));
                        ImmersiveEngineering.proxy.spawnRedstoneFX(this.field_145850_b, x, y, z, 0.25, 0.25, 0.25, 0.5f, 1.0f - charge, charge, 0.0f);
                    }
                }
            }
            else if (this.charging) {
                if (this.energyStorage.getEnergyStored() == 0) {
                    this.charging = false;
                    this.markContainingBlockForUpdate(null);
                    return;
                }
                if (EnergyHelper.isFluxItem((ItemStack)this.inventory.get(0))) {
                    int stored = EnergyHelper.getEnergyStored((ItemStack)this.inventory.get(0));
                    final int max2 = EnergyHelper.getMaxEnergyStored((ItemStack)this.inventory.get(0));
                    final int space = max2 - stored;
                    if (space > 0) {
                        final int energyDec = 10 * stored / max2;
                        final int insert = Math.min(space, Math.max(this.energyStorage.getAverageInsertion(), Config.IEConfig.Machines.charger_consumption));
                        int accepted = Math.min(EnergyHelper.insertFlux((ItemStack)this.inventory.get(0), insert, true), this.energyStorage.extractEnergy(insert, true));
                        if ((accepted = this.energyStorage.extractEnergy(accepted, false)) > 0) {
                            stored += EnergyHelper.insertFlux((ItemStack)this.inventory.get(0), accepted, false);
                        }
                        final int energyDecNew = 10 * stored / max2;
                        if (energyDec != energyDecNew) {
                            this.markContainingBlockForUpdate(null);
                        }
                    }
                }
            }
            else if (this.energyStorage.getEnergyStored() >= this.energyStorage.getMaxEnergyStored() * 0.95) {
                this.charging = true;
                this.markContainingBlockForUpdate(null);
            }
        }
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 32L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x1F)) {
            float charge = 0.0f;
            if (EnergyHelper.isFluxItem((ItemStack)this.inventory.get(0))) {
                final float max = (float)EnergyHelper.getMaxEnergyStored((ItemStack)this.inventory.get(0));
                if (max > 0.0f) {
                    charge = EnergyHelper.getEnergyStored((ItemStack)this.inventory.get(0)) / max;
                }
            }
            final int j = (int)(15.0f * charge);
            if (j != this.comparatorOutput) {
                this.comparatorOutput = j;
                this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
            }
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.readFromNBT(nbt);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.inventory.set(0, (Object)new ItemStack(nbt.func_74775_l("inventory")));
        this.charging = nbt.func_74767_n("charging");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.writeToNBT(nbt);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("charging", this.charging);
        if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
            nbt.func_74782_a("inventory", (NBTBase)((ItemStack)this.inventory.get(0)).func_77955_b(new NBTTagCompound()));
        }
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (facing == EnumFacing.DOWN || facing == this.facing.func_176734_d()) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing == EnumFacing.DOWN) {
            return this.wrapperDown;
        }
        if (facing == this.facing.func_176734_d()) {
            if (this.wrapperDir.side != this.facing.func_176734_d()) {
                this.wrapperDir = new EnergyHelper.IEForgeEnergyWrapper(this, this.facing.func_176734_d());
            }
            return this.wrapperDir;
        }
        return null;
    }
    
    public int getComparatorInputOverride() {
        return this.comparatorOutput;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    public float[] getBlockBounds() {
        return new float[] { (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.0f : 0.125f, 0.0f, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.0f : 0.125f, (this.facing.func_176740_k() == EnumFacing.Axis.X) ? 1.0f : 0.875f, 1.0f, (this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 1.0f : 0.875f };
    }
    
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return EnergyHelper.isFluxItem(stack);
    }
    
    public int getSlotLimit(final int slot) {
        return 1;
    }
    
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.insertionHandler;
        }
        return super.getCapability(capability, facing);
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (EnergyHelper.isFluxItem(heldItem)) {
            final ItemStack stored = ((ItemStack)this.inventory.get(0)).func_190926_b() ? ItemStack.field_190927_a : ((ItemStack)this.inventory.get(0)).func_77946_l();
            this.inventory.set(0, (Object)heldItem.func_77946_l());
            player.func_184611_a(hand, stored);
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            return true;
        }
        if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
            if (!this.field_145850_b.field_72995_K) {
                player.func_70099_a(((ItemStack)this.inventory.get(0)).func_77946_l(), 0.5f);
            }
            this.inventory.set(0, (Object)ItemStack.field_190927_a);
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
}
