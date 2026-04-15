// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.common.core.handler.StatHandler;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.math.AxisAlignedBB;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.Entity;

public class EntitySkullLandmine extends Entity
{
    private static final String TAG_TYPE = "type";
    private static final DataParameter<Integer> TYPE;
    public EntityLiving summoner;
    
    public EntitySkullLandmine(final World world) {
        super(world);
        this.func_70105_a(0.5f, 0.5f);
    }
    
    public void func_70071_h_() {
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        super.func_70071_h_();
        final float range = 2.5f;
        float r = 0.2f;
        float g = 0.0f;
        float b = 0.2f;
        for (int i = 0; i < 5; ++i) {
            Botania.proxy.wispFX(this.field_70165_t - range + Math.random() * range * 2.0, this.field_70163_u, this.field_70161_v - range + Math.random() * range * 2.0, r, g, b, 0.4f, -0.015f, 1.0f);
        }
        if (this.field_70173_aa >= 55) {
            this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, ModSounds.gaiaTrap, SoundCategory.NEUTRAL, 0.3f, 1.0f);
            final float m = 0.35f;
            g = 0.4f;
            if (this.getType() == 0) {
                b = 1.0f;
            }
            if (this.getType() == 1) {
                r = 1.0f;
            }
            if (this.getType() == 2) {
                g = 1.0f;
            }
            for (int j = 0; j < 20.0 * ConfigHandler.PARTICLE; ++j) {
                Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, r, g, b, 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
            }
            if (!this.field_70170_p.field_72995_K) {
                final List<EntityPlayer> players = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_70165_t - range, this.field_70163_u - range * 20.0f, this.field_70161_v - range, this.field_70165_t + range, this.field_70163_u + range * 20.0f, this.field_70161_v + range));
                for (final EntityPlayer player : players) {
                    final float amplifier = StatHandler.hasStat(player, LibAdvancements.GAIA_DEFEAT_ID) ? 1.0f : 0.7f;
                    player.func_70097_a(DamageSource.func_76354_b((Entity)this, (Entity)this.summoner), 6.0f * amplifier);
                    if (this.getType() == 1) {
                        ExtraBotanyAPI.unlockAdvancement(player, LibAdvancements.LANDMINE_ACTIVE_ID);
                        if (!this.field_70170_p.field_72995_K) {
                            ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)this.summoner, (EntityLivingBase)player, (player.func_110138_aP() * 0.3f + 8.0f) * amplifier);
                        }
                    }
                    if (this.getType() == 2 && ConfigHandler.GAIA_DISARM) {
                        player.func_71040_bB(true);
                    }
                    player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 25, 0));
                    player.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 50, 3));
                    final PotionEffect wither = new PotionEffect(MobEffects.field_82731_v, 150, 1);
                    wither.getCurativeItems().clear();
                    player.func_70690_d(wither);
                }
            }
            this.func_70106_y();
        }
    }
    
    public int getType() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySkullLandmine.TYPE);
    }
    
    public void setType(final int t) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySkullLandmine.TYPE, (Object)t);
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntitySkullLandmine.TYPE, (Object)0);
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound var1) {
        this.setType(var1.func_74762_e("type"));
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound var1) {
        var1.func_74768_a("type", this.getType());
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
        TYPE = EntityDataManager.func_187226_a((Class)EntitySkullLandmine.class, DataSerializers.field_187192_b);
    }
}
