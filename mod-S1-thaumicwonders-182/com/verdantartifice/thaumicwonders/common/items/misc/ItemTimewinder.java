// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.misc;

import net.minecraft.item.EnumRarity;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.api.items.IRechargable;
import net.minecraft.item.ItemClock;

public class ItemTimewinder extends ItemClock implements IRechargable
{
    public static final int COST = 25;
    public static final int CAPACITY = 100;
    
    public ItemTimewinder() {
        this.setRegistryName("thaumicwonders", "timewinder");
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        if (!worldIn.field_73011_w.func_76569_d()) {
            if (worldIn.field_72995_K) {
                playerIn.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_135052_a("event.timewinder.offworld", new Object[0])), true);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)playerIn.func_184586_b(handIn));
        }
        if (RechargeHelper.getCharge(playerIn.func_184586_b(handIn)) >= 25) {
            playerIn.openGui((Object)ThaumicWonders.INSTANCE, 1, worldIn, 0, 0, 0);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)playerIn.func_184586_b(handIn));
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase player) {
        return 100;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase player) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
}
