// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityFallingStar;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityBottledStar extends EntityThrowableCopy
{
    public EntityBottledStar(final World worldIn) {
        super(worldIn);
    }
    
    public EntityBottledStar(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    public void func_70071_h_() {
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        super.func_70071_h_();
        if (this.field_70173_aa > 130) {
            this.func_70106_y();
        }
        if (this.getThrower() != null) {
            final World world = this.getThrower().field_70170_p;
            final float range = 1.8f;
            final float drange = 2.0f * range;
            Vector3 posVec = Vector3.fromBlockPos(this.func_180425_c());
            Vector3 motVec = new Vector3((drange * Math.random() - range) * 18.0, 24.0, (drange * Math.random() - range) * 18.0);
            posVec = posVec.add(motVec);
            motVec = motVec.normalize().negate().multiply(1.5);
            final EntityFallingStar star = new EntityFallingStar(world, this.getThrower());
            star.func_70107_b(this.field_70165_t, posVec.y, this.field_70161_v);
            star.field_70159_w = motVec.x;
            star.field_70181_x = motVec.y;
            star.field_70179_y = motVec.z;
            if (this.field_70173_aa % 6 == 0 && !world.field_72995_K) {
                world.func_72838_d((Entity)star);
            }
            if (this.field_70173_aa % 4 == 0) {
                final EntityFallingStar bonusStar = new EntityFallingStar(world, this.getThrower());
                Vector3 motVec2 = new Vector3((0.5 * Math.random() - 0.25) * 18.0, 24.0, (0.5 * Math.random() - 0.25) * 18.0);
                motVec2 = motVec.normalize().negate().multiply(1.5);
                bonusStar.field_70159_w = motVec2.x;
                bonusStar.field_70181_x = motVec2.y;
                bonusStar.field_70179_y = motVec2.z;
                final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 12.0, this.field_70163_u - 12.0, this.field_70161_v - 12.0, this.field_70142_S + 12.0, this.field_70137_T + 12.0, this.field_70136_U + 12.0);
                final List<EntityLivingBase> entities = world.func_72872_a((Class)EntityLivingBase.class, axis);
                final Iterator<EntityLivingBase> iterator = entities.iterator();
                if (iterator.hasNext()) {
                    final EntityLivingBase living = iterator.next();
                    bonusStar.func_70107_b(living.field_70165_t, posVec.y, living.field_70161_v);
                    if (!world.field_72995_K) {
                        world.func_72838_d((Entity)bonusStar);
                    }
                }
            }
        }
    }
    
    @Override
    protected void func_70088_a() {
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
    }
}
