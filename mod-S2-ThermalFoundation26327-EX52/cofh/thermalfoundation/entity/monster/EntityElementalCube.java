// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntitySlime;

public abstract class EntityElementalCube extends EntitySlime
{
    public EntityElementalCube(final World world) {
        super(world);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.20000000298023224);
    }
    
    protected void func_70808_l() {
        this.field_70813_a *= 0.9f;
    }
    
    protected void func_70664_aZ() {
        this.field_70181_x = 0.42f + this.func_70809_q() * 0.1f;
        this.field_70160_al = true;
        ForgeHooks.onLivingJump((EntityLivingBase)this);
    }
    
    protected void func_70799_a(final int size, final boolean resetHealth) {
        super.func_70799_a(size, resetHealth);
        this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a((double)(size * 3));
    }
    
    protected boolean func_70800_m() {
        return true;
    }
    
    protected int func_70805_n() {
        return super.func_70805_n() + 2;
    }
    
    protected int func_70806_k() {
        return super.func_70806_k() * 4;
    }
    
    protected SoundEvent func_184601_bQ(final DamageSource damageSourceIn) {
        return this.func_189101_db() ? SoundEvents.field_187892_fv : SoundEvents.field_187760_dh;
    }
    
    protected SoundEvent func_184615_bR() {
        return this.func_189101_db() ? SoundEvents.field_187890_fu : SoundEvents.field_187758_dg;
    }
    
    protected SoundEvent func_184709_cY() {
        return this.func_189101_db() ? SoundEvents.field_187894_fw : SoundEvents.field_187764_dj;
    }
    
    protected SoundEvent func_184710_cZ() {
        return SoundEvents.field_187762_di;
    }
    
    public void func_180430_e(final float distance, final float damageMultiplier) {
    }
    
    public boolean func_70601_bi() {
        return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL;
    }
    
    public boolean func_70058_J() {
        return this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this) && this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ()).isEmpty() && !this.field_70170_p.func_72953_d(this.func_174813_aQ());
    }
}
