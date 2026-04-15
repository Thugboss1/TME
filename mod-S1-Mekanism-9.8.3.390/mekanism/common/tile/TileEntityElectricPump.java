// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.base.FluidHandlerWrapper;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.MekanismFluids;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Iterator;
import mekanism.common.config.MekanismConfig;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.FluidContainerUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.Upgrade;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import java.util.HashSet;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.api.Coord4D;
import java.util.Set;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.security.ISecurityTile;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.ITankManager;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.api.IConfigurable;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityElectricPump extends TileEntityElectricBlock implements IFluidHandlerWrapper, ISustainedTank, IConfigurable, IRedstoneControl, IUpgradeTile, ITankManager, IComputerIntegration, ISecurityTile, IComparatorSupport
{
    private static final int[] UPSLOTS;
    private static final int[] DOWNSLOTS;
    private static final int[] SIDESLOTS;
    private static final String[] methods;
    public FluidTank fluidTank;
    public Fluid activeType;
    public boolean suckedLastOperation;
    public double BASE_ENERGY_PER_TICK;
    public double energyPerTick;
    public int BASE_TICKS_REQUIRED;
    public int ticksRequired;
    public int operatingTicks;
    public Set<Coord4D> recurringNodes;
    public RedstoneControl controlType;
    public TileComponentUpgrade upgradeComponent;
    public TileComponentSecurity securityComponent;
    private int currentRedstoneLevel;
    
    public TileEntityElectricPump() {
        super("ElectricPump", BlockStateMachine.MachineType.ELECTRIC_PUMP.getStorage());
        this.fluidTank = new FluidTank(10000);
        this.BASE_ENERGY_PER_TICK = BlockStateMachine.MachineType.ELECTRIC_PUMP.getUsage();
        this.energyPerTick = this.BASE_ENERGY_PER_TICK;
        this.BASE_TICKS_REQUIRED = 20;
        this.ticksRequired = this.BASE_TICKS_REQUIRED;
        this.recurringNodes = new HashSet<Coord4D>();
        this.controlType = RedstoneControl.DISABLED;
        this.upgradeComponent = new TileComponentUpgrade(this, 3);
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        this.upgradeComponent.setSupported(Upgrade.FILTER);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(2, this);
            if (this.fluidTank.getFluid() != null && FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
                FluidContainerUtils.handleContainerItemFill(this, this.fluidTank, 0, 1);
            }
            if (MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick) {
                if (this.suckedLastOperation) {
                    this.setEnergy(this.getEnergy() - this.energyPerTick);
                }
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else {
                    if (this.fluidTank.getFluid() == null || this.fluidTank.getFluid().amount + 1000 <= this.fluidTank.getCapacity()) {
                        if (!this.suck(true)) {
                            this.suckedLastOperation = false;
                            this.reset();
                        }
                        else {
                            this.suckedLastOperation = true;
                        }
                    }
                    else {
                        this.suckedLastOperation = false;
                    }
                    this.operatingTicks = 0;
                }
            }
            else {
                this.suckedLastOperation = false;
            }
        }
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            if (this.fluidTank.getFluid() != null) {
                final TileEntity tileEntity = Coord4D.get(this).offset(EnumFacing.UP).getTileEntity((IBlockAccess)this.field_145850_b);
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, (Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.DOWN)) {
                    final IFluidHandler handler = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.DOWN);
                    final FluidStack toDrain = new FluidStack(this.fluidTank.getFluid(), Math.min(256 * (this.upgradeComponent.getUpgrades(Upgrade.SPEED) + 1), this.fluidTank.getFluidAmount()));
                    this.fluidTank.drain(handler.fill(toDrain, true), true);
                }
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public boolean hasFilter() {
        return this.upgradeComponent.getInstalledTypes().contains(Upgrade.FILTER);
    }
    
    public boolean suck(final boolean take) {
        final List<Coord4D> tempPumpList = Arrays.asList((Coord4D[])this.recurringNodes.toArray((T[])new Coord4D[0]));
        Collections.shuffle(tempPumpList);
        for (final EnumFacing orientation : EnumFacing.field_82609_l) {
            final Coord4D wrapper = Coord4D.get(this).offset(orientation);
            final FluidStack fluid = MekanismUtils.getFluid(this.field_145850_b, wrapper, this.hasFilter());
            if (fluid != null && (this.activeType == null || fluid.getFluid() == this.activeType) && (this.fluidTank.getFluid() == null || this.fluidTank.getFluid().isFluidEqual(fluid))) {
                if (take) {
                    this.activeType = fluid.getFluid();
                    this.recurringNodes.add(wrapper);
                    this.fluidTank.fill(fluid, true);
                    if (this.shouldTake(fluid, wrapper)) {
                        this.field_145850_b.func_175698_g(wrapper.getPos());
                    }
                }
                return true;
            }
        }
        for (final Coord4D wrapper2 : tempPumpList) {
            FluidStack fluid2 = MekanismUtils.getFluid(this.field_145850_b, wrapper2, this.hasFilter());
            if (fluid2 != null && (this.activeType == null || fluid2.getFluid() == this.activeType) && (this.fluidTank.getFluid() == null || this.fluidTank.getFluid().isFluidEqual(fluid2))) {
                if (take) {
                    this.activeType = fluid2.getFluid();
                    this.fluidTank.fill(fluid2, true);
                    if (this.shouldTake(fluid2, wrapper2)) {
                        this.field_145850_b.func_175698_g(wrapper2.getPos());
                    }
                }
                return true;
            }
            for (final EnumFacing orientation2 : EnumFacing.field_82609_l) {
                final Coord4D side = wrapper2.offset(orientation2);
                if (Coord4D.get(this).distanceTo(side) <= MekanismConfig.current().general.maxPumpRange.val()) {
                    fluid2 = MekanismUtils.getFluid(this.field_145850_b, side, this.hasFilter());
                    if (fluid2 != null && (this.activeType == null || fluid2.getFluid() == this.activeType) && (this.fluidTank.getFluid() == null || this.fluidTank.getFluid().isFluidEqual(fluid2))) {
                        if (take) {
                            this.activeType = fluid2.getFluid();
                            this.recurringNodes.add(side);
                            this.fluidTank.fill(fluid2, true);
                            if (this.shouldTake(fluid2, side)) {
                                this.field_145850_b.func_175698_g(side.getPos());
                            }
                        }
                        return true;
                    }
                }
            }
            this.recurringNodes.remove(wrapper2);
        }
        return false;
    }
    
    public void reset() {
        this.activeType = null;
        this.recurringNodes.clear();
    }
    
    private boolean shouldTake(final FluidStack fluid, final Coord4D coord) {
        return (fluid.getFluid() != FluidRegistry.WATER && fluid.getFluid() != MekanismFluids.HeavyWater) || MekanismConfig.current().general.pumpWaterSources.val();
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(dataStream, this.fluidTank);
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.fluidTank);
        data.add((Object)this.controlType.ordinal());
        return data;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("operatingTicks", this.operatingTicks);
        nbtTags.func_74757_a("suckedLastOperation", this.suckedLastOperation);
        if (this.activeType != null) {
            nbtTags.func_74778_a("activeType", FluidRegistry.getFluidName(this.activeType));
        }
        if (this.fluidTank.getFluid() != null) {
            nbtTags.func_74782_a("fluidTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        }
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        final NBTTagList recurringList = new NBTTagList();
        for (final Coord4D wrapper : this.recurringNodes) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            wrapper.write(tagCompound);
            recurringList.func_74742_a((NBTBase)tagCompound);
        }
        if (recurringList.func_74745_c() != 0) {
            nbtTags.func_74782_a("recurringNodes", (NBTBase)recurringList);
        }
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.operatingTicks = nbtTags.func_74762_e("operatingTicks");
        this.suckedLastOperation = nbtTags.func_74767_n("suckedLastOperation");
        if (nbtTags.func_74764_b("activeType")) {
            this.activeType = FluidRegistry.getFluid(nbtTags.func_74779_i("activeType"));
        }
        if (nbtTags.func_74764_b("fluidTank")) {
            this.fluidTank.readFromNBT(nbtTags.func_74775_l("fluidTank"));
        }
        if (nbtTags.func_74764_b("controlType")) {
            this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        }
        if (nbtTags.func_74764_b("recurringNodes")) {
            final NBTTagList tagList = nbtTags.func_150295_c("recurringNodes", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.recurringNodes.add(Coord4D.read(tagList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return FluidContainerUtils.isFluidContainer(itemstack) && FluidUtil.getFluidContained(itemstack) == null;
        }
        return slotID == 2 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 2) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 1;
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return this.facing.func_176734_d() == side;
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == EnumFacing.UP) {
            return TileEntityElectricPump.UPSLOTS;
        }
        if (side == EnumFacing.DOWN) {
            return TileEntityElectricPump.DOWNSLOTS;
        }
        return TileEntityElectricPump.SIDESLOTS;
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing direction) {
        if (direction == EnumFacing.UP) {
            return new FluidTankInfo[] { this.fluidTank.getInfo() };
        }
        return PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(EnumFacing.UP);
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
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.fluidTank.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return from == EnumFacing.func_82600_a(1) && FluidContainerUtils.canDrain(this.fluidTank.getFluid(), fluid);
    }
    
    @Override
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        this.reset();
        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.configurator.pumpReset")));
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.CONFIGURABLE_CAPABILITY) {
            return (T)Capabilities.CONFIGURABLE_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
        MekanismUtils.saveChunk(this);
    }
    
    @Override
    public boolean canPulse() {
        return true;
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.fluidTank };
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityElectricPump.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method == 0) {
            this.reset();
            return new Object[] { "Pump calculation reset." };
        }
        throw new NoSuchMethodException();
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        switch (upgrade) {
            case SPEED: {
                this.ticksRequired = MekanismUtils.getTicks(this, this.BASE_TICKS_REQUIRED);
            }
            case ENERGY: {
                this.energyPerTick = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK);
                this.maxEnergy = MekanismUtils.getMaxEnergy(this, this.BASE_MAX_ENERGY);
                this.setEnergy(Math.min(this.getMaxEnergy(), this.getEnergy()));
                break;
            }
        }
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
    
    static {
        UPSLOTS = new int[] { 0 };
        DOWNSLOTS = new int[] { 1 };
        SIDESLOTS = new int[] { 2 };
        methods = new String[] { "reset" };
    }
}
