// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.shield;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.item.IPixieSpawner;

public class ItemElementiumShield extends ItemManasteelShield implements IPixieSpawner
{
    public ItemElementiumShield() {
        super(BotaniaAPI.elementiumToolMaterial, "elementiumshield");
    }
    
    public void onAttackBlocked(final ItemStack stack, final EntityLivingBase attacked, final float damage, final DamageSource source) {
        if (source.func_76364_f() != null) {
            source.func_76364_f().func_70015_d(5);
        }
        super.onAttackBlocked(stack, attacked, damage, source);
    }
    
    public float getPixieChance(final ItemStack arg0) {
        return 0.2f;
    }
}
