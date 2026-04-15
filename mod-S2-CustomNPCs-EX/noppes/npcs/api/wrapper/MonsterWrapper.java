// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.entity.EntityLiving;
import noppes.npcs.api.entity.IMonster;
import net.minecraft.entity.monster.EntityMob;

public class MonsterWrapper<T extends EntityMob> extends EntityLivingWrapper<T> implements IMonster
{
    public MonsterWrapper(final T entity) {
        super((EntityLiving)entity);
    }
    
    @Override
    public int getType() {
        return 3;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 3 || super.typeOf(type);
    }
}
