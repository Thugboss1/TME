// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraft.world.EnumDifficulty;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.village.Village;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import mca.entity.EntityVillagerMCA;

abstract class EntityVillagerVampirismMCA extends EntityVillagerMCA
{
    protected boolean peaceful;
    @Nullable
    protected IVampirismVillage vampirismVillage;
    private int randomTickDivider;
    
    @Nullable
    private static IVampirismVillage getNearestVillage(final World w, final BlockPos pos, final int r) {
        final Village v = w.field_72982_D.func_176056_a(pos, r);
        if (v != null) {
            return VampirismAPI.getVampirismVillage(v);
        }
        return null;
    }
    
    public EntityVillagerVampirismMCA(final World worldIn) {
        super(worldIn);
        this.peaceful = false;
    }
    
    public boolean func_70652_k(final Entity entity) {
        float f = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        int i = 0;
        if (entity instanceof EntityLivingBase) {
            f += EnchantmentHelper.func_152377_a(this.func_184614_ca(), ((EntityLivingBase)entity).func_70668_bt());
            i += EnchantmentHelper.func_77501_a((EntityLivingBase)this);
        }
        final boolean flag = entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), f);
        if (flag) {
            if (i > 0) {
                entity.func_70024_g((double)(-MathHelper.func_76126_a(this.field_70177_z * 3.1415927f / 180.0f) * i * 0.5f), 0.1, (double)(MathHelper.func_76134_b(this.field_70177_z * 3.1415927f / 180.0f) * i * 0.5f));
                this.field_70159_w *= 0.6;
                this.field_70179_y *= 0.6;
            }
            final int j = EnchantmentHelper.func_90036_a((EntityLivingBase)this);
            if (j > 0) {
                entity.func_70015_d(j * 4);
            }
            this.func_174815_a((EntityLivingBase)this, entity);
        }
        return flag;
    }
    
    public boolean func_70097_a(final DamageSource src, final float amount) {
        if (this.func_180431_b(src)) {
            return false;
        }
        if (super.func_70097_a(src, amount)) {
            final Entity entity = src.func_76346_g();
            if (entity instanceof EntityLivingBase) {
                this.func_70624_b((EntityLivingBase)entity);
            }
            return true;
        }
        return false;
    }
    
    public boolean func_70601_bi() {
        return (this.peaceful || this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL) && super.func_70601_bi();
    }
    
    public void func_70636_d() {
        this.func_82168_bl();
        super.func_70636_d();
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && !this.peaceful && this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
        }
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        if (this.func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111264_e) == null) {
            this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        }
    }
    
    protected void func_70619_bc() {
        super.func_70619_bc();
        final int randomTickDivider = this.randomTickDivider - 1;
        this.randomTickDivider = randomTickDivider;
        if (randomTickDivider <= 0) {
            this.randomTickDivider = 70 + this.field_70146_Z.nextInt(50);
            this.vampirismVillage = getNearestVillage(this.field_70170_p, this.func_180425_c(), 32);
        }
    }
}
