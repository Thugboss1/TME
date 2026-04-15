// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.entity.EntityLiving;
import noppes.npcs.api.entity.IVillager;
import net.minecraft.entity.passive.EntityVillager;

public class VillagerWrapper<T extends EntityVillager> extends EntityLivingWrapper<T> implements IVillager
{
    public VillagerWrapper(final T entity) {
        super((EntityLiving)entity);
    }
    
    public int getProfession() {
        return this.entity.func_70946_n();
    }
    
    public String getCareer() {
        return this.entity.getProfessionForge().getCareer(this.entity.field_175563_bv).getName();
    }
    
    @Override
    public int getType() {
        return 9;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 9 || super.typeOf(type);
    }
}
