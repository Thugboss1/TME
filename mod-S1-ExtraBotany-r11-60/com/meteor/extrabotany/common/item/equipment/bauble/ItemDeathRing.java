// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import java.util.Iterator;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemDeathRing extends ItemBauble
{
    private static final int RANGE = 6;
    
    public ItemDeathRing() {
        super("deathring");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!entity.field_70170_p.field_72995_K) {
            for (final EntityLivingBase living : entity.func_130014_f_().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(entity.func_180425_c().func_177982_a(-6, -6, -6), entity.func_180425_c().func_177982_a(7, 7, 7)))) {
                if (living.func_174827_a((EntityPlayerMP)entity) && living != entity && entity.func_130014_f_().func_72820_D() % 30L == 0L && ManaItemHandler.requestManaExact(stack, (EntityPlayer)entity, 50, true)) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 60, 1));
                    living.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 60, 1));
                    ExtraBotanyAPI.dealTrueDamage(entity, living, 0.5f);
                }
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
