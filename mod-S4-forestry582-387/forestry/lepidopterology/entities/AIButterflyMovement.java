// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;

public abstract class AIButterflyMovement extends AIButterflyBase
{
    @Nullable
    protected Vec3d flightTarget;
    
    protected AIButterflyMovement(final EntityButterfly entity) {
        super(entity);
    }
    
    public boolean func_75253_b() {
        if (this.entity.getState() != EnumButterflyState.FLYING) {
            return false;
        }
        if (this.flightTarget == null) {
            return false;
        }
        if (this.entity.getDestination() == null || !this.entity.getDestination().equals((Object)this.flightTarget)) {
            return false;
        }
        if (this.entity.getDestination().func_72436_e(this.entity.func_174791_d()) > 2.0) {
            return true;
        }
        this.entity.setDestination(null);
        return false;
    }
    
    public void func_75246_d() {
        if (this.entity.func_70090_H()) {
            this.flightTarget = this.getRandomDestinationUpwards();
        }
        else if (this.entity.field_70132_H) {
            this.flightTarget = (this.entity.func_70681_au().nextBoolean() ? this.getRandomDestination() : null);
        }
        else if (this.entity.field_70170_p.field_73012_v.nextInt(300) == 0) {
            this.flightTarget = this.getRandomDestination();
        }
        this.entity.setDestination(this.flightTarget);
        this.entity.changeExhaustion(1);
    }
    
    public void func_75249_e() {
    }
    
    public void func_75251_c() {
        this.flightTarget = null;
    }
}
