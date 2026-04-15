// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityLookHelper;

public class EntityLookHelperUnlimitedPitch extends EntityLookHelper
{
    public EntityLookHelperUnlimitedPitch(final EntityLiving entity) {
        super(entity);
    }
    
    public void func_75649_a() {
        if (this.field_75655_d) {
            this.field_75655_d = false;
            final double d0 = this.field_75656_e - this.field_75659_a.field_70165_t;
            final double d2 = this.field_75653_f - (this.field_75659_a.field_70163_u + this.field_75659_a.func_70047_e());
            final double d3 = this.field_75654_g - this.field_75659_a.field_70161_v;
            final double d4 = MathHelper.func_76133_a(d0 * d0 + d3 * d3);
            final float f = (float)Math.toDegrees(MathHelper.func_181159_b(d3, d0)) - 90.0f;
            final float f2 = (float)(-Math.toDegrees(MathHelper.func_181159_b(d2, d4)));
            this.field_75659_a.field_70125_A = this.func_75652_a(this.field_75659_a.field_70125_A, f2, this.field_75658_c);
            this.field_75659_a.field_70759_as = this.func_75652_a(this.field_75659_a.field_70759_as, f, this.field_75657_b);
        }
        else {
            this.field_75659_a.field_70759_as = this.func_75652_a(this.field_75659_a.field_70759_as, this.field_75659_a.field_70761_aq, 10.0f);
        }
        final float f3 = MathHelper.func_76142_g(this.field_75659_a.field_70759_as - this.field_75659_a.field_70761_aq);
        if (!this.field_75659_a.func_70661_as().func_75500_f()) {
            if (f3 < -75.0f) {
                this.field_75659_a.field_70759_as = this.field_75659_a.field_70761_aq - 75.0f;
            }
            if (f3 > 75.0f) {
                this.field_75659_a.field_70759_as = this.field_75659_a.field_70761_aq + 75.0f;
            }
        }
    }
}
