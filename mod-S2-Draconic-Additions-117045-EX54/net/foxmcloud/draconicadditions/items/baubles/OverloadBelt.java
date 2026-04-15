// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.foxmcloud.draconicadditions.CommonMethods;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;

public class OverloadBelt extends BasicBauble
{
    final float damagePercent = 1.0f;
    
    @Override
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BELT;
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        ItemNBTHelper.setBoolean(stack, "Active", false);
        super.onUnequipped(stack, player);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("Active") && stack.func_77978_p().func_74767_n("Active");
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        if (stack.func_77978_p() != null) {
            if (stack.func_77978_p().func_74767_n("Active") && entity.field_70173_aa % 2 == 0) {
                final EntityPlayer player = (EntityPlayer)entity;
                final CustomArmorHandler.ArmorSummery summary = new CustomArmorHandler.ArmorSummery().getSummery(player);
                if (summary == null || summary.protectionPoints <= 1.0f) {
                    return;
                }
                final int pointsToSubtract = Math.max((int)Math.ceil(summary.protectionPoints * 0.01f), 2);
                final float totalAbsorbed = CommonMethods.subtractShielding(player, (float)pointsToSubtract);
                if (totalAbsorbed > 0.0f) {
                    final int strengthCalc = Math.round(totalAbsorbed) / 2;
                    if (strengthCalc > 0) {
                        player.func_184596_c(MobEffects.field_76420_g);
                        player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, 2, strengthCalc, true, false));
                    }
                    else {
                        player.func_184596_c(MobEffects.field_76420_g);
                    }
                    player.func_184185_a(SoundEvents.field_187542_ac, 0.9f, (float)Math.random() + 0.5f);
                }
                else {
                    ItemNBTHelper.setBoolean(stack, "Active", false);
                    player.func_184185_a(SoundEvents.field_187598_bd, 0.7f, 1.4f);
                }
            }
        }
        else {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74757_a("Active", false);
            stack.func_77982_d(nbt);
        }
    }
}
