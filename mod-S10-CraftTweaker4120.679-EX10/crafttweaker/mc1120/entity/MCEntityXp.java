// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import crafttweaker.api.entity.IEntityXp;

public class MCEntityXp extends MCEntity implements IEntityXp
{
    private final EntityXPOrb entityXPOrb;
    
    public MCEntityXp(final EntityXPOrb entityXPOrb) {
        super((Entity)entityXPOrb);
        this.entityXPOrb = entityXPOrb;
    }
    
    @Override
    public float getXp() {
        return (float)this.entityXPOrb.func_70526_d();
    }
    
    @Override
    public void setXp(final int xp) {
        this.entityXPOrb.field_70530_e = xp;
    }
}
