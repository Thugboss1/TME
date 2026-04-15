// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.util.DamageSource;
import java.util.Iterator;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.world.EnumDifficulty;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import com.meteor.extrabotany.api.entity.IEntityWithShield;
import net.minecraft.entity.EntityLiving;

public class EntitySkullMinion extends EntityLiving implements IEntityWithShield
{
    private static final String TAG_TYPE = "type";
    private static final DataParameter<Integer> TYPE;
    private static final String TAG_SHIELD = "shield";
    private static final DataParameter<Integer> SHIELD;
    
    public EntitySkullMinion(final World worldIn) {
        super(worldIn);
        this.func_70105_a(1.0f, 1.0f);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 22.5f));
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMinion.SHIELD, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullMinion.TYPE, (Object)0);
    }
    
    public void func_70037_a(@Nonnull final NBTTagCompound var1) {
        this.setType(var1.func_74762_e("type"));
        this.setShield(var1.func_74762_e("shield"));
    }
    
    public void func_70014_b(@Nonnull final NBTTagCompound var1) {
        var1.func_74768_a("type", this.getType());
        var1.func_74768_a("shield", this.getShield());
    }
    
    public void func_70636_d() {
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        super.func_70636_d();
        if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL || this.getHostAround().isEmpty()) {
            this.func_70106_y();
        }
        if (this.field_70173_aa > 55 && this.field_70173_aa % 15 == 0) {
            this.spawnMissile();
        }
        if (this.field_70173_aa > 400 && this.field_70173_aa % 400 == 0 && ConfigHandler.GAIA_DISARM) {
            for (final EntityPlayer p : this.getPlayersAround()) {
                p.func_71040_bB(true);
            }
        }
        for (final EntityGaiaIII g : this.getHostAround()) {
            if (this.field_70173_aa % 160 == 0 && g.getRankIII()) {
                g.func_70691_i(1.0f);
            }
        }
    }
    
    public boolean func_70097_a(@Nonnull final DamageSource source, final float par2) {
        final float m = 0.35f;
        for (int i = 0; i < 15; ++i) {
            Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, 0.95f, 0.15f, 0.12f, 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
        }
        final int cap = 10;
        return super.func_70097_a(source, Math.min((float)cap, par2));
    }
    
    private List<EntityGaiaIII> getHostAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntityGaiaIII.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    private List<EntityPlayer> getPlayersAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 15.0f;
        return this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    private void spawnMissile() {
        final EntitySkullMissile missile = new EntitySkullMissile((EntityLivingBase)this);
        missile.func_70107_b(this.field_70165_t + (Math.random() - 0.05), this.field_70163_u + 1.8 + (Math.random() - 0.05), this.field_70161_v + (Math.random() - 0.05));
        missile.setDamage(4.0f);
        missile.setFire(true);
        this.func_184185_a(ModSounds.missile, 0.6f, 0.8f + (float)Math.random() * 0.2f);
        this.field_70170_p.func_72838_d((Entity)missile);
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.4);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(24.0);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
    }
    
    public int getType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMinion.TYPE);
    }
    
    public void setType(final int t) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMinion.TYPE, (Object)t);
    }
    
    public int getShield() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySkullMinion.SHIELD);
    }
    
    public void setShield(final int shield) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullMinion.SHIELD, (Object)shield);
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public boolean func_96092_aw() {
        return false;
    }
    
    static {
        TYPE = EntityDataManager.func_187226_a((Class)EntitySkullMinion.class, DataSerializers.field_187192_b);
        SHIELD = EntityDataManager.func_187226_a((Class)EntitySkullMinion.class, DataSerializers.field_187192_b);
    }
}
