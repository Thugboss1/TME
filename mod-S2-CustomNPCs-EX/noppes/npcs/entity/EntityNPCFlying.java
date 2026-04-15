// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public abstract class EntityNPCFlying extends EntityNPCInterface
{
    public EntityNPCFlying(final World world) {
        super(world);
    }
    
    @Override
    public boolean canFly() {
        return this.ais.movementType > 0;
    }
    
    @Override
    public void func_180430_e(final float distance, final float damageMultiplier) {
        if (!this.canFly()) {
            super.func_180430_e(distance, damageMultiplier);
        }
    }
    
    protected void func_184231_a(final double y, final boolean onGroundIn, final IBlockState state, final BlockPos pos) {
        if (!this.canFly()) {
            super.func_184231_a(y, onGroundIn, state, pos);
        }
    }
    
    @Override
    public void func_191986_a(final float par1, final float par2, final float par3) {
        if (!this.canFly()) {
            super.func_191986_a(par1, par2, par3);
        }
        else {
            if (!this.func_70090_H() && this.ais.movementType == 2) {
                this.field_70181_x = -0.15;
            }
            if (this.func_70090_H() && this.ais.movementType == 1) {
                this.func_191958_b(par1, par2, par3, 0.02f);
                this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
                this.field_70159_w *= 0.800000011920929;
                this.field_70181_x *= 0.800000011920929;
                this.field_70179_y *= 0.800000011920929;
            }
            else if (this.func_180799_ab()) {
                this.func_191958_b(par1, par2, par3, 0.02f);
                this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
                this.field_70159_w *= 0.5;
                this.field_70181_x *= 0.5;
                this.field_70179_y *= 0.5;
            }
            else {
                float f2 = 0.91f;
                if (this.field_70122_E) {
                    f2 = this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b - 1.0, this.field_70161_v)).func_177230_c().field_149765_K * 0.91f;
                }
                final float f3 = 0.16277136f / (f2 * f2 * f2);
                this.func_191958_b(par1, par2, par3, this.field_70122_E ? (0.1f * f3) : 0.02f);
                f2 = 0.91f;
                if (this.field_70122_E) {
                    f2 = this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b - 1.0, this.field_70161_v)).func_177230_c().field_149765_K * 0.91f;
                }
                this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
                this.field_70159_w *= f2;
                this.field_70181_x *= f2;
                this.field_70179_y *= f2;
            }
            this.field_184618_aE = this.field_70721_aZ;
            final double d1 = this.field_70165_t - this.field_70169_q;
            final double d2 = this.field_70161_v - this.field_70166_s;
            float f4 = MathHelper.func_76133_a(d1 * d1 + d2 * d2) * 4.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            this.field_70721_aZ += (f4 - this.field_70721_aZ) * 0.4f;
            this.field_184619_aG += this.field_70721_aZ;
        }
    }
    
    public boolean func_70617_f_() {
        return false;
    }
}
