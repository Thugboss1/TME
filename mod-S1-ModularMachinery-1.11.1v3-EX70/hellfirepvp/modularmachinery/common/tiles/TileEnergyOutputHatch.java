// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles;

import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.util.IEnergyHandler;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import ic2.api.energy.tile.IEnergyAcceptor;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.energy.tile.IEnergyTile;
import hellfirepvp.modularmachinery.common.integration.IntegrationIC2EventHandlerHelper;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import gregtech.api.capability.IEnergyContainer;
import gregtech.api.capability.GregtechCapabilities;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Collections;
import com.brandon3055.draconicevolution.DEFeatures;
import java.util.LinkedList;
import com.brandon3055.brandonscore.lib.datamanager.ManagedLong;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import net.minecraft.util.EnumFacing;
import hellfirepvp.modularmachinery.common.base.Mods;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.block.prop.EnergyHatchSize;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergySource;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;

@Optional.Interface(iface = "ic2.api.energy.tile.IEnergySource", modid = "ic2")
public class TileEnergyOutputHatch extends TileEnergyHatch implements IEnergySource
{
    private BlockPos foundCore;
    
    public TileEnergyOutputHatch() {
        this.foundCore = null;
    }
    
    public TileEnergyOutputHatch(final EnergyHatchSize size) {
        super(size, IOType.OUTPUT);
        this.foundCore = null;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final long prevEnergy = this.energy;
        long transferCap = Math.min(this.size.transferLimit, this.energy);
        if (Mods.DRACONICEVOLUTION.isPresent()) {
            final long transferred = this.attemptDECoreTransfer(transferCap);
            transferCap -= transferred;
            this.energy -= transferred;
        }
        long usableAmps = Math.min(this.size.getGtAmperage(), transferCap / 4L / this.size.getGTEnergyTransferVoltage());
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (transferCap > 0L && Mods.GREGTECH.isPresent() && usableAmps > 0L) {
                final long totalTransferred = this.attemptGTTransfer(face, transferCap / 4L, usableAmps) * 4L;
                usableAmps -= totalTransferred / 4L / this.size.getGTEnergyTransferVoltage();
                transferCap -= totalTransferred;
                this.energy -= totalTransferred;
            }
            if (transferCap > 0L) {
                if (Mods.REDSTONEFLUXAPI.isPresent()) {
                    final int transferred2 = this.attemptFERFTransfer(face, this.convertDownEnergy(transferCap));
                    transferCap -= transferred2;
                    this.energy -= transferred2;
                }
                else {
                    final int transferred2 = this.attemptFETransfer(face, this.convertDownEnergy(transferCap));
                    transferCap -= transferred2;
                    this.energy -= transferred2;
                }
            }
            if (transferCap <= 0L) {
                break;
            }
        }
        if (prevEnergy != this.energy) {
            this.markForUpdate();
        }
    }
    
    @Optional.Method(modid = "draconicevolution")
    private long attemptDECoreTransfer(final long transferCap) {
        final TileEntity te = (this.foundCore == null) ? null : this.field_145850_b.func_175625_s(this.foundCore);
        if ((this.foundCore == null || !(te instanceof TileEnergyStorageCore)) && this.field_145850_b.func_82737_E() % 100L == 0L) {
            this.foundCore = this.findCore(this.foundCore);
        }
        if (this.foundCore != null && te instanceof TileEnergyStorageCore) {
            final TileEnergyStorageCore core = (TileEnergyStorageCore)te;
            final long energyReceived = Math.min(core.getExtendedCapacity() - core.energy.value, transferCap);
            final ManagedLong energy = ((TileEnergyStorageCore)te).energy;
            energy.value += energyReceived;
            return energyReceived;
        }
        return 0L;
    }
    
    @Optional.Method(modid = "draconicevolution")
    private BlockPos findCore(final BlockPos before) {
        final List<TileEnergyStorageCore> list = new LinkedList<TileEnergyStorageCore>();
        final int range = 16;
        final Iterable<BlockPos> positions = BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-range, -range, -range), this.field_174879_c.func_177982_a(range, range, range));
        TileEntity tile = null;
        for (final BlockPos blockPos : positions) {
            if (this.field_145850_b.func_180495_p(blockPos).func_177230_c() == DEFeatures.energyStorageCore) {
                tile = this.field_145850_b.func_175625_s(blockPos);
                if (!(tile instanceof TileEnergyStorageCore) || !((TileEnergyStorageCore)tile).active.value) {
                    continue;
                }
                list.add((TileEnergyStorageCore)tile);
            }
        }
        if (before != null) {
            list.removeIf(tile -> tile.func_174877_v().equals((Object)before));
        }
        Collections.shuffle(list);
        final TileEnergyStorageCore first = (TileEnergyStorageCore)Iterables.getFirst((Iterable)list, (Object)null);
        return (first == null) ? null : first.func_174877_v();
    }
    
    @Optional.Method(modid = "gregtech")
    private long attemptGTTransfer(final EnumFacing face, final long transferCap, final long usedAmps) {
        long voltage;
        long amperes;
        int transferableAmps;
        for (voltage = this.size.getGTEnergyTransferVoltage(), amperes = Math.min(usedAmps, this.size.getGtAmperage()), transferableAmps = 0; transferableAmps < amperes && transferableAmps * voltage <= transferCap; ++transferableAmps) {}
        if (transferableAmps == 0) {
            return 0L;
        }
        final TileEntity tileEntity = this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(face));
        final EnumFacing oppositeSide = face.func_176734_d();
        if (tileEntity != null && tileEntity.hasCapability(GregtechCapabilities.CAPABILITY_ENERGY_CONTAINER, oppositeSide)) {
            final IEnergyContainer energyContainer = (IEnergyContainer)tileEntity.getCapability(GregtechCapabilities.CAPABILITY_ENERGY_CONTAINER, oppositeSide);
            if (energyContainer != null && energyContainer.inputsEnergy(oppositeSide)) {
                return energyContainer.acceptEnergyFromNetwork(oppositeSide, voltage, (long)transferableAmps) * voltage;
            }
        }
        return 0L;
    }
    
    private int attemptFETransfer(final EnumFacing face, final int maxTransferLeft) {
        final BlockPos at = this.func_174877_v().func_177972_a(face);
        final EnumFacing accessingSide = face.func_176734_d();
        int receivedEnergy = 0;
        final TileEntity te = this.field_145850_b.func_175625_s(at);
        if (te != null && !(te instanceof TileEnergyHatch) && te.hasCapability(CapabilityEnergy.ENERGY, accessingSide)) {
            final IEnergyStorage ce = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, accessingSide);
            if (ce != null && ce.canReceive()) {
                try {
                    receivedEnergy = ce.receiveEnergy(maxTransferLeft, false);
                }
                catch (final Exception ex) {}
            }
        }
        return receivedEnergy;
    }
    
    @Optional.Method(modid = "redstoneflux")
    private int attemptFERFTransfer(final EnumFacing face, final int maxTransferLeft) {
        final BlockPos at = this.func_174877_v().func_177972_a(face);
        final EnumFacing accessingSide = face.func_176734_d();
        int receivedEnergy = 0;
        final TileEntity te = this.field_145850_b.func_175625_s(at);
        if (te != null && !(te instanceof TileEnergyHatch)) {
            if (te instanceof IEnergyReceiver && ((IEnergyReceiver)te).canConnectEnergy(accessingSide)) {
                try {
                    receivedEnergy = ((IEnergyReceiver)te).receiveEnergy(accessingSide, maxTransferLeft, false);
                }
                catch (final Exception ex) {}
            }
            if (receivedEnergy <= 0 && te instanceof cofh.redstoneflux.api.IEnergyStorage) {
                try {
                    receivedEnergy = ((cofh.redstoneflux.api.IEnergyStorage)te).receiveEnergy(maxTransferLeft, false);
                }
                catch (final Exception ex2) {}
            }
            if (receivedEnergy <= 0 && te.hasCapability(CapabilityEnergy.ENERGY, accessingSide)) {
                final IEnergyStorage ce = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, accessingSide);
                if (ce != null && ce.canReceive()) {
                    try {
                        receivedEnergy = ce.receiveEnergy(maxTransferLeft, false);
                    }
                    catch (final Exception ex3) {}
                }
            }
        }
        return receivedEnergy;
    }
    
    @Optional.Method(modid = "ic2")
    public void onLoad() {
        super.onLoad();
        IntegrationIC2EventHandlerHelper.fireLoadEvent(this.field_145850_b, (IEnergyTile)this);
    }
    
    @Optional.Method(modid = "ic2")
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
        }
    }
    
    @Optional.Method(modid = "ic2")
    public double getOfferedEnergy() {
        return (double)Math.min(this.size.getIC2EnergyTransmission(), this.getCurrentEnergy() / 4L);
    }
    
    @Optional.Method(modid = "ic2")
    public void drawEnergy(final double amount) {
        this.energy = MiscUtils.clamp(this.energy - MathHelper.func_76124_d(amount) * 4L, 0L, this.size.maxEnergy);
        this.markForUpdate();
    }
    
    @Optional.Method(modid = "ic2")
    public int getSourceTier() {
        return this.size.ic2EnergyTier;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
        return true;
    }
    
    @Nullable
    public MachineComponent provideComponent() {
        return new MachineComponent.EnergyHatch(IOType.OUTPUT) {
            @Override
            public IEnergyHandler getContainerProvider() {
                return TileEnergyOutputHatch.this;
            }
        };
    }
}
