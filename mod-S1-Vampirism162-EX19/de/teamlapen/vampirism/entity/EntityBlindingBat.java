// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntityBat;

public class EntityBlindingBat extends EntityBat
{
    private boolean restrictLiveSpan;
    
    public EntityBlindingBat(final World worldIn) {
        super(worldIn);
    }
    
    public boolean func_70601_bi() {
        return this.field_70170_p.func_72855_b(this.func_174813_aQ()) && this.field_70170_p.func_184143_b(this.func_174813_aQ()) && !this.field_70170_p.func_72953_d(this.func_174813_aQ());
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.restrictLiveSpan && this.field_70173_aa > Balance.mobProps.BLINDING_BAT_LIVE_SPAWN) {
            this.func_70097_a(DamageSource.field_76376_m, 10.0f);
        }
        if (!this.field_70170_p.field_72995_K) {
            final List l = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.func_174813_aQ());
            for (final Object e : l) {
                if (VampirePlayer.get((EntityPlayer)e).getLevel() == 0) {
                    ((EntityPlayer)e).func_70690_d(new PotionEffect(MobEffects.field_76440_q, Balance.mobProps.BLINDING_BAT_EFFECT_DURATION));
                }
            }
        }
    }
    
    public void restrictLiveSpan() {
        this.restrictLiveSpan = true;
    }
}
