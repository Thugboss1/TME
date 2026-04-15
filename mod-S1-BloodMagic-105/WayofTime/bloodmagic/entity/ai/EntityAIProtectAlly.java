// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.List;
import com.google.common.base.Predicate;
import WayofTime.bloodmagic.entity.mob.EntityAspectedDemonBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIProtectAlly extends EntityAIBase
{
    private final EntityCorruptedSheep entity;
    private final World world;
    int castTimer;
    
    public EntityAIProtectAlly(final EntityCorruptedSheep entity) {
        this.entity = entity;
        this.world = entity.func_130014_f_();
        this.func_75248_a(7);
    }
    
    public int getCastTimer() {
        return this.castTimer;
    }
    
    public boolean func_75250_a() {
        final AxisAlignedBB bb = new AxisAlignedBB(this.entity.field_70165_t - 0.5, this.entity.field_70163_u - 0.5, this.entity.field_70161_v - 0.5, this.entity.field_70165_t + 0.5, this.entity.field_70163_u + 0.5, this.entity.field_70161_v + 0.5).func_186662_g(5.0);
        final List<EntityLivingBase> list = this.world.func_175647_a((Class)EntityLivingBase.class, bb, (Predicate)new EntityAspectedDemonBase.WillTypePredicate(this.entity.getType()));
        for (final EntityLivingBase testEntity : list) {
            if (testEntity != this.entity && this.entity.canProtectAlly(testEntity)) {
                return true;
            }
        }
        return false;
    }
    
    public void func_75249_e() {
        this.castTimer = 100;
        this.world.func_72960_a((Entity)this.entity, (byte)53);
        this.entity.func_70661_as().func_75499_g();
    }
    
    public void func_75251_c() {
        this.castTimer = 0;
    }
    
    public boolean func_75253_b() {
        return this.castTimer > 0;
    }
    
    public void func_75246_d() {
        this.castTimer = Math.max(0, this.castTimer - 1);
        if (this.castTimer == 0) {
            final AxisAlignedBB bb = new AxisAlignedBB(this.entity.field_70165_t - 0.5, this.entity.field_70163_u - 0.5, this.entity.field_70161_v - 0.5, this.entity.field_70165_t + 0.5, this.entity.field_70163_u + 0.5, this.entity.field_70161_v + 0.5).func_186662_g(5.0);
            final List<EntityLivingBase> list = this.world.func_175647_a((Class)EntityLivingBase.class, bb, (Predicate)new EntityAspectedDemonBase.WillTypePredicate(this.entity.getType()));
            for (final EntityLivingBase testEntity : list) {
                if (testEntity != this.entity && this.entity.applyProtectionToAlly(testEntity)) {
                    return;
                }
            }
        }
    }
}
