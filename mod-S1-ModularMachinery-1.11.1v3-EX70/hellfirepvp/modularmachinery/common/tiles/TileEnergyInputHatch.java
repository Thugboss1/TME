// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles;

import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.util.IEnergyHandler;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import ic2.api.energy.tile.IEnergyEmitter;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.energy.tile.IEnergyTile;
import hellfirepvp.modularmachinery.common.integration.IntegrationIC2EventHandlerHelper;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.block.prop.EnergyHatchSize;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergySink;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;

@Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2")
public class TileEnergyInputHatch extends TileEnergyHatch implements IEnergySink
{
    public TileEnergyInputHatch() {
    }
    
    public TileEnergyInputHatch(final EnergyHatchSize size) {
        super(size, IOType.INPUT);
    }
    
    public void func_73660_a() {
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
    public double getDemandedEnergy() {
        return (double)Math.min((this.size.maxEnergy - this.energy) / 4L, this.size.getIC2EnergyTransmission());
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return this.size.ic2EnergyTier;
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing directionFrom, double amount, final double voltage) {
        final long addable = Math.min((this.size.maxEnergy - this.energy) / 4L, MathHelper.func_76124_d(amount));
        amount -= addable;
        this.energy = MiscUtils.clamp(this.energy + MathHelper.func_76124_d((double)(addable * 4L)), 0L, this.size.maxEnergy);
        this.markForUpdate();
        return amount;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing side) {
        return true;
    }
    
    @Nullable
    public MachineComponent provideComponent() {
        return new MachineComponent.EnergyHatch(IOType.INPUT) {
            @Override
            public IEnergyHandler getContainerProvider() {
                return TileEnergyInputHatch.this;
            }
        };
    }
}
