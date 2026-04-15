// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.util.math.MathHelper;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import net.minecraft.entity.Entity;
import com.meteor.extrabotany.common.item.relic.ItemExcaliber;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;

public class EntitySubspace extends EntityThrowableCopy
{
    private static final String TAG_LIVE_TICKS = "liveTicks";
    private static final String TAG_DELAY = "delay";
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_INTERVAL = "interval";
    private static final String TAG_SIZE = "size";
    private static final String TAG_COUNT = "count";
    private static final String TAG_TYPE = "type";
    private static final String TAG_EVIL = "isevil";
    private static final DataParameter<Integer> LIVE_TICKS;
    private static final DataParameter<Integer> DELAY;
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Integer> INTERVAL;
    private static final DataParameter<Float> SIZE;
    private static final DataParameter<Integer> COUNT;
    private static final DataParameter<Integer> TYPE;
    private static final DataParameter<Boolean> EVIL;
    
    public EntitySubspace(final World world) {
        super(world);
    }
    
    public EntitySubspace(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    public void func_70071_h_() {
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        super.func_70071_h_();
        if (this.field_70173_aa < this.getDelay()) {
            return;
        }
        if (this.field_70173_aa > this.getLiveTicks() + this.getDelay()) {
            this.func_70106_y();
        }
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.getType() == 0) {
                if (this.field_70173_aa % this.getInterval() == 0 && this.getCount() < 5 && this.field_70173_aa > this.getDelay() + 5 && this.field_70173_aa < this.getLiveTicks() - this.getDelay() - 10) {
                    if (!(thrower instanceof EntityPlayer)) {
                        this.func_70106_y();
                    }
                    final EntityPlayer player = (EntityPlayer)this.getThrower();
                    if (ExtraBotanyAPI.cantAttack((EntityLivingBase)player, (EntityLivingBase)player)) {
                        this.func_70106_y();
                    }
                    final EntityManaBurst burst = ItemExcaliber.getBurst(player, new ItemStack(ModItems.excaliber));
                    burst.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                    burst.setColor(16756480);
                    player.field_70170_p.func_72838_d((Entity)burst);
                    this.setCount(this.getCount() + 1);
                }
            }
            else if (this.getType() == 1) {
                if (this.field_70173_aa > this.getDelay() + 8 && this.getCount() < 1) {
                    final EntitySubspaceSpear spear = new EntitySubspaceSpear(this.field_70170_p, thrower);
                    spear.setDamage(12.0f);
                    if (thrower instanceof EntityVoidHerrscher) {
                        spear.setDamage(14.0f);
                        spear.setLiveTicks(1);
                    }
                    spear.setLife(100);
                    spear.field_70177_z = thrower.field_70177_z;
                    spear.setPitch(-thrower.field_70125_A);
                    spear.setRotation(MathHelper.func_76142_g(-thrower.field_70177_z + 180.0f));
                    spear.shoot((Entity)thrower, thrower.field_70125_A, thrower.field_70177_z, 0.0f, 2.45f, 1.0f);
                    spear.func_70107_b(this.field_70165_t, this.field_70163_u - 0.75, this.field_70161_v);
                    thrower.field_70170_p.func_72838_d((Entity)spear);
                    this.setCount(this.getCount() + 1);
                }
            }
            else if (this.getType() == 2 && this.field_70173_aa % this.getInterval() == 0 && this.getCount() < 6 && this.field_70173_aa > this.getDelay() + 5 && this.field_70173_aa < this.getLiveTicks() - this.getDelay() - 10) {
                if (!(thrower instanceof EntityVoidHerrscher)) {
                    this.func_70106_y();
                }
                final EntityVoidHerrscher herr = (EntityVoidHerrscher)this.getThrower();
                if (herr.getPlayersAround().isEmpty()) {
                    this.func_70106_y();
                }
                if (ExtraBotanyAPI.cantAttack(thrower, (EntityLivingBase)herr.getPlayersAround().get(0))) {
                    this.func_70106_y();
                }
                final EntityManaBurst burst = ItemExcaliber.getBurst(herr.getPlayersAround().get(0), new ItemStack(ModItems.excaliber));
                burst.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
                burst.setColor(16766720);
                burst.func_184538_a((Entity)thrower, thrower.field_70125_A + 15.0f, thrower.field_70177_z, 0.0f, 1.0f, 0.0f);
                thrower.field_70170_p.func_72838_d((Entity)burst);
                this.setCount(this.getCount() + 1);
            }
        }
    }
    
    @Override
    protected void func_70088_a() {
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.LIVE_TICKS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.DELAY, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.SIZE, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.INTERVAL, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.COUNT, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspace.TYPE, (Object)0);
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound cmp) {
        this.setLiveTicks(cmp.func_74762_e("liveTicks"));
        this.setDelay(cmp.func_74762_e("delay"));
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setSize(cmp.func_74760_g("size"));
        this.setInterval(cmp.func_74762_e("interval"));
        this.setCount(cmp.func_74762_e("count"));
        this.setType(cmp.func_74762_e("type"));
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound cmp) {
        cmp.func_74768_a("liveTicks", this.getLiveTicks());
        cmp.func_74768_a("delay", this.getDelay());
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_74776_a("size", this.getSize());
        cmp.func_74768_a("interval", this.getInterval());
        cmp.func_74768_a("count", this.getCount());
        cmp.func_74768_a("type", this.getType());
    }
    
    public int getLiveTicks() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.LIVE_TICKS);
    }
    
    public void setLiveTicks(final int ticks) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.LIVE_TICKS, (Object)ticks);
    }
    
    public int getDelay() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.DELAY);
    }
    
    public void setDelay(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.DELAY, (Object)delay);
    }
    
    public int getCount() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.COUNT);
    }
    
    public void setCount(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.COUNT, (Object)delay);
    }
    
    public int getType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.TYPE);
    }
    
    public void setType(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.TYPE, (Object)delay);
    }
    
    public int getInterval() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.INTERVAL);
    }
    
    public void setInterval(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.INTERVAL, (Object)delay);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.ROTATION, (Object)rot);
    }
    
    public float getSize() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspace.SIZE);
    }
    
    public void setSize(final float size) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspace.SIZE, (Object)size);
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
    }
    
    static {
        LIVE_TICKS = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187192_b);
        DELAY = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187193_c);
        INTERVAL = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187192_b);
        SIZE = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187193_c);
        COUNT = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187192_b);
        TYPE = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187192_b);
        EVIL = EntityDataManager.func_187226_a((Class)EntitySubspace.class, DataSerializers.field_187198_h);
    }
}
