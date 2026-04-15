// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import com.meteor.extrabotany.api.ExtraBotanyAPI;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityAuraFire extends EntityThrowableCopy
{
    public EntityAuraFire(final World world) {
        super(world);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public EntityAuraFire(final World worldIn, final EntityLivingBase throwerIn) {
        super(worldIn, throwerIn);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    protected float getGravityVelocity() {
        return 0.0f;
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70173_aa > 80) {
            this.func_70106_y();
        }
        if (this.field_70170_p.field_72995_K) {
            for (int i = 0; i < 5; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.FLAME, this.field_70165_t + Math.random() * 0.4000000059604645 - 0.20000000298023224, this.field_70163_u + Math.random() * 0.4000000059604645 - 0.20000000298023224, this.field_70161_v + Math.random() * 0.4000000059604645 - 0.20000000298023224, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult pos) {
        if (this.thrower != null && this.thrower instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)this.thrower;
            final double attribute = player.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            if ((pos.field_72308_g != null || pos.field_72308_g != this.thrower) && pos.field_72308_g instanceof EntityLivingBase) {
                final float dmg = (float)(4.0 + attribute);
                ((EntityLivingBase)pos.field_72308_g).func_70097_a(DamageSource.func_76365_a(player), dmg);
                player.func_110149_m(Math.min(10.0f, player.func_110139_bj() + 1.0f));
                ManaItemHandler.requestManaExactForTool(new ItemStack(Items.field_151034_e), player, 300, true);
                if (dmg >= 40.0f) {
                    ExtraBotanyAPI.unlockAdvancement(player, "onepunchMan");
                }
                this.func_70106_y();
            }
        }
    }
}
