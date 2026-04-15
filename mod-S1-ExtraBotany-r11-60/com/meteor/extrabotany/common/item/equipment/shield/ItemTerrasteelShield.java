// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.shield;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;

public class ItemTerrasteelShield extends ItemManasteelShield
{
    public ItemTerrasteelShield() {
        super(BotaniaAPI.terrasteelToolMaterial, "terrasteelshield");
    }
    
    @Override
    public void onAttackBlocked(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        if (source.func_76364_f() != null) {
            if (attacked instanceof EntityPlayer) {
                source.func_76364_f().func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacked), damage / 2.0f);
            }
            else {
                source.func_76364_f().func_70097_a(DamageSource.func_76358_a(attacked), damage / 2.0f);
            }
            source.func_76364_f().func_70015_d(5);
        }
        super.onAttackBlocked(stack, attacked, damage, source);
    }
    
    @Override
    public int getRepairSpeed() {
        return 20;
    }
    
    @Override
    public float getAttackerKnockbackMultiplier(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        return 1.0f;
    }
}
