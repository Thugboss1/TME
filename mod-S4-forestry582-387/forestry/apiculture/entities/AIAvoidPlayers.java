// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.entities;

import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;

public class AIAvoidPlayers extends EntityAIBase
{
    private final EntityCreature mob;
    private final PathNavigate pathNavigator;
    private final float farSpeed;
    private final float nearSpeed;
    private final float minDistance;
    @Nullable
    private Path path;
    @Nullable
    private EntityPlayer player;
    
    public AIAvoidPlayers(final EntityCreature mob, final float minDistance, final float farSpeed, final float nearSpeed) {
        this.mob = mob;
        this.minDistance = minDistance;
        this.farSpeed = farSpeed;
        this.nearSpeed = nearSpeed;
        this.pathNavigator = mob.func_70661_as();
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        this.player = this.mob.field_70170_p.func_72890_a((Entity)this.mob, (double)this.minDistance);
        if (this.player == null) {
            return false;
        }
        if (!this.mob.func_70635_at().func_75522_a((Entity)this.player)) {
            return false;
        }
        final Vec3d randomTarget = RandomPositionGenerator.func_75461_b(this.mob, 16, 7, new Vec3d(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v));
        if (randomTarget == null) {
            return false;
        }
        if (this.player.func_70092_e(randomTarget.field_72450_a, randomTarget.field_72448_b, randomTarget.field_72449_c) < this.player.func_70032_d((Entity)this.mob)) {
            return false;
        }
        this.path = this.pathNavigator.func_75488_a(randomTarget.field_72450_a, randomTarget.field_72448_b, randomTarget.field_72449_c);
        return this.path != null;
    }
    
    public boolean func_75253_b() {
        return !this.pathNavigator.func_75500_f();
    }
    
    public void func_75249_e() {
        this.pathNavigator.func_75484_a(this.path, (double)this.farSpeed);
    }
    
    public void func_75251_c() {
        this.player = null;
    }
    
    public void func_75246_d() {
        if (this.player != null && this.mob.func_70032_d((Entity)this.player) < 49.0) {
            this.mob.func_70661_as().func_75489_a((double)this.nearSpeed);
        }
        else {
            this.mob.func_70661_as().func_75489_a((double)this.farSpeed);
        }
    }
}
