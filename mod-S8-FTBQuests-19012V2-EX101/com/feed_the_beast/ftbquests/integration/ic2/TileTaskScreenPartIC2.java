// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.ic2;

import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.tile.IEnergyTile;
import net.minecraft.tileentity.TileEntity;
import ic2.api.energy.EnergyNet;
import ic2.api.energy.tile.IEnergySink;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;

public class TileTaskScreenPartIC2 extends TileTaskScreenPart implements IEnergySink
{
    public void onLoad() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            EnergyNet.instance.addTile((TileEntity)this);
        }
    }
    
    public void func_145843_s() {
        if (!this.func_145837_r() && this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            EnergyNet.instance.removeTile((IEnergyTile)this);
        }
        super.func_145843_s();
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing facing) {
        return true;
    }
    
    public double getDemandedEnergy() {
        final TileTaskScreenCore screen = this.getScreen();
        return (screen instanceof TileTaskScreenCoreIC2) ? ((TileTaskScreenCoreIC2)screen).getDemandedEnergy() : 0.0;
    }
    
    public int getSinkTier() {
        return 4;
    }
    
    public double injectEnergy(final EnumFacing facing, final double amount, final double voltage) {
        final TileTaskScreenCore screen = this.getScreen();
        return (screen instanceof TileTaskScreenCoreIC2) ? ((TileTaskScreenCoreIC2)screen).injectEnergy(facing, amount, voltage) : amount;
    }
}
