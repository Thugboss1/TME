// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.IThrowable;
import net.minecraft.entity.projectile.EntityThrowable;

public class ThrowableWrapper<T extends EntityThrowable> extends EntityWrapper<T> implements IThrowable
{
    public ThrowableWrapper(final T entity) {
        super((Entity)entity);
    }
    
    @Override
    public int getType() {
        return 11;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 11 || super.typeOf(type);
    }
}
