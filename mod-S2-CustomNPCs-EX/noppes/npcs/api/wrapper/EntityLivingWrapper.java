// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.api.entity.IEntity;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.entity.IEntityLivingBase;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.IPos;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.api.entity.IEntityLiving;
import net.minecraft.entity.EntityLiving;

public class EntityLivingWrapper<T extends EntityLiving> extends EntityLivingBaseWrapper<T> implements IEntityLiving
{
    public EntityLivingWrapper(final T entity) {
        super((EntityLivingBase)entity);
    }
    
    @Override
    public void navigateTo(final double x, final double y, final double z, final double speed) {
        this.entity.func_70661_as().func_75499_g();
        this.entity.func_70661_as().func_75492_a(x, y, z, speed * 0.7);
    }
    
    @Override
    public void clearNavigation() {
        this.entity.func_70661_as().func_75499_g();
    }
    
    @Override
    public IPos getNavigationPath() {
        if (!this.isNavigating()) {
            return null;
        }
        final PathPoint point = this.entity.func_70661_as().func_75505_d().func_75870_c();
        if (point == null) {
            return null;
        }
        return new BlockPosWrapper(new BlockPos(point.field_75839_a, point.field_75837_b, point.field_75838_c));
    }
    
    @Override
    public boolean isNavigating() {
        return !this.entity.func_70661_as().func_75500_f();
    }
    
    @Override
    public boolean isAttacking() {
        return super.isAttacking() || this.entity.func_70638_az() != null;
    }
    
    @Override
    public void setAttackTarget(final IEntityLivingBase living) {
        if (living == null) {
            this.entity.func_70624_b((EntityLivingBase)null);
        }
        else {
            this.entity.func_70624_b(living.getMCEntity());
        }
        super.setAttackTarget(living);
    }
    
    @Override
    public IEntityLivingBase getAttackTarget() {
        final IEntityLivingBase base = (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)this.entity.func_70638_az());
        return (base != null) ? base : super.getAttackTarget();
    }
    
    @Override
    public boolean canSeeEntity(final IEntity entity) {
        return this.entity.func_70635_at().func_75522_a(entity.getMCEntity());
    }
    
    @Override
    public void jump() {
        this.entity.func_70683_ar().func_75660_a();
    }
}
