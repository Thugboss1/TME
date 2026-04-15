// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

public class AIButterflyWander extends AIButterflyMovement
{
    public AIButterflyWander(final EntityButterfly entity) {
        super(entity);
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (this.entity.getDestination() != null) {
            return false;
        }
        this.flightTarget = this.getRandomDestination();
        if (this.flightTarget == null) {
            if (this.entity.getState().doesMovement) {
                this.entity.setState(EnumButterflyState.HOVER);
            }
            return false;
        }
        this.entity.setDestination(this.flightTarget);
        this.entity.setState(EnumButterflyState.FLYING);
        return true;
    }
}
