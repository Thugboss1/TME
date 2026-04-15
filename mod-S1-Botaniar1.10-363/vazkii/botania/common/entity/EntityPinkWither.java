// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIAttackRanged;
import net.minecraft.world.World;
import net.minecraft.entity.boss.EntityWither;

public class EntityPinkWither extends EntityWither
{
    public EntityPinkWither(final World world) {
        super(world);
        this.field_70714_bg.field_75782_a.removeIf(entry -> entry.field_75733_a instanceof EntityAIAttackRanged);
        this.field_70715_bh.field_75782_a.removeIf(entry -> entry.field_75733_a instanceof EntityAIHurtByTarget || entry.field_75733_a instanceof EntityAINearestAttackableTarget);
    }
    
    public void func_70636_d() {
        super.func_70636_d();
        if (Math.random() < 0.1) {
            for (int j = 0; j < 3; ++j) {
                final double d10 = this.func_82214_u(j);
                final double d11 = this.func_82208_v(j);
                final double d12 = this.func_82213_w(j);
                this.field_70170_p.func_175688_a(EnumParticleTypes.HEART, d10 + this.field_70146_Z.nextGaussian() * 0.30000001192092896, d11 + this.field_70146_Z.nextGaussian() * 0.30000001192092896, d12 + this.field_70146_Z.nextGaussian() * 0.30000001192092896, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public void func_70619_bc() {
        if (this.field_70173_aa % 20 == 0) {
            this.func_70691_i(1.0f);
        }
    }
    
    protected boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        if (!player.func_70093_af()) {
            player.func_184220_m((Entity)this);
            return true;
        }
        return false;
    }
    
    protected void func_70628_a(final boolean wasRecentlyHit, final int lootingModifier) {
    }
    
    public void func_184178_b(@Nonnull final EntityPlayerMP player) {
    }
    
    private double func_82214_u(final int p_82214_1_) {
        if (p_82214_1_ <= 0) {
            return this.field_70165_t;
        }
        final float f = (this.field_70761_aq + 180 * (p_82214_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.func_76134_b(f);
        return this.field_70165_t + f2 * 1.3;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return (p_82208_1_ <= 0) ? (this.field_70163_u + 3.0) : (this.field_70163_u + 2.2);
    }
    
    private double func_82213_w(final int p_82213_1_) {
        if (p_82213_1_ <= 0) {
            return this.field_70161_v;
        }
        final float f = (this.field_70761_aq + 180 * (p_82213_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.func_76126_a(f);
        return this.field_70161_v + f2 * 1.3;
    }
}
