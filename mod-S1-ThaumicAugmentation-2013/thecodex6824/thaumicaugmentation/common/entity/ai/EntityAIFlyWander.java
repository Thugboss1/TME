// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.entity.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityFlying;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIFlyWander extends EntityAIBase
{
    protected EntityFlying entity;
    protected BlockPos dest;
    protected float speed;
    
    public EntityAIFlyWander(final EntityFlying flying, final float flySpeed) {
        this.entity = flying;
        this.func_75248_a(1);
        this.speed = flySpeed;
    }
    
    public boolean func_75250_a() {
        return this.entity.func_70638_az() == null;
    }
    
    public boolean func_75253_b() {
        return this.func_75250_a();
    }
    
    public void func_75249_e() {
        final Random rand = this.entity.func_70681_au();
        boolean ground = false;
        for (int i = 1; i < 6; ++i) {
            final IBlockState below = this.entity.func_130014_f_().func_180495_p(this.entity.func_180425_c().func_177979_c(i));
            final AxisAlignedBB box = below.func_185890_d((IBlockAccess)this.entity.func_130014_f_(), this.dest);
            if (box != null && box != Block.field_185506_k) {
                ground = true;
                break;
            }
        }
        this.dest = this.entity.func_180425_c().func_177982_a(rand.nextInt(7) - rand.nextInt(7), ground ? (rand.nextInt(5) - 2) : (rand.nextInt(5) - 3), rand.nextInt(7) - rand.nextInt(7));
    }
    
    public void func_75246_d() {
        boolean newPos = false;
        if (!this.entity.func_130014_f_().func_175667_e(this.dest)) {
            newPos = true;
        }
        if (!newPos) {
            final IBlockState destState = this.entity.func_130014_f_().func_180495_p(this.dest);
            final AxisAlignedBB box = destState.func_185890_d((IBlockAccess)this.entity.func_130014_f_(), this.dest);
            if ((box != null && box != Block.field_185506_k) || this.entity.func_130014_f_().func_189509_E(this.dest)) {
                newPos = true;
            }
        }
        if (newPos || this.entity.func_174831_c(this.dest) < 4.0 || this.entity.func_70681_au().nextInt(30) == 0) {
            final Random rand = this.entity.func_70681_au();
            boolean ground = false;
            for (int i = 1; i < 6; ++i) {
                final IBlockState below = this.entity.func_130014_f_().func_180495_p(this.entity.func_180425_c().func_177979_c(i));
                final AxisAlignedBB box2 = below.func_185890_d((IBlockAccess)this.entity.func_130014_f_(), this.dest);
                if (box2 != null && box2 != Block.field_185506_k) {
                    ground = true;
                    break;
                }
            }
            this.dest = this.entity.func_180425_c().func_177982_a(rand.nextInt(7) - rand.nextInt(7), ground ? (rand.nextInt(5) - 2) : (rand.nextInt(5) - 3), rand.nextInt(7) - rand.nextInt(7));
        }
        final double x = this.dest.func_177958_n() + 0.5 - this.entity.field_70165_t;
        final double y = this.dest.func_177956_o() + 0.1 - this.entity.field_70163_u;
        final double z = this.dest.func_177952_p() + 0.5 - this.entity.field_70161_v;
        final EntityFlying entity = this.entity;
        entity.field_70159_w += (Math.signum(x) * 0.5 - this.entity.field_70159_w) * this.speed;
        final EntityFlying entity2 = this.entity;
        entity2.field_70181_x += (Math.signum(y) * 0.7 - this.entity.field_70181_x) * this.speed;
        final EntityFlying entity3 = this.entity;
        entity3.field_70179_y += (Math.signum(z) * 0.5 - this.entity.field_70179_y) * this.speed;
        this.entity.field_70133_I = true;
        final float yaw = (float)Math.toDegrees(Math.atan2(this.entity.field_70179_y, this.entity.field_70159_w)) - 90.0f;
        final EntityFlying entity4 = this.entity;
        entity4.field_70177_z += MathHelper.func_76142_g(yaw - this.entity.field_70177_z);
        this.entity.field_191988_bg = 0.15f;
    }
}
