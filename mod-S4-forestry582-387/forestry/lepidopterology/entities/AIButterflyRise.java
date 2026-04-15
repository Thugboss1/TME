// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import net.minecraft.util.math.Vec3d;

public class AIButterflyRise extends AIButterflyMovement
{
    public AIButterflyRise(final EntityButterfly entity) {
        super(entity);
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (this.entity.getDestination() != null) {
            return false;
        }
        if (!this.entity.field_70123_F && this.entity.func_70681_au().nextInt(64) != 0) {
            return false;
        }
        this.flightTarget = this.getRandomDestinationUpwards();
        if (this.flightTarget == null) {
            if (this.entity.getState().doesMovement) {
                this.entity.setState(EnumButterflyState.HOVER);
            }
            return false;
        }
        this.entity.setDestination(this.flightTarget);
        this.entity.setState(EnumButterflyState.RISING);
        return true;
    }
    
    @Override
    public boolean func_75253_b() {
        if (this.entity.getState() != EnumButterflyState.RISING) {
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
    
    @Override
    public void func_75246_d() {
        if (this.entity.func_70090_H()) {
            this.flightTarget = this.getRandomDestinationUpwards();
        }
        else if (this.entity.field_70124_G && this.entity.func_70681_au().nextInt(62) == 0) {
            this.flightTarget = null;
        }
        this.entity.setDestination(this.flightTarget);
        this.entity.changeExhaustion(1);
    }
}
