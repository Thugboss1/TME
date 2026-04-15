// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import java.util.Iterator;
import appeng.me.GridAccessException;
import appeng.api.config.PowerUnits;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.Capability;
import appeng.capabilities.Capabilities;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;

public class PartP2PFEPower extends PartP2PTunnel<PartP2PFEPower>
{
    private static final P2PModels MODELS;
    private static final IEnergyStorage NULL_ENERGY_STORAGE;
    private final IEnergyStorage inputHandler;
    private final IEnergyStorage outputHandler;
    
    public PartP2PFEPower(final ItemStack is) {
        super(is);
        this.inputHandler = (IEnergyStorage)new InputEnergyStorage();
        this.outputHandler = (IEnergyStorage)new OutputEnergyStorage();
    }
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PFEPower.MODELS.getModels();
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartP2PFEPower.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    @Override
    public void onTunnelNetworkChange() {
        this.getHost().notifyNeighbors();
    }
    
    private IEnergyStorage getAttachedEnergyStorage() {
        if (this.isActive()) {
            final TileEntity self = this.getTile();
            final TileEntity te = self.func_145831_w().func_175625_s(self.func_174877_v().func_177972_a(this.getSide().getFacing()));
            if (te != null && te.hasCapability((Capability)Capabilities.FORGE_ENERGY, this.getSide().getOpposite().getFacing())) {
                return (IEnergyStorage)te.getCapability((Capability)Capabilities.FORGE_ENERGY, this.getSide().getOpposite().getFacing());
            }
        }
        return PartP2PFEPower.NULL_ENERGY_STORAGE;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability) {
        return capability == Capabilities.FORGE_ENERGY || super.hasCapability(capability);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability) {
        if (capability != Capabilities.FORGE_ENERGY) {
            return super.getCapability(capability);
        }
        if (this.isOutput()) {
            return (T)this.outputHandler;
        }
        return (T)this.inputHandler;
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_fe");
        NULL_ENERGY_STORAGE = (IEnergyStorage)new NullEnergyStorage();
    }
    
    private class InputEnergyStorage implements IEnergyStorage
    {
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return 0;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            int total = 0;
            try {
                final int outputTunnels = PartP2PFEPower.this.getOutputs().size();
                if (outputTunnels == 0 | maxReceive == 0) {
                    return 0;
                }
                final int amountPerOutput = maxReceive / outputTunnels;
                int overflow = (amountPerOutput == 0) ? maxReceive : (maxReceive % amountPerOutput);
                for (final PartP2PFEPower target : PartP2PFEPower.this.getOutputs()) {
                    final IEnergyStorage output = target.getAttachedEnergyStorage();
                    final int toSend = amountPerOutput + overflow;
                    final int received = output.receiveEnergy(toSend, simulate);
                    overflow = toSend - received;
                    total += received;
                }
                if (!simulate) {
                    PartP2PFEPower.this.queueTunnelDrain(PowerUnits.RF, total);
                }
            }
            catch (final GridAccessException ex) {}
            return total;
        }
        
        public boolean canExtract() {
            return false;
        }
        
        public boolean canReceive() {
            return true;
        }
        
        public int getMaxEnergyStored() {
            int total = 0;
            try {
                for (final PartP2PFEPower t : PartP2PFEPower.this.getOutputs()) {
                    total += t.getAttachedEnergyStorage().getMaxEnergyStored();
                }
            }
            catch (final GridAccessException e) {
                return 0;
            }
            return total;
        }
        
        public int getEnergyStored() {
            int total = 0;
            try {
                for (final PartP2PFEPower t : PartP2PFEPower.this.getOutputs()) {
                    total += t.getAttachedEnergyStorage().getEnergyStored();
                }
            }
            catch (final GridAccessException e) {
                return 0;
            }
            return total;
        }
    }
    
    private class OutputEnergyStorage implements IEnergyStorage
    {
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            final int total = PartP2PFEPower.this.getAttachedEnergyStorage().extractEnergy(maxExtract, simulate);
            if (!simulate) {
                PartP2PFEPower.this.queueTunnelDrain(PowerUnits.RF, total);
            }
            return total;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return 0;
        }
        
        public boolean canExtract() {
            return PartP2PFEPower.this.getAttachedEnergyStorage().canExtract();
        }
        
        public boolean canReceive() {
            return false;
        }
        
        public int getMaxEnergyStored() {
            return PartP2PFEPower.this.getAttachedEnergyStorage().getMaxEnergyStored();
        }
        
        public int getEnergyStored() {
            return PartP2PFEPower.this.getAttachedEnergyStorage().getEnergyStored();
        }
    }
    
    private static class NullEnergyStorage implements IEnergyStorage
    {
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return 0;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return 0;
        }
        
        public int getEnergyStored() {
            return 0;
        }
        
        public int getMaxEnergyStored() {
            return 0;
        }
        
        public boolean canExtract() {
            return false;
        }
        
        public boolean canReceive() {
            return false;
        }
    }
}
