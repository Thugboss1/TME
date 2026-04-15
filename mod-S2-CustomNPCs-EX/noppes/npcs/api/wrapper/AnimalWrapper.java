// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.entity.EntityLiving;
import noppes.npcs.api.entity.IAnimal;
import net.minecraft.entity.passive.EntityAnimal;

public class AnimalWrapper<T extends EntityAnimal> extends EntityLivingWrapper<T> implements IAnimal
{
    public AnimalWrapper(final T entity) {
        super((EntityLiving)entity);
    }
    
    @Override
    public int getType() {
        return 4;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 4 || super.typeOf(type);
    }
}
