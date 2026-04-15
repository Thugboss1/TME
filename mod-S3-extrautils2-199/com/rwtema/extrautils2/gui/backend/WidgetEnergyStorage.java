// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.energy.IEnergyStorage;

public class WidgetEnergyStorage extends WidgetEnergy
{
    final IEnergyStorage storage;
    
    public WidgetEnergyStorage(final int x, final int y, final IEnergyStorage storage) {
        super(x, y);
        this.storage = storage;
    }
    
    @Override
    public int getCurrentEnergy() {
        return this.storage.getEnergyStored();
    }
    
    @Override
    public int getTotalEnergy() {
        return this.storage.getMaxEnergyStored();
    }
}
