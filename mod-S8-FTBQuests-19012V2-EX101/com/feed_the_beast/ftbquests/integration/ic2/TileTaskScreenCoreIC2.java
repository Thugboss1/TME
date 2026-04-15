// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.ic2;

import com.feed_the_beast.ftbquests.quest.task.TaskData;
import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyEmitter;
import ic2.api.energy.tile.IEnergyTile;
import net.minecraft.tileentity.TileEntity;
import ic2.api.energy.EnergyNet;
import ic2.api.energy.tile.IEnergySink;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;

public class TileTaskScreenCoreIC2 extends TileTaskScreenCore implements IEnergySink
{
    @Override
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
        final TaskData d = this.getTaskData();
        if (d instanceof IC2EnergyTask.Data && d.task.quest.canStartTasks(d.data)) {
            final IC2EnergyTask.Data data = (IC2EnergyTask.Data)d;
            long e = ((IC2EnergyTask)data.task).value - data.progress;
            if (((IC2EnergyTask)data.task).maxInput > 0L) {
                e = Math.min(((IC2EnergyTask)data.task).maxInput, e);
            }
            return (double)e;
        }
        return 0.0;
    }
    
    public int getSinkTier() {
        return 4;
    }
    
    public double injectEnergy(final EnumFacing facing, final double amount, final double voltage) {
        final TaskData d = this.getTaskData();
        if (d instanceof IC2EnergyTask.Data && d.task.quest.canStartTasks(d.data)) {
            return ((IC2EnergyTask.Data)d).injectEnergy(amount);
        }
        return amount;
    }
}
