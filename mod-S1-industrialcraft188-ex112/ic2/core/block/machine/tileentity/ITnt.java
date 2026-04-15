// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.machine.tileentity;

import ic2.core.block.EntityItnt;
import ic2.core.block.EntityIC2Explosive;
import net.minecraft.entity.EntityLivingBase;

public class ITnt extends Explosive
{
    @Override
    protected boolean explodeOnRemoval() {
        return true;
    }
    
    @Override
    protected EntityIC2Explosive getEntity(final EntityLivingBase igniter) {
        return new EntityItnt(this.func_145831_w(), this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
    }
}
