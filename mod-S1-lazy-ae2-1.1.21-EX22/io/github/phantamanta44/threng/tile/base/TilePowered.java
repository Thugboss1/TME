// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile.base;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import io.github.phantamanta44.libnine.capability.impl.L9AspectEnergy;
import io.github.phantamanta44.libnine.component.reservoir.RatedIntReservoir;
import net.minecraftforge.energy.CapabilityEnergy;
import io.github.phantamanta44.libnine.capability.provider.CapabilityBrokerDirPredicated;
import io.github.phantamanta44.libnine.component.reservoir.SimpleIntReservoir;
import io.github.phantamanta44.libnine.util.data.serialization.AutoSerialize;
import io.github.phantamanta44.libnine.component.reservoir.IIntReservoir;
import io.github.phantamanta44.libnine.tile.L9TileEntityTicking;

public abstract class TilePowered extends L9TileEntityTicking
{
    @AutoSerialize
    protected final IIntReservoir energy;
    
    public TilePowered(final int energyBuffer) {
        (this.energy = (IIntReservoir)new SimpleIntReservoir(energyBuffer)).onQuantityChange((o, n) -> this.setDirty());
        this.markRequiresSync();
    }
    
    protected CapabilityBrokerDirPredicated initCapabilities() {
        return new CapabilityBrokerDirPredicated().with(CapabilityEnergy.ENERGY, (Object)new L9AspectEnergy((IIntReservoir)new RatedIntReservoir(this.energy, -1, 0)));
    }
}
