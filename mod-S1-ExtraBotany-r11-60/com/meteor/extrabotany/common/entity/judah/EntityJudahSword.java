// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.judah;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntityJudahSword extends Entity
{
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_STARTPOS = "startpos";
    private static final String TAG_ENDPOS = "endpos";
    private static final DataParameter<Float> DAMAGE;
    private static final DataParameter<BlockPos> STARTPOS;
    private static final DataParameter<BlockPos> ENDPOS;
    
    public EntityJudahSword(final World world) {
        super(world);
    }
    
    public EntityJudahSword(final World world, final BlockPos start, final BlockPos end) {
        super(world);
        this.setStartPos(start);
        this.setEndPos(end);
    }
    
    public void func_70088_a() {
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSword.DAMAGE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSword.STARTPOS, (Object)BlockPos.field_177992_a);
        this.field_70180_af.func_187214_a((DataParameter)EntityJudahSword.ENDPOS, (Object)BlockPos.field_177992_a);
    }
    
    public void func_70071_h_() {
        final float r = 1.0f;
        final float g = 0.7f;
        final float b = 0.7f;
        Botania.proxy.sparkleFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, r, g, b, 1.8f, 25);
        final BlockPos start = this.getStartPos();
        final BlockPos end = this.getEndPos();
        Vec3d motion = new Vec3d((double)(end.func_177958_n() - start.func_177958_n()), (double)(end.func_177956_o() - start.func_177956_o()), (double)(end.func_177952_p() - start.func_177952_p()));
        motion = motion.func_72432_b().func_186678_a(0.75);
        this.field_70165_t += motion.field_72450_a;
        this.field_70161_v += motion.field_72449_c;
        this.field_70163_u += motion.field_72448_b;
        for (final EntityLivingBase entity : this.getEntitiesCollided()) {
            if (entity instanceof EntityPlayer) {
                continue;
            }
            entity.func_70097_a(DamageSource.field_76376_m.func_76348_h().func_151518_m(), this.getDamage() * 0.2f);
            entity.field_70172_ad = 0;
            entity.func_70097_a(DamageSource.field_76371_c.func_76348_h().func_151518_m().func_76361_j(), this.getDamage() * 0.2f);
            entity.func_70015_d(5);
        }
        super.func_70071_h_();
        if (this.func_180425_c().func_177958_n() >= end.func_177958_n() - 1 && this.func_180425_c().func_177958_n() <= end.func_177958_n() + 1 && this.func_180425_c().func_177952_p() >= end.func_177952_p() - 1 && this.func_180425_c().func_177952_p() <= end.func_177952_p() + 1) {
            final Vec3d oldPosVec = new Vec3d((double)start.func_177958_n(), (double)start.func_177956_o(), (double)start.func_177952_p());
            final Vec3d newPosVec = new Vec3d((double)end.func_177958_n(), (double)end.func_177956_o(), (double)end.func_177952_p());
            for (final EntityLivingBase entity2 : this.getEntitiesAround()) {
                if (entity2 instanceof EntityPlayer) {
                    continue;
                }
                final RayTraceResult rtr = entity2.func_174813_aQ().func_186662_g(1.8).func_72327_a(oldPosVec, newPosVec);
                if (rtr == null) {
                    continue;
                }
                entity2.func_70097_a(DamageSource.field_76376_m.func_76348_h().func_151518_m(), this.getDamage() * 0.6f);
                entity2.field_70172_ad = 0;
                entity2.func_70097_a(DamageSource.field_76371_c.func_76348_h().func_151518_m(), this.getDamage() * 0.3f);
                ExtraBotanyAPI.dealTrueDamage(entity2, entity2, this.getDamage() * 0.3f);
                entity2.func_70015_d(5);
            }
            this.func_70106_y();
        }
    }
    
    public List<EntityLivingBase> getEntitiesCollided() {
        final BlockPos source = this.func_180425_c();
        final float range = 0.75f;
        return this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    public List<EntityLivingBase> getEntitiesAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 13.0f;
        return this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    protected void func_70037_a(final NBTTagCompound cmp) {
        this.setStartPos(BlockPos.func_177969_a(cmp.func_74763_f("startpos")));
        this.setEndPos(BlockPos.func_177969_a(cmp.func_74763_f("endpos")));
        this.setDamage(cmp.func_74760_g("dmg"));
    }
    
    protected void func_70014_b(final NBTTagCompound cmp) {
        cmp.func_74772_a("startpos", this.getStartPos().func_177986_g());
        cmp.func_74772_a("endpos", this.getEndPos().func_177986_g());
        cmp.func_74776_a("dmg", this.getDamage());
    }
    
    public void setStartPos(final BlockPos pos) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSword.STARTPOS, (Object)pos);
    }
    
    public void setEndPos(final BlockPos pos) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSword.ENDPOS, (Object)pos);
    }
    
    public void setDamage(final float dmg) {
        this.field_70180_af.func_187227_b((DataParameter)EntityJudahSword.DAMAGE, (Object)dmg);
    }
    
    public BlockPos getStartPos() {
        return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSword.STARTPOS);
    }
    
    public BlockPos getEndPos() {
        return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSword.ENDPOS);
    }
    
    public float getDamage() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityJudahSword.DAMAGE);
    }
    
    static {
        DAMAGE = EntityDataManager.func_187226_a((Class)EntityJudahSword.class, DataSerializers.field_187193_c);
        STARTPOS = EntityDataManager.func_187226_a((Class)EntityJudahSword.class, DataSerializers.field_187200_j);
        ENDPOS = EntityDataManager.func_187226_a((Class)EntityJudahSword.class, DataSerializers.field_187200_j);
    }
}
