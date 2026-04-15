// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityThrowable;
import crafttweaker.api.entity.IEntityThrowable;

public class MCEntityThrowable extends MCEntity implements IEntityThrowable
{
    private final EntityThrowable entityThrowable;
    
    public MCEntityThrowable(final EntityThrowable entityThrowable) {
        super((Entity)entityThrowable);
        this.entityThrowable = entityThrowable;
    }
    
    @Override
    public void shoot(final double x, final double y, final double z, final float velocity, final float inaccuracy) {
        this.entityThrowable.func_70186_c(x, y, z, velocity, inaccuracy);
    }
    
    @Override
    public IEntityLivingBase getThrower() {
        return CraftTweakerMC.getIEntityLivingBase(this.entityThrowable.func_85052_h());
    }
    
    @Override
    public int getThrowableShake() {
        return this.entityThrowable.field_70191_b;
    }
}
