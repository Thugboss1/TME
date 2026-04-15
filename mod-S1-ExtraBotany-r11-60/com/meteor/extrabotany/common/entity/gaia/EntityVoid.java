// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.meteor.extrabotany.common.entity.EntityThrowableCopy;

public class EntityVoid extends EntityThrowableCopy
{
    public EntityVoid(final World worldIn) {
        super(worldIn);
    }
    
    public EntityVoid(final EntityLivingBase thrower) {
        super(thrower.field_70170_p);
    }
    
    @Override
    protected void func_70088_a() {
    }
    
    @Override
    public void func_70071_h_() {
        final double field_70159_w = 0.0;
        this.field_70179_y = field_70159_w;
        this.field_70181_x = field_70159_w;
        this.field_70159_w = field_70159_w;
        if (this.field_70173_aa > 60) {
            this.func_70106_y();
        }
        if (!this.getPlayerAround().isEmpty()) {
            for (final EntityLivingBase entityLivingBase : this.getPlayerAround()) {
                final EntityLivingBase player = entityLivingBase;
                entityLivingBase.field_70159_w *= 0.11999999731779099;
                final EntityLivingBase entityLivingBase2 = player;
                entityLivingBase2.field_70181_x *= 0.11999999731779099;
                final EntityLivingBase entityLivingBase3 = player;
                entityLivingBase3.field_70179_y *= 0.11999999731779099;
            }
        }
    }
    
    private List<EntityLivingBase> getPlayerAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 1.5f;
        return this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
    }
}
