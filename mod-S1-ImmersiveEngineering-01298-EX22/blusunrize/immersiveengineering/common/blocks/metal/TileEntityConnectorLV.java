// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.Config;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import javax.annotation.Nullable;
import java.util.Map;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import java.util.HashSet;
import net.minecraft.util.math.MathHelper;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.TreeMap;
import blusunrize.immersiveengineering.api.IEEnums;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.Vec3i;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;

public class TileEntityConnectorLV extends TileEntityImmersiveConnectable implements ITickable, IEBlockInterfaces.IDirectionalTile, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IBlockBounds
{
    boolean inICNet;
    public EnumFacing facing;
    public int currentTickToMachine;
    public int currentTickToNet;
    public static int[] connectorInputValues;
    private FluxStorage energyStorage;
    boolean firstTick;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    EnergyHelper.IEForgeEnergyWrapper energyWrapper;
    
    public TileEntityConnectorLV() {
        this.inICNet = false;
        this.facing = EnumFacing.DOWN;
        this.currentTickToMachine = 0;
        this.currentTickToNet = 0;
        this.energyStorage = new FluxStorage(this.getMaxInput(), this.getMaxInput(), 0);
        this.firstTick = true;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            if (this.energyStorage.getEnergyStored() > 0) {
                final int temp = this.transferEnergy(this.energyStorage.getEnergyStored(), true, 0);
                if (temp > 0) {
                    this.energyStorage.modifyEnergyStored(-this.transferEnergy(temp, false, 0));
                    this.func_70296_d();
                }
                this.addAvailableEnergy(-1.0f, null);
                this.notifyAvailableEnergy(this.energyStorage.getEnergyStored(), null);
            }
            this.currentTickToMachine = 0;
            this.currentTickToNet = 0;
        }
        else if (this.firstTick) {
            final Set<ImmersiveNetHandler.Connection> conns = ImmersiveNetHandler.INSTANCE.getConnections(this.field_145850_b, this.field_174879_c);
            if (conns != null) {
                for (final ImmersiveNetHandler.Connection conn : conns) {
                    if (this.field_174879_c.compareTo((Vec3i)conn.end) < 0 && this.field_145850_b.func_175667_e(conn.end)) {
                        this.markContainingBlockForUpdate(null);
                    }
                }
            }
            this.firstTick = false;
        }
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 0;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    protected boolean canTakeLV() {
        return true;
    }
    
    @Override
    public boolean isEnergyOutput() {
        final BlockPos outPos = this.func_174877_v().func_177972_a(this.facing);
        if (this.isRelay()) {
            return false;
        }
        final TileEntity tile = Utils.getExistingTileEntity(this.field_145850_b, outPos);
        return EnergyHelper.isFluxReceiver(tile, this.facing.func_176734_d());
    }
    
    @Override
    public int outputEnergy(final int amount, final boolean simulate, final int energyType) {
        if (this.isRelay()) {
            return 0;
        }
        final int acceptanceLeft = this.getMaxOutput() - this.currentTickToMachine;
        if (acceptanceLeft <= 0) {
            return 0;
        }
        final int toAccept = Math.min(acceptanceLeft, amount);
        final TileEntity capacitor = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(this.facing));
        final int ret = EnergyHelper.insertFlux(capacitor, this.facing.func_176734_d(), toAccept, simulate);
        if (!simulate) {
            this.currentTickToMachine += ret;
        }
        return ret;
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74768_a("facing", this.facing.ordinal());
        this.energyStorage.writeToNBT(nbt);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.energyStorage.readFromNBT(nbt);
    }
    
    public Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con) {
        final EnumFacing side = this.facing.func_176734_d();
        final double conRadius = con.cableType.getRenderDiameter() / 2.0;
        return new Vec3d(0.5 - conRadius * side.func_82601_c(), 0.5 - conRadius * side.func_96559_d(), 0.5 - conRadius * side.func_82599_e());
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        final int inc = this.getRenderRadiusIncrease();
        return new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - inc), (double)(this.field_174879_c.func_177956_o() - inc), (double)(this.field_174879_c.func_177952_p() - inc), (double)(this.field_174879_c.func_177958_n() + inc + 1), (double)(this.field_174879_c.func_177956_o() + inc + 1), (double)(this.field_174879_c.func_177952_p() + inc + 1));
    }
    
    int getRenderRadiusIncrease() {
        return WireType.COPPER.getMaxLength();
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing != this.facing || this.isRelay()) {
            return null;
        }
        if (this.energyWrapper == null || this.energyWrapper.side != this.facing) {
            this.energyWrapper = new EnergyHelper.IEForgeEnergyWrapper(this, this.facing);
        }
        return this.energyWrapper;
    }
    
    public FluxStorage getFluxStorage() {
        return this.energyStorage;
    }
    
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (!this.isRelay() && facing == this.facing) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return !this.isRelay() && from == this.facing;
    }
    
    public int receiveEnergy(final EnumFacing from, int energy, final boolean simulate) {
        if (this.field_145850_b.field_72995_K || this.isRelay()) {
            return 0;
        }
        energy = Math.min(this.getMaxInput() - this.currentTickToNet, energy);
        if (energy <= 0) {
            return 0;
        }
        int accepted = Math.min(Math.min(this.getMaxOutput(), this.getMaxInput()), energy);
        accepted = Math.min(this.getMaxOutput() - this.energyStorage.getEnergyStored(), accepted);
        if (accepted <= 0) {
            return 0;
        }
        if (!simulate) {
            this.energyStorage.modifyEnergyStored(accepted);
            this.notifyAvailableEnergy(accepted, null);
            this.currentTickToNet += accepted;
            this.func_70296_d();
        }
        return accepted;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        if (this.isRelay()) {
            return 0;
        }
        return this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        if (this.isRelay()) {
            return 0;
        }
        return this.getMaxInput();
    }
    
    public int extractEnergy(final EnumFacing from, final int energy, final boolean simulate) {
        return 0;
    }
    
    public int transferEnergy(final int energy, final boolean simulate, final int energyType) {
        int received = 0;
        if (!this.field_145850_b.field_72995_K) {
            final Set<ImmersiveNetHandler.AbstractConnection> outputs = ImmersiveNetHandler.INSTANCE.getIndirectEnergyConnections(Utils.toCC(this), this.field_145850_b, true);
            final int powerForSort;
            int powerLeft = powerForSort = Math.min(Math.min(this.getMaxOutput(), this.getMaxInput()), energy);
            if (outputs.isEmpty()) {
                return 0;
            }
            int sum = 0;
            final Map<ImmersiveNetHandler.AbstractConnection, Integer> powerSorting = new TreeMap<ImmersiveNetHandler.AbstractConnection, Integer>();
            for (final ImmersiveNetHandler.AbstractConnection con : outputs) {
                if (con.isEnergyOutput) {
                    final IImmersiveConnectable end = ApiUtils.toIIC(con.end, this.field_145850_b);
                    if (con.cableType == null || end == null) {
                        continue;
                    }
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
                    final IImmersiveConnectable end = ApiUtils.toIIC(con.end, this.field_145850_b);
                    if (con.cableType != null && end != null) {
                        final float prio = powerSorting.get(con) / (float)sum;
                        final int output = Math.min(MathHelper.func_76123_f(powerForSort * prio), powerLeft);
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
                            int transferredPerCon = ImmersiveNetHandler.INSTANCE.getTransferedRates(this.field_145850_b.field_73011_w.getDimension()).getOrDefault(sub, 0);
                            transferredPerCon += r;
                            if (!simulate) {
                                ImmersiveNetHandler.INSTANCE.getTransferedRates(this.field_145850_b.field_73011_w.getDimension()).put(sub, transferredPerCon);
                                final IImmersiveConnectable subStart = ApiUtils.toIIC(sub.start, this.field_145850_b);
                                final IImmersiveConnectable subEnd = ApiUtils.toIIC(sub.end, this.field_145850_b);
                                if (subStart != null && passedConnectors.add(subStart)) {
                                    subStart.onEnergyPassthrough(r - r * intermediaryLoss);
                                }
                                if (subEnd != null && passedConnectors.add(subEnd)) {
                                    subEnd.onEnergyPassthrough(r - r * intermediaryLoss);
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
    
    private void notifyAvailableEnergy(final int energyStored, @Nullable Set<ImmersiveNetHandler.AbstractConnection> outputs) {
        if (outputs == null) {
            outputs = ImmersiveNetHandler.INSTANCE.getIndirectEnergyConnections(this.field_174879_c, this.field_145850_b, true);
        }
        for (final ImmersiveNetHandler.AbstractConnection con : outputs) {
            final IImmersiveConnectable end = ApiUtils.toIIC(con.end, this.field_145850_b);
            if (con.cableType != null && end != null && end.allowEnergyToPass(null)) {
                final Pair<Float, Consumer<Float>> e = this.getEnergyForConnection(con);
                end.addAvailableEnergy((float)e.getKey(), (Consumer<Float>)e.getValue());
            }
        }
    }
    
    private Pair<Float, Consumer<Float>> getEnergyForConnection(@Nullable final ImmersiveNetHandler.AbstractConnection c) {
        final float loss = (c != null) ? c.getAverageLossRate() : 0.0f;
        final float max = (1.0f - loss) * this.energyStorage.getEnergyStored();
        final Consumer<Float> extract = energy -> this.energyStorage.modifyEnergyStored((int)(-energy / (1.0f - loss)));
        return (Pair<Float, Consumer<Float>>)new ImmutablePair((Object)max, (Object)extract);
    }
    
    public int getMaxInput() {
        return TileEntityConnectorLV.connectorInputValues[0];
    }
    
    public int getMaxOutput() {
        return TileEntityConnectorLV.connectorInputValues[0];
    }
    
    @Nullable
    @Override
    protected Pair<Float, Consumer<Float>> getOwnEnergy() {
        return this.getEnergyForConnection(null);
    }
    
    public float[] getBlockBounds() {
        final float length = (this instanceof TileEntityRelayHV) ? 0.875f : ((this instanceof TileEntityConnectorHV) ? 0.75f : ((this instanceof TileEntityConnectorMV) ? 0.5625f : 0.5f));
        final float wMin = (this instanceof TileEntityConnectorStructural) ? 0.25f : 0.3125f;
        final float wMax = (this instanceof TileEntityConnectorStructural) ? 0.75f : 0.6875f;
        switch (this.facing.func_176734_d()) {
            case UP: {
                return new float[] { wMin, 0.0f, wMin, wMax, length, wMax };
            }
            case DOWN: {
                return new float[] { wMin, 1.0f - length, wMin, wMax, 1.0f, wMax };
            }
            case SOUTH: {
                return new float[] { wMin, wMin, 0.0f, wMax, wMax, length };
            }
            case NORTH: {
                return new float[] { wMin, wMin, 1.0f - length, wMax, wMax, 1.0f };
            }
            case EAST: {
                return new float[] { 0.0f, wMin, wMin, length, wMax, wMax };
            }
            case WEST: {
                return new float[] { 1.0f - length, wMin, wMin, 1.0f, wMax, wMax };
            }
            default: {
                return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
            }
        }
    }
    
    public boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return true;
    }
    
    static {
        TileEntityConnectorLV.connectorInputValues = Config.IEConfig.Machines.wireConnectorInput;
    }
}
