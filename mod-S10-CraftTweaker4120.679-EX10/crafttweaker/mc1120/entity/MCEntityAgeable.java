// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityAgeable;
import crafttweaker.api.entity.IEntityAgeable;

public class MCEntityAgeable extends MCEntityCreature implements IEntityAgeable
{
    private final EntityAgeable entityAgeable;
    
    public MCEntityAgeable(final EntityAgeable entity) {
        super((EntityCreature)entity);
        this.entityAgeable = entity;
    }
    
    @Override
    public int getGrowingAge() {
        return this.entityAgeable.func_70874_b();
    }
    
    @Override
    public void setGrowingAge(final int age) {
        this.entityAgeable.func_70873_a(age);
    }
    
    @Override
    public void ageUp(final int seconds, final boolean forced) {
        this.entityAgeable.func_175501_a(seconds, forced);
    }
    
    @Override
    public void addGrowth(final int seconds) {
        this.entityAgeable.func_110195_a(seconds);
    }
    
    @Override
    public void setScaleForAge(final boolean scaleForAge) {
        this.entityAgeable.func_98054_a(scaleForAge);
    }
}
