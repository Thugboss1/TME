// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.Botania;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityFallingStar extends EntityThrowableCopy
{
    public EntityFallingStar(final World world) {
        super(world);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public EntityFallingStar(final World world, final EntityLivingBase e) {
        super(world, e);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    @Override
    public void func_70071_h_() {
        super.func_70071_h_();
        final float dist = 1.5f;
        for (int i = 0; i < 10; ++i) {
            final float xs = (float)(Math.random() - 0.5) * dist;
            final float ys = (float)(Math.random() - 0.5) * dist;
            final float zs = (float)(Math.random() - 0.5) * dist;
            Botania.proxy.sparkleFX(this.field_70165_t + xs, this.field_70163_u + ys, this.field_70161_v + zs, 1.0f, 0.4f, 1.0f, 2.0f, 6);
        }
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && thrower != null) {
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70142_S, this.field_70137_T, this.field_70136_U).func_186662_g(2.0);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living == thrower) {
                    continue;
                }
                if (living.field_70737_aN == 0) {
                    this.onImpact(new RayTraceResult((Entity)living));
                    return;
                }
            }
        }
        if (this.field_70173_aa > 200) {
            this.func_70106_y();
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult pos) {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        final EntityLivingBase thrower = this.getThrower();
        if (pos.field_72308_g != null && thrower != null && pos.field_72308_g != thrower && !pos.field_72308_g.field_70128_L) {
            if (thrower instanceof EntityPlayer) {
                pos.field_72308_g.func_70097_a(DamageSource.func_76365_a((EntityPlayer)thrower), (Math.random() < 0.25) ? 10.0f : 5.0f);
            }
            else {
                pos.field_72308_g.func_70097_a(DamageSource.field_76377_j, (Math.random() < 0.25) ? 10.0f : 5.0f);
            }
        }
        if (pos.func_178782_a() != null) {
            final IBlockState state = this.field_70170_p.func_180495_p(pos.func_178782_a());
            if (ConfigHandler.blockBreakParticles && !state.func_177230_c().isAir(state, (IBlockAccess)this.field_70170_p, pos.func_178782_a())) {
                this.field_70170_p.func_175718_b(2001, pos.func_178782_a(), Block.func_176210_f(state));
            }
        }
        this.func_70106_y();
    }
}
