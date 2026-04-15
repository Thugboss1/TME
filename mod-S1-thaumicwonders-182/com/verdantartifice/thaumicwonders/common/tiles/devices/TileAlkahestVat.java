// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileAlkahestVat extends TileTW implements ITickable
{
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            this.drawEffects();
        }
    }
    
    protected void drawEffects() {
        FXDispatcher.INSTANCE.crucibleFroth(this.field_174879_c.func_177958_n() + 0.2f + this.field_145850_b.field_73012_v.nextFloat() * 0.6f, this.field_174879_c.func_177956_o() + this.getFluidHeight(), this.field_174879_c.func_177952_p() + 0.2f + this.field_145850_b.field_73012_v.nextFloat() * 0.6f);
    }
    
    protected float getFluidHeight() {
        return 0.8f;
    }
}
