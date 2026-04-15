// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import net.minecraft.init.SoundEvents;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.api.itemconfig.IntegerConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.IItemConfigField;
import com.brandon3055.draconicevolution.api.itemconfig.ItemConfigFieldRegistry;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.itemconfig.IConfigurableItem;

public class VampiricShirt extends BasicBauble implements IConfigurableItem
{
    @Override
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BODY;
    }
    
    public ItemConfigFieldRegistry getFields(final ItemStack stack, final ItemConfigFieldRegistry registry) {
        registry.register(stack, (IItemConfigField)new IntegerConfigField("shirtEntropyActivate", 80, 10, 95, "config.field.shirtEntropyActivate.description", IItemConfigField.EnumControlType.SLIDER));
        registry.register(stack, (IItemConfigField)new IntegerConfigField("shirtSafetyCutoff", 10, 1, 100, "config.field.shirtSafetyCutoff.description", IItemConfigField.EnumControlType.PLUS2_MINUS2));
        return registry;
    }
    
    public int getProfileCount(final ItemStack stack) {
        return 1;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        final EntityPlayer player = (EntityPlayer)entity;
        final CustomArmorHandler.ArmorSummery summary = new CustomArmorHandler.ArmorSummery().getSummery(player);
        if (summary == null || summary.protectionPoints <= 0.0f || summary.entropy < ToolConfigHelper.getIntegerField("shirtEntropyActivate", stack) || player.func_110143_aJ() <= ToolConfigHelper.getIntegerField("shirtSafetyCutoff", stack) || player.field_70173_aa % 10 != 0) {
            return;
        }
        final float newEntropy = Math.max(summary.entropy - 1.0f, 0.0f);
        for (int i = 0; i < summary.allocation.length; ++i) {
            if (summary.allocation[i] != 0.0f) {
                final ItemStack armor = (ItemStack)summary.armorStacks.get(i);
                ItemNBTHelper.setFloat(armor, "ShieldEntropy", newEntropy);
            }
        }
        summary.saveStacks(player);
        if (!player.func_184812_l_()) {
            player.func_70606_j(player.func_110143_aJ() - 1.0f);
            player.func_184185_a(SoundEvents.field_187646_bt, 0.5f, 1.0f);
        }
    }
}
