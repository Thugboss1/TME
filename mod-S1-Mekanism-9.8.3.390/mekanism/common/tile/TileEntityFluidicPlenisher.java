// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.Upgrade;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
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
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import java.util.Collection;
import mekanism.common.config.MekanismConfig;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fluids.Fluid;
import mekanism.common.util.FluidContainerUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import java.util.HashSet;
import java.util.LinkedHashSet;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentUpgrade;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.Coord4D;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.base.ISustainedTank;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.api.IConfigurable;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityFluidicPlenisher extends TileEntityElectricBlock implements IComputerIntegration, IConfigurable, IFluidHandlerWrapper, ISustainedTank, IUpgradeTile, IRedstoneControl, ISecurityTile, IComparatorSupport
{
    private static final String[] methods;
    private static EnumSet<EnumFacing> dirs;
    public Set<Coord4D> activeNodes;
    public Set<Coord4D> usedNodes;
    public boolean finishedCalc;
    public FluidTank fluidTank;
    public double BASE_ENERGY_PER_TICK;
    public double energyPerTick;
    public int BASE_TICKS_REQUIRED;
    public int ticksRequired;
    public int operatingTicks;
    public RedstoneControl controlType;
    public TileComponentUpgrade upgradeComponent;
    public TileComponentSecurity securityComponent;
    private int currentRedstoneLevel;
    
    public TileEntityFluidicPlenisher() {
        super("FluidicPlenisher", BlockStateMachine.MachineType.FLUIDIC_PLENISHER.getStorage());
        this.activeNodes = new LinkedHashSet<Coord4D>();
        this.usedNodes = new HashSet<Coord4D>();
        this.finishedCalc = false;
        this.fluidTank = new FluidTank(10000);
        this.BASE_ENERGY_PER_TICK = BlockStateMachine.MachineType.FLUIDIC_PLENISHER.getUsage();
        this.energyPerTick = this.BASE_ENERGY_PER_TICK;
        this.BASE_TICKS_REQUIRED = 20;
        this.ticksRequired = this.BASE_TICKS_REQUIRED;
        this.controlType = RedstoneControl.DISABLED;
        this.upgradeComponent = new TileComponentUpgrade(this, 3);
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(2, this);
            if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
                FluidContainerUtils.handleContainerItemEmpty(this, this.fluidTank, 0, 1, new FluidContainerUtils.FluidChecker() {
                    @Override
                    public boolean isValid(final Fluid f) {
                        return f.canBePlacedInWorld();
                    }
                });
            }
            if (MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick && this.fluidTank.getFluid() != null && this.fluidTank.getFluid().getFluid().canBePlacedInWorld()) {
                if (!this.finishedCalc) {
                    this.setEnergy(this.getEnergy() - this.energyPerTick);
                }
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else {
                    if (!this.finishedCalc) {
                        this.doPlenish();
                    }
                    else {
                        final Coord4D below = Coord4D.get(this).offset(EnumFacing.DOWN);
                        if (this.canReplace(below, false, false) && this.fluidTank.getFluidAmount() >= 1000 && this.fluidTank.getFluid().getFluid().canBePlacedInWorld()) {
                            this.field_145850_b.func_180501_a(below.getPos(), MekanismUtils.getFlowingBlock(this.fluidTank.getFluid().getFluid()).func_176223_P(), 3);
                            this.setEnergy(this.getEnergy() - this.energyPerTick);
                            this.fluidTank.drain(1000, true);
                        }
                    }
                    this.operatingTicks = 0;
                }
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    private void doPlenish() {
        if (this.usedNodes.size() >= MekanismConfig.current().general.maxPlenisherNodes.val()) {
            this.finishedCalc = true;
            return;
        }
        if (this.activeNodes.isEmpty()) {
            if (!this.usedNodes.isEmpty()) {
                this.finishedCalc = true;
                return;
            }
            final Coord4D below = Coord4D.get(this).offset(EnumFacing.DOWN);
            if (!this.canReplace(below, true, true)) {
                this.finishedCalc = true;
                return;
            }
            this.activeNodes.add(below);
        }
        final Set<Coord4D> toRemove = new HashSet<Coord4D>();
        for (final Coord4D coord : this.activeNodes) {
            if (coord.exists(this.field_145850_b)) {
                final FluidStack fluid = this.fluidTank.getFluid();
                if (this.canReplace(coord, true, false) && fluid != null) {
                    this.field_145850_b.func_180501_a(coord.getPos(), MekanismUtils.getFlowingBlock(fluid.getFluid()).func_176223_P(), 3);
                    this.fluidTank.drain(1000, true);
                }
                for (final EnumFacing dir : TileEntityFluidicPlenisher.dirs) {
                    final Coord4D sideCoord = coord.offset(dir);
                    if (sideCoord.exists(this.field_145850_b) && this.canReplace(sideCoord, true, true)) {
                        this.activeNodes.add(sideCoord);
                    }
                }
                toRemove.add(coord);
                break;
            }
            toRemove.add(coord);
        }
        this.usedNodes.addAll(toRemove);
        this.activeNodes.removeAll(toRemove);
    }
    
    public boolean canReplace(final Coord4D coord, final boolean checkNodes, final boolean isPathfinding) {
        if (checkNodes && this.usedNodes.contains(coord)) {
            return false;
        }
        if (coord.isAirBlock((IBlockAccess)this.field_145850_b) || MekanismUtils.isDeadFluid(this.field_145850_b, coord)) {
            return true;
        }
        if (MekanismUtils.isFluid(this.field_145850_b, coord)) {
            return isPathfinding;
        }
        return coord.getBlock((IBlockAccess)this.field_145850_b).func_176200_f((IBlockAccess)this.field_145850_b, coord.getPos());
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.finishedCalc = dataStream.readBoolean();
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            TileUtils.readTankData(dataStream, this.fluidTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.finishedCalc);
        data.add((Object)this.controlType.ordinal());
        TileUtils.addTankData(data, this.fluidTank);
        return data;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("operatingTicks", this.operatingTicks);
        nbtTags.func_74757_a("finishedCalc", this.finishedCalc);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        if (this.fluidTank.getFluid() != null) {
            nbtTags.func_74782_a("fluidTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        }
        final NBTTagList activeList = new NBTTagList();
        for (final Coord4D wrapper : this.activeNodes) {
            final NBTTagCompound tagCompound = new NBTTagCompound();
            wrapper.write(tagCompound);
            activeList.func_74742_a((NBTBase)tagCompound);
        }
        if (activeList.func_74745_c() != 0) {
            nbtTags.func_74782_a("activeNodes", (NBTBase)activeList);
        }
        final NBTTagList usedList = new NBTTagList();
        for (final Coord4D obj : this.usedNodes) {
            activeList.func_74742_a((NBTBase)obj.write(new NBTTagCompound()));
        }
        if (activeList.func_74745_c() != 0) {
            nbtTags.func_74782_a("usedNodes", (NBTBase)usedList);
        }
        return nbtTags;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.operatingTicks = nbtTags.func_74762_e("operatingTicks");
        this.finishedCalc = nbtTags.func_74767_n("finishedCalc");
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        if (nbtTags.func_74764_b("fluidTank")) {
            this.fluidTank.readFromNBT(nbtTags.func_74775_l("fluidTank"));
        }
        if (nbtTags.func_74764_b("activeNodes")) {
            final NBTTagList tagList = nbtTags.func_150295_c("activeNodes", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.activeNodes.add(Coord4D.read(tagList.func_150305_b(i)));
            }
        }
        if (nbtTags.func_74764_b("usedNodes")) {
            final NBTTagList tagList = nbtTags.func_150295_c("usedNodes", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                this.usedNodes.add(Coord4D.read(tagList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 1) {
            return false;
        }
        if (slotID == 0) {
            final FluidStack fluidContained = FluidUtil.getFluidContained(itemstack);
            return fluidContained != null && fluidContained.getFluid().canBePlacedInWorld();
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
            return new int[] { 0 };
        }
        if (side == EnumFacing.DOWN) {
            return new int[] { 1 };
        }
        return new int[] { 2 };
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
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.fluidTank.fill(resource, doFill);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return from == EnumFacing.UP && fluid.getFluid().canBePlacedInWorld();
    }
    
    @Override
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        this.activeNodes.clear();
        this.usedNodes.clear();
        this.finishedCalc = false;
        player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.configurator.plenisherReset")));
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
    public String[] getMethods() {
        return TileEntityFluidicPlenisher.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method == 0) {
            this.activeNodes.clear();
            this.usedNodes.clear();
            this.finishedCalc = false;
            return new Object[] { "Plenisher calculation reset." };
        }
        throw new NoSuchMethodException();
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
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
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
    
    static {
        methods = new String[] { "reset" };
        TileEntityFluidicPlenisher.dirs = EnumSet.complementOf((EnumSet<EnumFacing>)EnumSet.of((E)EnumFacing.UP));
    }
}
