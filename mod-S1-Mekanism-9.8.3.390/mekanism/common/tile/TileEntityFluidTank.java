// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.fluids.FluidTankInfo;
import javax.annotation.Nullable;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.base.FluidHandlerWrapper;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.api.TileNetworkList;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.InventoryUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.common.util.LangUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.common.Mekanism;
import mekanism.common.tier.BaseTier;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.component.TileComponentSecurity;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tier.FluidTankTier;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITieredTile;
import mekanism.common.base.ITierUpgradeable;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ITankManager;
import mekanism.common.base.IFluidContainerManager;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.api.IConfigurable;
import mekanism.common.base.IActiveState;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityFluidTank extends TileEntityContainerBlock implements IActiveState, IConfigurable, IFluidHandlerWrapper, ISustainedTank, IFluidContainerManager, ITankManager, ISecurityTile, ITierUpgradeable, ITieredTile, IComparatorSupport
{
    public boolean isActive;
    public boolean clientActive;
    public FluidTank fluidTank;
    public FluidContainerUtils.ContainerEditMode editMode;
    public FluidTankTier tier;
    public int updateDelay;
    public int prevAmount;
    public int valve;
    public FluidStack valveFluid;
    public float prevScale;
    public boolean needsPacket;
    public int currentRedstoneLevel;
    public TileComponentSecurity securityComponent;
    
    public TileEntityFluidTank() {
        super("FluidTank");
        this.editMode = FluidContainerUtils.ContainerEditMode.BOTH;
        this.tier = FluidTankTier.BASIC;
        this.securityComponent = new TileComponentSecurity(this);
        this.fluidTank = new FluidTank(this.tier.getStorage());
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public boolean upgrade(final BaseTier upgradeTier) {
        if (upgradeTier.ordinal() != this.tier.ordinal() + 1) {
            return false;
        }
        this.tier = FluidTankTier.values()[upgradeTier.ordinal()];
        this.fluidTank.setCapacity(this.tier.getStorage());
        Mekanism.packetHandler.sendUpdatePacket(this);
        this.func_70296_d();
        return true;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return false;
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K) {
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    this.isActive = this.clientActive;
                    MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
                }
            }
            final float targetScale = ((this.fluidTank.getFluid() != null) ? this.fluidTank.getFluid().amount : 0) / (float)this.fluidTank.getCapacity();
            if (Math.abs(this.prevScale - targetScale) > 0.01) {
                this.prevScale = (9.0f * this.prevScale + targetScale) / 10.0f;
            }
        }
        else {
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    this.needsPacket = true;
                }
            }
            if (this.valve > 0) {
                --this.valve;
                if (this.valve == 0) {
                    this.valveFluid = null;
                    this.needsPacket = true;
                }
            }
            if (this.fluidTank.getFluidAmount() != this.prevAmount) {
                MekanismUtils.saveChunk(this);
                this.needsPacket = true;
            }
            this.prevAmount = this.fluidTank.getFluidAmount();
            if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
                this.manageInventory();
            }
            if (this.isActive) {
                this.activeEmit();
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.func_70296_d();
                this.currentRedstoneLevel = newRedstoneLevel;
            }
            if (this.needsPacket) {
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
            this.needsPacket = false;
        }
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("tile.FluidTank" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    private void activeEmit() {
        if (this.fluidTank.getFluid() != null) {
            final TileEntity tileEntity = Coord4D.get(this).offset(EnumFacing.DOWN).getTileEntity((IBlockAccess)this.field_145850_b);
            if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, (Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP)) {
                final IFluidHandler handler = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP);
                final FluidStack toDrain = new FluidStack(this.fluidTank.getFluid(), Math.min(this.tier.getOutput(), this.fluidTank.getFluidAmount()));
                this.fluidTank.drain(handler.fill(toDrain, true), this.tier != FluidTankTier.CREATIVE);
            }
        }
    }
    
    private void manageInventory() {
        if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
            final FluidStack ret = FluidContainerUtils.handleContainerItem(this, this.inventory, this.editMode, this.fluidTank.getFluid(), this.getCurrentNeeded(), 0, 1, null);
            if (ret != null) {
                this.fluidTank.setFluid(PipeUtils.copy(ret, Math.min(this.fluidTank.getCapacity(), ret.amount)));
                if (this.tier == FluidTankTier.CREATIVE) {
                    final FluidStack fluid = this.fluidTank.getFluid();
                    if (fluid != null) {
                        fluid.amount = Integer.MAX_VALUE;
                    }
                }
                else {
                    final int rejects = Math.max(0, ret.amount - this.fluidTank.getCapacity());
                    if (rejects > 0) {
                        this.pushUp(PipeUtils.copy(ret, rejects), true);
                    }
                }
            }
            else if (this.tier != FluidTankTier.CREATIVE) {
                this.fluidTank.setFluid((FluidStack)null);
            }
        }
    }
    
    public int pushUp(final FluidStack fluid, final boolean doFill) {
        final Coord4D up = Coord4D.get(this).offset(EnumFacing.UP);
        final TileEntity tileEntity = up.getTileEntity((IBlockAccess)this.field_145850_b);
        if (tileEntity instanceof TileEntityFluidTank) {
            final IFluidHandler handler = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.DOWN);
            if (PipeUtils.canFill(handler, fluid)) {
                return handler.fill(fluid, doFill);
            }
        }
        return 0;
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return slotID == 1;
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return slotID == 0 && FluidContainerUtils.isFluidContainer(itemstack);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == EnumFacing.DOWN) {
            return new int[] { 1 };
        }
        if (side == EnumFacing.UP) {
            return new int[] { 0 };
        }
        return InventoryUtils.EMPTY;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74768_a("editMode", this.editMode.ordinal());
        if (this.fluidTank.getFluid() != null) {
            nbtTags.func_74782_a("fluidTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        }
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.tier = FluidTankTier.values()[nbtTags.func_74762_e("tier")];
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.editMode = FluidContainerUtils.ContainerEditMode.values()[nbtTags.func_74762_e("editMode")];
        this.fluidTank.setCapacity(this.tier.getStorage());
        if (nbtTags.func_74764_b("fluidTank")) {
            this.fluidTank.readFromNBT(nbtTags.func_74775_l("fluidTank"));
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final FluidTankTier prevTier = this.tier;
            this.tier = FluidTankTier.values()[dataStream.readInt()];
            this.fluidTank.setCapacity(this.tier.getStorage());
            this.clientActive = dataStream.readBoolean();
            this.valve = dataStream.readInt();
            this.editMode = FluidContainerUtils.ContainerEditMode.values()[dataStream.readInt()];
            if (this.valve > 0) {
                this.valveFluid = TileUtils.readFluidStack(dataStream);
            }
            else {
                this.valveFluid = null;
            }
            TileUtils.readTankData(dataStream, this.fluidTank);
            if (prevTier != this.tier || (this.updateDelay == 0 && this.clientActive != this.isActive)) {
                this.updateDelay = MekanismConfig.current().general.UPDATE_DELAY.val();
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
    
    public int getCurrentNeeded() {
        int needed = this.fluidTank.getCapacity() - this.fluidTank.getFluidAmount();
        if (this.tier == FluidTankTier.CREATIVE) {
            return Integer.MAX_VALUE;
        }
        final Coord4D top = Coord4D.get(this).offset(EnumFacing.UP);
        final TileEntity topTile = top.getTileEntity((IBlockAccess)this.field_145850_b);
        if (topTile instanceof TileEntityFluidTank) {
            final TileEntityFluidTank topTank = (TileEntityFluidTank)topTile;
            if (this.fluidTank.getFluid() != null && topTank.fluidTank.getFluid() != null && this.fluidTank.getFluid().getFluid() != topTank.fluidTank.getFluid().getFluid()) {
                return needed;
            }
            needed += topTank.getCurrentNeeded();
        }
        return needed;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.tier.ordinal());
        data.add((Object)this.isActive);
        data.add((Object)this.valve);
        data.add((Object)this.editMode.ordinal());
        if (this.valve > 0) {
            TileUtils.addFluidStack(data, this.valveFluid);
        }
        TileUtils.addTankData(data, this.fluidTank);
        return data;
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active && this.updateDelay == 0) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.updateDelay = 10;
            this.clientActive = active;
        }
    }
    
    @Override
    public boolean renderUpdate() {
        return true;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Override
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        if (!this.field_145850_b.field_72995_K) {
            this.setActive(!this.getActive());
            this.field_145850_b.func_184148_a((EntityPlayer)null, (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), SoundEvents.field_187909_gi, SoundCategory.BLOCKS, 0.3f, 1.0f);
        }
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.CONFIGURABLE_CAPABILITY) {
            return (T)Capabilities.CONFIGURABLE_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side != null && side != EnumFacing.DOWN && side != EnumFacing.UP;
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        if (this.tier == FluidTankTier.CREATIVE) {
            return resource.amount;
        }
        int filled = this.fluidTank.fill(resource, doFill);
        if (filled < resource.amount && !this.isActive) {
            filled += this.pushUp(PipeUtils.copy(resource, resource.amount - filled), doFill);
        }
        if (filled > 0 && from == EnumFacing.UP) {
            if (this.valve == 0) {
                this.needsPacket = true;
            }
            this.valve = 20;
            this.valveFluid = new FluidStack(resource, 1);
        }
        return filled;
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.fluidTank.drain(maxDrain, this.tier != FluidTankTier.CREATIVE && doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        final TileEntity tile = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(EnumFacing.DOWN));
        if (from == EnumFacing.DOWN && this.isActive && !(tile instanceof TileEntityFluidTank)) {
            return false;
        }
        if (this.tier == FluidTankTier.CREATIVE) {
            return true;
        }
        if (this.isActive && tile instanceof TileEntityFluidTank) {
            return (this.fluidTank.getFluid() == null) ? ((TileEntityFluidTank)tile).canFill(EnumFacing.UP, fluid) : this.fluidTank.getFluid().isFluidEqual(fluid);
        }
        return FluidContainerUtils.canFill(this.fluidTank.getFluid(), fluid);
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return (this.fluidTank != null && FluidContainerUtils.canDrain(this.fluidTank.getFluid(), fluid) && !this.isActive) || from != EnumFacing.DOWN;
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return new FluidTankInfo[] { this.fluidTank.getInfo() };
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    @Override
    public void setFluidStack(final FluidStack fluidStack, final Object... data) {
        this.fluidTank.setFluid(fluidStack);
    }
    
    @Override
    public FluidStack getFluidStack(final Object... data) {
        return this.fluidTank.getFluid();
    }
    
    @Override
    public boolean hasTank(final Object... data) {
        return true;
    }
    
    @Override
    public FluidContainerUtils.ContainerEditMode getContainerEditMode() {
        return this.editMode;
    }
    
    @Override
    public void setContainerEditMode(final FluidContainerUtils.ContainerEditMode mode) {
        this.editMode = mode;
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.fluidTank };
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public BaseTier getTier() {
        return this.tier.getBaseTier();
    }
}
