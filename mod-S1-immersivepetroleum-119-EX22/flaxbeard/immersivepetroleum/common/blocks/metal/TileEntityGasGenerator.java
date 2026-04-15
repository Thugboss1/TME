// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorLV;
import net.minecraft.util.math.MathHelper;
import java.util.HashSet;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.IEEnums;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import flaxbeard.immersivepetroleum.api.energy.FuelHandler;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityGasGenerator extends TileEntityImmersiveConnectable implements IEBlockInterfaces.IDirectionalTile, ITickable, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IBlockOverlayText, EnergyHelper.IIEInternalFluxConnector, IEBlockInterfaces.ITileDrop, EnergyHelper.IIEInternalFluxHandler
{
    public boolean active;
    public EnumFacing facing;
    public FluidTank tank;
    int lastTank;
    boolean inICNet;
    private long lastTransfer;
    public int currentTickAccepted;
    private FluxStorage energyStorage;
    boolean firstTick;
    EnergyHelper.IEForgeEnergyWrapper energyWrapper;
    
    public TileEntityGasGenerator() {
        this.facing = EnumFacing.NORTH;
        this.tank = new FluidTank(8000) {
            public boolean canFillFluidType(final FluidStack fluid) {
                return fluid != null && FuelHandler.isValidFuel(fluid.getFluid());
            }
        };
        this.lastTank = 0;
        this.inICNet = false;
        this.lastTransfer = -1L;
        this.currentTickAccepted = 0;
        this.energyStorage = new FluxStorage(this.getMaxStorage(), this.getMaxInput(), 0);
        this.firstTick = true;
    }
    
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.active = nbt.func_74767_n("active");
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        this.energyStorage.readFromNBT(nbt);
        if (descPacket) {
            this.markContainingBlockForUpdate((IBlockState)null);
        }
    }
    
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("active", this.active);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
        this.energyStorage.writeToNBT(nbt);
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
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing == EnumFacing.UP) {
            return (T)this.tank;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return facing == EnumFacing.UP;
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.lastTank != this.tank.getFluidAmount()) {
            this.markContainingBlockForUpdate((IBlockState)null);
            this.lastTank = this.tank.getFluidAmount();
        }
        this.active = false;
        if (!this.field_145850_b.func_175640_z(this.field_174879_c) && this.tank.getFluid() != null) {
            final Fluid fuel = this.tank.getFluid().getFluid();
            if (FuelHandler.isValidFuel(fuel)) {
                final int amount = FuelHandler.getFuelUsedPerTick(fuel);
                if (this.tank.getFluidAmount() >= amount) {
                    if (!this.field_145850_b.field_72995_K) {
                        final BlockPos outputPos = this.func_174877_v().func_177972_a(this.facing);
                        final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
                        if (this.energyStorage.receiveEnergy(FuelHandler.getFluxGeneratedPerTick(fuel), false) > 0) {
                            this.tank.drain(new FluidStack(fuel, amount), true);
                        }
                    }
                    else {
                        final BlockPos outputPos = this.func_174877_v().func_177972_a(this.facing);
                        final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
                        if (this.energyStorage.receiveEnergy(FuelHandler.getFluxGeneratedPerTick(fuel), true) > 0) {
                            this.active = true;
                        }
                    }
                }
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.energyStorage.getEnergyStored() > 0) {
                final int temp = this.transferEnergy(this.energyStorage.getEnergyStored(), true, 0);
                if (temp > 0) {
                    this.energyStorage.modifyEnergyStored(-this.transferEnergy(temp, false, 0));
                    this.func_70296_d();
                }
            }
            this.currentTickAccepted = 0;
        }
        else if (this.firstTick) {
            final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
            if (conns != null) {
                for (final ImmersiveNetHandler.Connection conn : conns) {
                    if (this.field_174879_c.compareTo((Vec3i)conn.end) < 0 && this.field_145850_b.func_175667_e(conn.end)) {
                        this.markContainingBlockForUpdate((IBlockState)null);
                    }
                }
            }
            this.firstTick = false;
        }
        if (this.field_145850_b.field_72995_K) {
            ImmersiveEngineering.proxy.handleTileSound(IESounds.dieselGenerator, (TileEntity)this, this.active, 0.3f, 0.5f);
            if (this.active && this.field_145850_b.func_82737_E() % 4L == 0L) {
                final BlockPos exhaust = this.field_174879_c;
                final EnumFacing fl = this.facing;
                final EnumFacing fw = this.facing.func_176746_e();
                this.field_145850_b.func_175688_a((this.field_145850_b.field_73012_v.nextInt(10) == 0) ? EnumParticleTypes.SMOKE_LARGE : EnumParticleTypes.SMOKE_NORMAL, exhaust.func_177958_n() + 0.5 + fl.func_82601_c() * 2 / 16.0f + -fw.func_82601_c() * 0.6125f, exhaust.func_177956_o() + 0.4, exhaust.func_177952_p() + 0.5 + fl.func_82599_e() * 2 / 16.0f + -fw.func_82599_e() * 0.6125f, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        final FluidStack f = FluidUtil.getFluidContained(heldItem);
        if (FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)this.tank)) {
            this.markContainingBlockForUpdate((IBlockState)null);
            return true;
        }
        if (player.func_70093_af()) {
            boolean added = false;
            if (player.field_71071_by.func_70448_g().func_190926_b()) {
                added = true;
                player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, this.getTileDrop(player, this.field_145850_b.func_180495_p(this.field_174879_c)));
            }
            else {
                added = player.field_71071_by.func_70441_a(this.getTileDrop(player, this.field_145850_b.func_180495_p(this.field_174879_c)));
            }
            if (added) {
                this.field_145850_b.func_175698_g(this.field_174879_c);
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return super.func_145833_n() * Config.IEConfig.increasedTileRenderdistance;
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (Utils.isFluidRelatedItemStack(player.func_184586_b(EnumHand.MAIN_HAND))) {
            String s = null;
            if (this.tank.getFluid() != null) {
                s = this.tank.getFluid().getLocalizedName() + ": " + this.tank.getFluidAmount() + "mB";
            }
            else {
                s = I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]);
            }
            return new String[] { s };
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    public void readTank(final NBTTagCompound nbt) {
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
    }
    
    public void writeTank(final NBTTagCompound nbt, final boolean toItem) {
        final boolean write = this.tank.getFluidAmount() > 0;
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        if (!toItem || write) {
            nbt.func_74782_a("tank", (NBTBase)tankTag);
        }
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_77942_o()) {
            this.readTank(stack.func_77978_p());
            if (ItemNBTHelper.hasKey(stack, "energyStorage")) {
                this.energyStorage.setEnergy(ItemNBTHelper.getInt(stack, "energyStorage"));
            }
        }
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeTank(tag, true);
        if (!tag.func_82582_d()) {
            stack.func_77982_d(tag);
        }
        if (this.energyStorage.getEnergyStored() > 0) {
            ItemNBTHelper.setInt(stack, "energyStorage", this.energyStorage.getEnergyStored());
        }
        return stack;
    }
    
    public Vec3d getRaytraceOffset(final IImmersiveConnectable link) {
        final float xo = this.facing.func_176730_m().func_177958_n() * 0.6f + 0.5f;
        final float zo = this.facing.func_176730_m().func_177952_p() * 0.6f + 0.5f;
        return new Vec3d((double)xo, 0.5, (double)zo);
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final float xo = this.facing.func_176730_m().func_177958_n() * 0.5f + 0.5f;
        final float zo = this.facing.func_176730_m().func_177952_p() * 0.5f + 0.5f;
        return new Vec3d((double)xo, 0.5, (double)zo);
    }
    
    public boolean isEnergyOutput() {
        return false;
    }
    
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        return 0;
    }
    
    protected boolean canTakeLV() {
        return true;
    }
    
    protected boolean canTakeMV() {
        return true;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing != this.facing || this.isRelay()) {
            return null;
        }
        if (this.energyWrapper == null || this.energyWrapper.side != this.facing) {
            this.energyWrapper = new EnergyHelper.IEForgeEnergyWrapper((EnergyHelper.IIEInternalFluxConnector)this, this.facing);
        }
        return this.energyWrapper;
    }
    
    public FluxStorage getFluxStorage() {
        return this.energyStorage;
    }
    
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return IEEnums.SideConfig.OUTPUT;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return false;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.energyStorage.getEnergyStored();
    }
    
    private int getMaxStorage() {
        return Config.IEConfig.Machines.capacitorLV_storage;
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.getMaxStorage();
    }
    
    public int extractEnergy(final EnumFacing from, final int energy, final boolean simulate) {
        return 0;
    }
    
    public int transferEnergy(final int energy, final boolean simulate, final int energyType) {
        int received = 0;
        if (!this.field_145850_b.field_72995_K) {
            final Set<ImmersiveNetHandler.AbstractConnection> outputs = ImmersiveNetHandler.INSTANCE.getIndirectEnergyConnections(Utils.toCC((Object)this), this.field_145850_b);
            final int powerForSort;
            int powerLeft = powerForSort = Math.min(Math.min(this.getMaxOutput(), this.getMaxInput()), energy);
            if (outputs.size() < 1) {
                return 0;
            }
            int sum = 0;
            final HashMap<ImmersiveNetHandler.AbstractConnection, Integer> powerSorting = new HashMap<ImmersiveNetHandler.AbstractConnection, Integer>();
            for (final ImmersiveNetHandler.AbstractConnection con : outputs) {
                final IImmersiveConnectable end = ApiUtils.toIIC((Object)con.end, this.field_145850_b);
                if (con.cableType != null && end != null) {
                    final int atmOut = Math.min(powerForSort, con.cableType.getTransferRate());
                    final int tempR = end.outputEnergy(atmOut, true, energyType);
                    if (tempR <= 0) {
                        continue;
                    }
                    powerSorting.put(con, tempR);
                    sum += tempR;
                }
            }
            if (sum > 0) {
                for (final ImmersiveNetHandler.AbstractConnection con : powerSorting.keySet()) {
                    final IImmersiveConnectable end = ApiUtils.toIIC((Object)con.end, this.field_145850_b);
                    if (con.cableType != null && end != null) {
                        final float prio = powerSorting.get(con) / (float)sum;
                        final int output = (int)(powerForSort * prio);
                        final int r;
                        int tempR2 = r = end.outputEnergy(Math.min(output, con.cableType.getTransferRate()), true, energyType);
                        final int maxInput = this.getMaxInput();
                        tempR2 -= (int)Math.max(0.0, Math.floor(tempR2 * con.getPreciseLossRate(tempR2, maxInput)));
                        end.outputEnergy(tempR2, simulate, energyType);
                        final HashSet<IImmersiveConnectable> passedConnectors = new HashSet<IImmersiveConnectable>();
                        float intermediaryLoss = 0.0f;
                        for (final ImmersiveNetHandler.Connection sub : con.subConnections) {
                            final float length = sub.length / (float)sub.cableType.getMaxLength();
                            final float baseLoss = (float)sub.cableType.getLossRatio();
                            final float mod = (maxInput - tempR2) / (float)maxInput / 0.25f * 0.1f;
                            intermediaryLoss = MathHelper.func_76131_a(intermediaryLoss + length * (baseLoss + baseLoss * mod), 0.0f, 1.0f);
                            int transferredPerCon = ImmersiveNetHandler.INSTANCE.getTransferedRates(this.field_145850_b.field_73011_w.getDimension()).containsKey(sub) ? ImmersiveNetHandler.INSTANCE.getTransferedRates(this.field_145850_b.field_73011_w.getDimension()).get(sub) : 0;
                            transferredPerCon += r;
                            if (!simulate) {
                                ImmersiveNetHandler.INSTANCE.getTransferedRates(this.field_145850_b.field_73011_w.getDimension()).put(sub, transferredPerCon);
                                final IImmersiveConnectable subStart = ApiUtils.toIIC((Object)sub.start, this.field_145850_b);
                                final IImmersiveConnectable subEnd = ApiUtils.toIIC((Object)sub.end, this.field_145850_b);
                                if (subStart != null && passedConnectors.add(subStart)) {
                                    subStart.onEnergyPassthrough((int)(r - r * intermediaryLoss));
                                }
                                if (subEnd != null && passedConnectors.add(subEnd)) {
                                    subEnd.onEnergyPassthrough((int)(r - r * intermediaryLoss));
                                }
                            }
                        }
                        received += r;
                        powerLeft -= r;
                        if (powerLeft <= 0) {
                            break;
                        }
                        continue;
                    }
                }
            }
        }
        return received;
    }
    
    public int getMaxInput() {
        return TileEntityConnectorLV.connectorInputValues[1];
    }
    
    public int getMaxOutput() {
        return TileEntityConnectorLV.connectorInputValues[1];
    }
}
