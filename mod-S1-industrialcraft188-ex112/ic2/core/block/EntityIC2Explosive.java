// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.nbt.NBTTagCompound;
import ic2.core.ExplosionIC2;
import net.minecraft.util.EnumParticleTypes;
import ic2.core.IC2;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;

public class EntityIC2Explosive extends Entity
{
    public DamageSource damageSource;
    public EntityLivingBase igniter;
    public int fuse;
    public float explosivePower;
    public int radiationRange;
    public float dropRate;
    public float damageVsEntitys;
    public IBlockState renderBlockState;
    
    public EntityIC2Explosive(final World world) {
        super(world);
        this.fuse = 80;
        this.explosivePower = 4.0f;
        this.radiationRange = 0;
        this.dropRate = 0.3f;
        this.damageVsEntitys = 1.0f;
        this.renderBlockState = Blocks.field_150346_d.func_176223_P();
        this.field_70156_m = true;
        this.func_70105_a(0.98f, 0.98f);
    }
    
    public EntityIC2Explosive(final World world, final double x, final double y, final double z, final int fuse, final float power, final float dropRate, final float damage, final IBlockState renderBlockState, final int radiationRange) {
        this(world);
        this.func_70107_b(x, y, z);
        final float f = (float)(Math.random() * 3.1415927410125732 * 2.0);
        this.field_70159_w = -MathHelper.func_76126_a(f * 3.141593f / 180.0f) * 0.02f;
        this.field_70181_x = 0.20000000298023224;
        this.field_70179_y = -MathHelper.func_76134_b(f * 3.141593f / 180.0f) * 0.02f;
        this.field_70169_q = x;
        this.field_70167_r = y;
        this.field_70166_s = z;
        this.fuse = fuse;
        this.explosivePower = power;
        this.radiationRange = radiationRange;
        this.dropRate = dropRate;
        this.damageVsEntitys = damage;
        this.renderBlockState = renderBlockState;
    }
    
    protected void func_70088_a() {
    }
    
    protected boolean func_70041_e_() {
        return false;
    }
    
    public boolean func_70067_L() {
        return !this.field_70128_L;
    }
    
    public void func_70071_h_() {
        this.field_70169_q = this.field_70165_t;
        this.field_70167_r = this.field_70163_u;
        this.field_70166_s = this.field_70161_v;
        this.field_70181_x -= 0.04;
        this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
        this.field_70159_w *= 0.98;
        this.field_70181_x *= 0.98;
        this.field_70179_y *= 0.98;
        if (this.field_70122_E) {
            this.field_70159_w *= 0.7;
            this.field_70179_y *= 0.7;
            this.field_70181_x *= -0.5;
        }
        if (this.fuse-- <= 0) {
            this.func_70106_y();
            if (IC2.platform.isSimulating()) {
                this.explode();
            }
        }
        else {
            this.func_130014_f_().func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    private void explode() {
        final ExplosionIC2 explosion = new ExplosionIC2(this.func_130014_f_(), this, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.explosivePower, this.dropRate, (this.radiationRange > 0) ? ExplosionIC2.Type.Nuclear : ExplosionIC2.Type.Normal, this.igniter, this.radiationRange);
        explosion.doExplosion();
    }
    
    protected void func_70014_b(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74774_a("Fuse", (byte)this.fuse);
    }
    
    protected void func_70037_a(final NBTTagCompound nbttagcompound) {
        this.fuse = nbttagcompound.func_74771_c("Fuse");
    }
    
    public EntityIC2Explosive setIgniter(final EntityLivingBase igniter1) {
        this.igniter = igniter1;
        return this;
    }
}
