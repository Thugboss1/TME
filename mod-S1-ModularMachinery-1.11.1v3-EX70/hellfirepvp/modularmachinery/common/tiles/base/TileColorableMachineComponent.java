// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.nbt.NBTTagCompound;
import hellfirepvp.modularmachinery.common.data.Config;

public class TileColorableMachineComponent extends TileEntitySynchronized
{
    public int definedColor;
    
    public TileColorableMachineComponent() {
        this.definedColor = Config.machineColor;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound compound) {
        super.readCustomNBT(compound);
        if (!compound.func_74764_b("casingColor")) {
            this.definedColor = Config.machineColor;
        }
        else {
            this.definedColor = compound.func_74762_e("casingColor");
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound compound) {
        super.writeCustomNBT(compound);
        compound.func_74768_a("casingColor", this.definedColor);
    }
}
