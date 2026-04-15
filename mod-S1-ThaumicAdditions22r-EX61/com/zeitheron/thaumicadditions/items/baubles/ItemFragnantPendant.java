// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.baubles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import baubles.api.BaubleType;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.utils.ThaumicHelper;
import net.minecraft.inventory.IInventory;
import thaumcraft.common.lib.potions.PotionWarpWard;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.item.crafting.Ingredient;
import com.zeitheron.hammercore.utils.ConsumableItem;
import com.zeitheron.hammercore.utils.IRegisterListener;
import baubles.api.render.IRenderBauble;
import baubles.api.IBauble;
import net.minecraft.item.Item;

public class ItemFragnantPendant extends Item implements IBauble, IRenderBauble, IRegisterListener
{
    public static ConsumableItem ODOUR_POWDER;
    
    public ItemFragnantPendant() {
        this.func_77655_b("fragnant_pendant");
        this.func_77625_d(1);
    }
    
    public void onRegistered() {
        ItemFragnantPendant.ODOUR_POWDER = new ConsumableItem(1, new Ingredient[] { Ingredient.func_193367_a((Item)ItemsTAR.ODOUR_POWDER) });
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        final EntityPlayerMP mp = (EntityPlayerMP)Cast.cast((Object)player, (Class)EntityPlayerMP.class);
        if (mp != null && !mp.field_70170_p.field_72995_K && !mp.func_70644_a(PotionWarpWard.instance) && mp.field_70173_aa % 40 == 0 && ItemFragnantPendant.ODOUR_POWDER.canConsume((IInventory)mp.field_71071_by)) {
            ItemFragnantPendant.ODOUR_POWDER.consume((IInventory)mp.field_71071_by);
            ThaumicHelper.applyWarpWard((EntityPlayer)mp);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.AMULET;
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
    }
}
