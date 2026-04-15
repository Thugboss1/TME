// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityMagicLandmine extends Entity
{
    public EntityDoppleganger summoner;
    
    public EntityMagicLandmine(final World world) {
        super(world);
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public void func_70071_h_() {
        this.field_70159_w = 0.0;
        this.field_70181_x = 0.0;
        this.field_70179_y = 0.0;
        super.func_70071_h_();
        final float range = 2.5f;
        final float r = 0.2f;
        float g = 0.0f;
        final float b = 0.2f;
        for (int i = 0; i < 6; ++i) {
            Botania.proxy.wispFX(this.field_70165_t - range + Math.random() * range * 2.0, this.field_70163_u, this.field_70161_v - range + Math.random() * range * 2.0, r, g, b, 0.4f, -0.015f, 1.0f);
        }
        if (this.field_70173_aa >= 55) {
            this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, ModSounds.gaiaTrap, SoundCategory.NEUTRAL, 0.3f, 1.0f);
            final float m = 0.35f;
            g = 0.4f;
            for (int j = 0; j < 25; ++j) {
                Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u + 1.0, this.field_70161_v, r, g, b, 0.5f, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m, (float)(Math.random() - 0.5) * m);
            }
            if (!this.field_70170_p.field_72995_K) {
                final List<EntityPlayer> players = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(this.field_70165_t - range, this.field_70163_u - range, this.field_70161_v - range, this.field_70165_t + range, this.field_70163_u + range, this.field_70161_v + range));
                for (final EntityPlayer player : players) {
                    player.func_70097_a(DamageSource.func_76354_b((Entity)this, (Entity)this.summoner), 10.0f);
                    player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 25, 0));
                    final PotionEffect wither = new PotionEffect(MobEffects.field_82731_v, 120, 2);
                    wither.getCurativeItems().clear();
                    player.func_70690_d(wither);
                }
            }
            this.func_70106_y();
        }
    }
    
    protected void func_70088_a() {
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound var1) {
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound var1) {
    }
}
