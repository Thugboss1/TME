// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.entities;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;

public class AIButterflyFlee extends AIButterflyMovement
{
    public AIButterflyFlee(final EntityButterfly entity) {
        super(entity);
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        final EntityPlayer player = this.entity.field_70170_p.func_72890_a((Entity)this.entity, (double)this.entity.getButterfly().getGenome().getPrimary().getFlightDistance());
        if (player == null || player.func_70093_af()) {
            return false;
        }
        if (!this.entity.func_70635_at().func_75522_a((Entity)player)) {
            return false;
        }
        this.flightTarget = this.getRandomDestination();
        if (this.flightTarget == null) {
            return false;
        }
        if (player.func_70092_e(this.flightTarget.field_72450_a, this.flightTarget.field_72448_b, this.flightTarget.field_72449_c) < player.func_70032_d((Entity)this.entity)) {
            return false;
        }
        this.entity.setDestination(this.flightTarget);
        this.entity.setState(EnumButterflyState.FLYING);
        return true;
    }
}
