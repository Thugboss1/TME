// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.projectile;

import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntitySoulSnare extends EntityThrowable
{
    public EntitySoulSnare(final World worldIn) {
        super(worldIn);
    }
    
    public EntitySoulSnare(final World worldIn, final EntityLivingBase throwerIn) {
        super(worldIn, throwerIn);
    }
    
    public EntitySoulSnare(final World worldIn, final double x, final double y, final double z) {
        super(worldIn, x, y, z);
    }
    
    protected void func_70184_a(final RayTraceResult result) {
        if (result.field_72308_g == this.func_85052_h() || this.field_70173_aa < 2 || this.func_130014_f_().field_72995_K) {
            return;
        }
        if (result.field_72308_g instanceof EntityLivingBase) {
            if (result.field_72308_g.func_130014_f_().field_73012_v.nextDouble() < 0.25) {
                ((EntityLivingBase)result.field_72308_g).func_70690_d(new PotionEffect(RegistrarBloodMagic.SOUL_SNARE, 300, 0));
            }
            result.field_72308_g.func_70097_a(DamageSource.func_76356_a((Entity)this, (Entity)this.func_85052_h()), 0.0f);
        }
        for (int j = 0; j < 8; ++j) {
            this.func_130014_f_().func_175688_a(EnumParticleTypes.SNOWBALL, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
        this.func_70106_y();
    }
}
