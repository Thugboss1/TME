// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory.base;

import java.util.Objects;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.entity.player.InventoryPlayer;
import io.github.phantamanta44.libnine.gui.L9Container;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerEnergized<T extends TileEntity> extends L9Container
{
    protected final T tile;
    
    public ContainerEnergized(final T tile, final InventoryPlayer ipl) {
        super(ipl);
        this.tile = tile;
    }
    
    public IEnergyStorage getEnergyStorage() {
        return Objects.requireNonNull(this.tile.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
    }
}
