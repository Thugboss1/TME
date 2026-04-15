// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.IEContent;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.IEEnums;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.api.fluid.IFluidPipe;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityFluidPump extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IHasDummyBlocks, IEBlockInterfaces.IConfigurableSides, IFluidPipe, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IBlockOverlayText
{
    public int[] sideConfig;
    public boolean dummy;
    public FluidTank tank;
    public FluxStorage energyStorage;
    public boolean placeCobble;
    boolean checkingArea;
    Fluid searchFluid;
    ArrayList<BlockPos> openList;
    ArrayList<BlockPos> closedList;
    ArrayList<BlockPos> checked;
    SidedFluidHandler[] sidedFluidHandler;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityFluidPump() {
        this.sideConfig = new int[] { 0, -1, -1, -1, -1, -1 };
        this.dummy = false;
        this.tank = new FluidTank(4000);
        this.energyStorage = new FluxStorage(8000);
        this.placeCobble = true;
        this.checkingArea = false;
        this.searchFluid = null;
        this.openList = new ArrayList<BlockPos>();
        this.closedList = new ArrayList<BlockPos>();
        this.checked = new ArrayList<BlockPos>();
        this.sidedFluidHandler = new SidedFluidHandler[6];
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.UP);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.dummy || this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.tank.getFluidAmount() > 0) {
            final int i = this.outputFluid(this.tank.getFluid(), false);
            this.tank.drain(i, true);
        }
        if (this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 || this.field_145850_b.func_175687_A(this.func_174877_v().func_177982_a(0, 1, 0)) > 0) {
            for (final EnumFacing f : EnumFacing.values()) {
                if (this.sideConfig[f.ordinal()] == 0) {
                    final BlockPos output = this.func_174877_v().func_177972_a(f);
                    final TileEntity tile = Utils.getExistingTileEntity(this.field_145850_b, output);
                    if (tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d())) {
                        final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d());
                        final FluidStack drain = handler.drain(500, false);
                        if (drain != null) {
                            if (drain.amount > 0) {
                                final int out = this.outputFluid(drain, false);
                                handler.drain(out, true);
                            }
                        }
                    }
                    else if (this.field_145850_b.func_82737_E() % 20L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) & 0x13) && this.field_145850_b.func_180495_p(this.func_174877_v().func_177972_a(f)).func_177230_c() == Blocks.field_150355_j && Config.IEConfig.Machines.pump_infiniteWater && this.tank.fill(new FluidStack(FluidRegistry.WATER, 1000), false) == 1000 && this.energyStorage.extractEnergy(Config.IEConfig.Machines.pump_consumption, true) >= Config.IEConfig.Machines.pump_consumption) {
                        int connectedSources = 0;
                        for (final EnumFacing f2 : EnumFacing.field_176754_o) {
                            final IBlockState waterState = this.field_145850_b.func_180495_p(this.func_174877_v().func_177972_a(f).func_177972_a(f2));
                            if (waterState.func_177230_c() == Blocks.field_150355_j && Blocks.field_150355_j.func_176201_c(waterState) == 0) {
                                ++connectedSources;
                            }
                        }
                        if (connectedSources > 1) {
                            this.energyStorage.extractEnergy(Config.IEConfig.Machines.pump_consumption, false);
                            this.tank.fill(new FluidStack(FluidRegistry.WATER, 1000), true);
                        }
                    }
                }
            }
            if (this.field_145850_b.func_82737_E() % 40L == ((this.func_174877_v().func_177958_n() ^ this.func_174877_v().func_177952_p()) % 40 + 40) % 40) {
                if (this.closedList.isEmpty()) {
                    this.prepareAreaCheck();
                }
                else {
                    final int target = this.closedList.size() - 1;
                    final BlockPos pos = this.closedList.get(target);
                    FluidStack fs = Utils.drainFluidBlock(this.field_145850_b, pos, false);
                    if (fs == null) {
                        this.closedList.remove(target);
                    }
                    else if (this.tank.fill(fs, false) == fs.amount && this.energyStorage.extractEnergy(Config.IEConfig.Machines.pump_consumption, true) >= Config.IEConfig.Machines.pump_consumption) {
                        this.energyStorage.extractEnergy(Config.IEConfig.Machines.pump_consumption, false);
                        fs = Utils.drainFluidBlock(this.field_145850_b, pos, true);
                        if (Config.IEConfig.Machines.pump_placeCobble && this.placeCobble) {
                            this.field_145850_b.func_175656_a(pos, Blocks.field_150347_e.func_176223_P());
                        }
                        this.tank.fill(fs, true);
                        this.closedList.remove(target);
                    }
                }
            }
        }
        if (this.checkingArea) {
            this.checkAreaTick();
        }
    }
    
    public void prepareAreaCheck() {
        this.openList.clear();
        this.closedList.clear();
        this.checked.clear();
        for (final EnumFacing f : EnumFacing.values()) {
            if (this.sideConfig[f.ordinal()] == 0) {
                this.openList.add(this.func_174877_v().func_177972_a(f));
                this.checkingArea = true;
            }
        }
    }
    
    public void checkAreaTick() {
        BlockPos next = null;
        final int closedListMax = 2048;
        int timeout = 0;
        while (timeout < 64 && this.closedList.size() < 2048 && !this.openList.isEmpty()) {
            ++timeout;
            next = this.openList.get(0);
            if (!this.checked.contains(next)) {
                Fluid fluid = Utils.getRelatedFluid(this.field_145850_b, next);
                if (fluid != null && (fluid != FluidRegistry.WATER || !Config.IEConfig.Machines.pump_infiniteWater) && (this.searchFluid == null || fluid == this.searchFluid)) {
                    if (this.searchFluid == null) {
                        this.searchFluid = fluid;
                    }
                    if (Utils.drainFluidBlock(this.field_145850_b, next, false) != null) {
                        this.closedList.add(next);
                    }
                    for (final EnumFacing f : EnumFacing.values()) {
                        final BlockPos pos2 = next.func_177972_a(f);
                        fluid = Utils.getRelatedFluid(this.field_145850_b, pos2);
                        if (!this.checked.contains(pos2) && !this.closedList.contains(pos2) && !this.openList.contains(pos2) && fluid != null && (fluid != FluidRegistry.WATER || !Config.IEConfig.Machines.pump_infiniteWater) && (this.searchFluid == null || fluid == this.searchFluid)) {
                            this.openList.add(pos2);
                        }
                    }
                }
                this.checked.add(next);
            }
            this.openList.remove(0);
        }
        if (this.closedList.size() >= 2048 || this.openList.isEmpty()) {
            this.checkingArea = false;
        }
    }
    
    public int outputFluid(final FluidStack fs, final boolean simulate) {
        if (fs == null) {
            return 0;
        }
        int canAccept = fs.amount;
        if (canAccept <= 0) {
            return 0;
        }
        final int accelPower = Config.IEConfig.Machines.pump_consumption_accelerate;
        final int fluidForSort = canAccept;
        int sum = 0;
        final HashMap<TileEntityFluidPipe.DirectionalFluidOutput, Integer> sorting = new HashMap<TileEntityFluidPipe.DirectionalFluidOutput, Integer>();
        for (final EnumFacing f : EnumFacing.values()) {
            if (this.sideConfig[f.ordinal()] == 1) {
                final TileEntity tile = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(f));
                if (tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d())) {
                    final IFluidHandler handler = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d());
                    final FluidStack insertResource = Utils.copyFluidStackWithAmount(fs, fs.amount, true);
                    if (tile instanceof TileEntityFluidPipe && this.energyStorage.extractEnergy(accelPower, true) >= accelPower) {
                        (insertResource.tag = new NBTTagCompound()).func_74757_a("pressurized", true);
                    }
                    final int temp = handler.fill(insertResource, false);
                    if (temp > 0) {
                        sorting.put(new TileEntityFluidPipe.DirectionalFluidOutput(handler, tile, f), temp);
                        sum += temp;
                    }
                }
            }
        }
        if (sum > 0) {
            int f2 = 0;
            int i = 0;
            for (final TileEntityFluidPipe.DirectionalFluidOutput output : sorting.keySet()) {
                final float prio = sorting.get(output) / (float)sum;
                int amount = (int)(fluidForSort * prio);
                if (i++ == sorting.size() - 1) {
                    amount = canAccept;
                }
                final FluidStack insertResource = Utils.copyFluidStackWithAmount(fs, amount, true);
                if (output.containingTile instanceof TileEntityFluidPipe && this.energyStorage.extractEnergy(accelPower, true) >= accelPower) {
                    this.energyStorage.extractEnergy(accelPower, false);
                    (insertResource.tag = new NBTTagCompound()).func_74757_a("pressurized", true);
                }
                final int r = output.output.fill(insertResource, !simulate);
                f2 += r;
                canAccept -= r;
                if (canAccept <= 0) {
                    break;
                }
            }
            return f2;
        }
        return 0;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sideConfig = nbt.func_74759_k("sideConfig");
        if (this.sideConfig == null || this.sideConfig.length != 6) {
            this.sideConfig = new int[] { 0, -1, -1, -1, -1, -1 };
        }
        this.dummy = nbt.func_74767_n("dummy");
        if (nbt.func_74764_b("placeCobble")) {
            this.placeCobble = nbt.func_74767_n("placeCobble");
        }
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        this.energyStorage.readFromNBT(nbt);
        if (descPacket) {
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74783_a("sideConfig", this.sideConfig);
        nbt.func_74757_a("dummy", this.dummy);
        nbt.func_74757_a("placeCobble", this.placeCobble);
        nbt.func_74782_a("tank", (NBTBase)this.tank.writeToNBT(new NBTTagCompound()));
        this.energyStorage.writeToNBT(nbt);
    }
    
    public IEEnums.SideConfig getSideConfig(final int side) {
        return (side >= 0 && side < 6) ? IEEnums.SideConfig.values()[this.sideConfig[side] + 1] : IEEnums.SideConfig.NONE;
    }
    
    public boolean toggleSide(final int side, final EntityPlayer p) {
        if (side != 1 && !this.dummy) {
            final int[] sideConfig = this.sideConfig;
            ++sideConfig[side];
            if (this.sideConfig[side] > 1) {
                this.sideConfig[side] = -1;
            }
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
            return true;
        }
        if (p.func_70093_af()) {
            TileEntityFluidPump master = this;
            if (this.dummy) {
                final TileEntity tmp = this.field_145850_b.func_175625_s(this.field_174879_c.func_177977_b());
                if (tmp instanceof TileEntityFluidPump) {
                    master = (TileEntityFluidPump)tmp;
                }
            }
            master.placeCobble = !master.placeCobble;
            ChatUtils.sendServerNoSpamMessages(p, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.pump.placeCobble." + master.placeCobble, new Object[0]));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null && !this.dummy) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null && !this.dummy) {
            if (this.sidedFluidHandler[facing.ordinal()] == null) {
                this.sidedFluidHandler[facing.ordinal()] = new SidedFluidHandler(this, facing);
            }
            return (T)this.sidedFluidHandler[facing.ordinal()];
        }
        return super.getCapability(capability, facing);
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (hammer && Config.IEConfig.colourblindSupport && !this.dummy) {
            final int i = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.ordinal())];
            final int j = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.func_176734_d().ordinal())];
            return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.blockSide.facing", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + i, new Object[0]), I18n.func_135052_a("desc.immersiveengineering.info.blockSide.opposite", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + j, new Object[0]) };
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        if (this.dummy) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -1, 0));
            if (te instanceof TileEntityFluidPump) {
                return ((TileEntityFluidPump)te).getFluxStorage();
            }
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (this.dummy && facing == EnumFacing.UP) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (!this.dummy && facing == EnumFacing.UP) {
            return null;
        }
        return this.wrapper;
    }
    
    public boolean isDummy() {
        return this.dummy;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.field_145850_b.func_175656_a(pos.func_177982_a(0, 1, 0), state);
        ((TileEntityFluidPump)this.field_145850_b.func_175625_s(pos.func_177982_a(0, 1, 0))).dummy = true;
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 1; ++i) {
            if (Utils.isBlockAt(this.field_145850_b, this.func_174877_v().func_177982_a(0, this.dummy ? -1 : 0, 0).func_177982_a(0, i, 0), IEContent.blockMetalDevice0, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta())) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, this.dummy ? -1 : 0, 0).func_177982_a(0, i, 0));
            }
        }
    }
    
    public float[] getBlockBounds() {
        if (!this.dummy) {
            return null;
        }
        return new float[] { 0.1875f, 0.0f, 0.1875f, 0.8125f, 1.0f, 0.8125f };
    }
    
    public boolean canOutputPressurized(final boolean consumePower) {
        final int accelPower = Config.IEConfig.Machines.pump_consumption_accelerate;
        if (this.energyStorage.extractEnergy(accelPower, true) >= accelPower) {
            if (consumePower) {
                this.energyStorage.extractEnergy(accelPower, false);
            }
            return true;
        }
        return false;
    }
    
    public boolean hasOutputConnection(final EnumFacing side) {
        return side != null && this.sideConfig[side.ordinal()] == 1;
    }
    
    static class SidedFluidHandler implements IFluidHandler
    {
        TileEntityFluidPump pump;
        EnumFacing facing;
        
        SidedFluidHandler(final TileEntityFluidPump pump, final EnumFacing facing) {
            this.pump = pump;
            this.facing = facing;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (resource == null || this.pump.sideConfig[this.facing.ordinal()] != 0) {
                return 0;
            }
            return this.pump.tank.fill(resource, doFill);
        }
        
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            if (resource == null) {
                return null;
            }
            return this.drain(resource.amount, doDrain);
        }
        
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            if (this.pump.sideConfig[this.facing.ordinal()] != 1) {
                return null;
            }
            return this.pump.tank.drain(maxDrain, doDrain);
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return this.pump.tank.getTankProperties();
        }
    }
}
