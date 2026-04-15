// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import appeng.me.cache.helpers.TunnelCollection;
import appeng.api.config.PowerUnits;
import java.util.Collection;
import appeng.util.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import appeng.me.GridAccessException;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.items.parts.PartModels;
import java.util.List;
import appeng.api.parts.IPartModel;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import ic2.api.energy.prefab.BasicSinkSource;

public class PartP2PIC2Power extends PartP2PTunnel<PartP2PIC2Power>
{
    private static final String TAG_BUFFERED_ENERGY_1 = "bufferedEnergy1";
    private static final String TAG_BUFFERED_ENERGY_2 = "bufferedEnergy2";
    private static final String TAG_BUFFERED_VOLTAGE_1 = "outputPacket1";
    private static final String TAG_BUFFERED_VOLTAGE_2 = "outputPacket2";
    private static final P2PModels MODELS;
    private double bufferedEnergy1;
    private double bufferedVoltage1;
    private double bufferedEnergy2;
    private double bufferedVoltage2;
    private BasicSinkSource sinkSource;
    
    public PartP2PIC2Power(final ItemStack is) {
        super(is);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.bufferedEnergy1 = tag.func_74769_h("bufferedEnergy1");
        this.bufferedEnergy2 = tag.func_74769_h("bufferedEnergy2");
        this.bufferedVoltage1 = tag.func_74769_h("outputPacket1");
        this.bufferedVoltage2 = tag.func_74769_h("outputPacket2");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74780_a("bufferedEnergy1", this.bufferedEnergy1);
        tag.func_74780_a("bufferedEnergy2", this.bufferedEnergy2);
        tag.func_74780_a("outputPacket1", this.bufferedVoltage1);
        tag.func_74780_a("outputPacket2", this.bufferedVoltage2);
    }
    
    @Override
    public void onTunnelConfigChange() {
        this.updateSinkSource();
        this.getHost().partChanged();
    }
    
    @Override
    public void onTunnelNetworkChange() {
        this.updateSinkSource();
        this.getHost().notifyNeighbors();
    }
    
    @Override
    public void removeFromWorld() {
        super.removeFromWorld();
        this.invalidateSinkSource();
    }
    
    @Override
    public void addToWorld() {
        super.addToWorld();
        this.updateSinkSource();
    }
    
    @Override
    public IPartModel getStaticModels() {
        return PartP2PIC2Power.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PIC2Power.MODELS.getModels();
    }
    
    private void updateSinkSource() {
        if (this.sinkSource == null) {
            this.sinkSource = new SinkSource(this.getHost().getTile().func_145831_w(), this.getHost().getLocation().getPos(), 2048, 4, 4);
        }
        this.sinkSource.update();
    }
    
    private void invalidateSinkSource() {
        if (this.sinkSource != null) {
            this.sinkSource.invalidate();
        }
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_ic2");
    }
    
    private class SinkSource extends BasicSinkSource
    {
        SinkSource(final World world, final BlockPos pos, final int i, final int j, final int k) {
            super(world, pos, (double)i, j, k);
        }
        
        public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing side) {
            return PartP2PIC2Power.this.isOutput() && side == PartP2PIC2Power.this.getSide().getFacing();
        }
        
        public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
            return !PartP2PIC2Power.this.isOutput() && side == PartP2PIC2Power.this.getSide().getFacing();
        }
        
        public double getDemandedEnergy() {
            if (PartP2PIC2Power.this.isOutput()) {
                return 0.0;
            }
            try {
                for (final PartP2PIC2Power t : PartP2PIC2Power.this.getOutputs()) {
                    if (t.bufferedEnergy1 <= 1.0E-4 || t.bufferedEnergy2 <= 1.0E-4) {
                        return 2048.0;
                    }
                }
            }
            catch (final GridAccessException e) {
                return 0.0;
            }
            return 0.0;
        }
        
        public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
            TunnelCollection<PartP2PIC2Power> outs;
            try {
                outs = PartP2PIC2Power.this.getOutputs();
            }
            catch (final GridAccessException e) {
                return amount;
            }
            if (outs.isEmpty()) {
                return amount;
            }
            final List<PartP2PIC2Power> options = new ArrayList<PartP2PIC2Power>();
            for (final PartP2PIC2Power o : outs) {
                if (o.bufferedEnergy1 <= 0.01) {
                    options.add(o);
                }
            }
            if (options.isEmpty()) {
                for (final PartP2PIC2Power o : outs) {
                    if (o.bufferedEnergy2 <= 0.01) {
                        options.add(o);
                    }
                }
            }
            if (options.isEmpty()) {
                for (final PartP2PIC2Power o : outs) {
                    options.add(o);
                }
            }
            if (options.isEmpty()) {
                return amount;
            }
            final PartP2PIC2Power x = Platform.pickRandom(options);
            if (x != null && x.bufferedEnergy1 <= 0.001) {
                PartP2PIC2Power.this.queueTunnelDrain(PowerUnits.EU, amount);
                x.bufferedEnergy1 = amount;
                x.bufferedVoltage1 = voltage;
                return 0.0;
            }
            if (x != null && x.bufferedEnergy2 <= 0.001) {
                PartP2PIC2Power.this.queueTunnelDrain(PowerUnits.EU, amount);
                x.bufferedEnergy2 = amount;
                x.bufferedVoltage2 = voltage;
                return 0.0;
            }
            return amount;
        }
        
        public double getOfferedEnergy() {
            if (PartP2PIC2Power.this.isOutput()) {
                return PartP2PIC2Power.this.bufferedEnergy1;
            }
            return 0.0;
        }
        
        public void drawEnergy(final double amount) {
            final PartP2PIC2Power this$0 = PartP2PIC2Power.this;
            this$0.bufferedEnergy1 -= amount;
            if (PartP2PIC2Power.this.bufferedEnergy1 < 0.001) {
                PartP2PIC2Power.this.bufferedEnergy1 = PartP2PIC2Power.this.bufferedEnergy2;
                PartP2PIC2Power.this.bufferedEnergy2 = 0.0;
                PartP2PIC2Power.this.bufferedVoltage1 = PartP2PIC2Power.this.bufferedVoltage2;
                PartP2PIC2Power.this.bufferedVoltage2 = 0.0;
            }
        }
    }
}
