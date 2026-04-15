// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import net.minecraft.util.math.AxisAlignedBB;
import net.ndrei.teslacorelib.tileentities.ElectricTileEntity;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class EnergyFieldProviderTile extends WorkingAreaElectricMachine
{
    public EnergyFieldProviderTile() {
        super(ElectricTileEntity.class.getName().hashCode());
    }
    
    @Override
    public float work() {
        return 0.0f;
    }
    
    @Override
    public AxisAlignedBB getWorkingArea() {
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1)).func_72314_b((double)(this.getRadius() * 2 + 3), (double)(this.getRadius() * 2 + 3), (double)(this.getRadius() * 2 + 3));
    }
    
    public float consumeWorkEnergy(final long consume) {
        return (float)this.getEnergyStorage().takePower(consume);
    }
}
