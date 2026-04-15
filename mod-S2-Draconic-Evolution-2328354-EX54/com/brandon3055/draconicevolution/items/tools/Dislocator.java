// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.items.ItemBCore;

public class Dislocator extends ItemBCore
{
    public Dislocator() {
        this.func_77625_d(1);
        this.func_77656_e(19);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        if (this.getLocation(stack, player.field_70170_p) == null) {
            if (player.field_70170_p.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterUnSet.txt", new Object[0]));
            }
            return true;
        }
        if (entity instanceof EntityPlayer && !(this instanceof DislocatorAdvanced)) {
            if (player.field_70170_p.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterPlayerT1.txt", new Object[0]));
            }
            return true;
        }
        if (!entity.func_184222_aU() || !(entity instanceof EntityLiving)) {
            return true;
        }
        if (player.func_110143_aJ() > 2.0f || player.field_71075_bZ.field_75098_d) {
            if (!player.field_71075_bZ.field_75098_d) {
                player.func_70606_j(player.func_110143_aJ() - 2.0f);
            }
            if (!entity.field_70170_p.field_72995_K) {
                DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
            }
            this.getLocation(stack, player.field_70170_p).teleport(entity);
            stack.func_77972_a(1, (EntityLivingBase)player);
            if (stack.func_190916_E() <= 0) {
                player.field_71071_by.func_184437_d(stack);
            }
            if (!entity.field_70170_p.field_72995_K) {
                DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
            }
            if (player.field_70170_p.field_72995_K) {
                final Teleporter.TeleportLocation location = this.getLocation(stack, player.field_70170_p);
                player.func_145747_a((ITextComponent)new TextComponentString(new TextComponentTranslation("msg.teleporterSentMob.txt", new Object[0]).func_150254_d() + " x:" + (int)location.getXCoord() + " y:" + (int)location.getYCoord() + " z:" + (int)location.getZCoord() + " Dimension: " + location.getDimensionName()));
            }
        }
        else if (player.field_70170_p.field_72995_K) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterLowHealth.txt", new Object[0]));
        }
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (this.getLocation(stack, world) == null) {
                if (world.field_72995_K) {
                    player.func_145747_a((ITextComponent)new TextComponentString(new TextComponentTranslation("msg.teleporterBound.txt", new Object[0]).func_150254_d() + "{X:" + (int)player.field_70165_t + " Y:" + (int)player.field_70163_u + " Z:" + (int)player.field_70161_v + " Dim:" + player.field_70170_p.field_73011_w.func_186058_p().func_186065_b() + "}"));
                }
                else {
                    ItemNBTHelper.setDouble(stack, "X", player.field_70165_t);
                    ItemNBTHelper.setDouble(stack, "Y", player.field_70163_u);
                    ItemNBTHelper.setDouble(stack, "Z", player.field_70161_v);
                    ItemNBTHelper.setFloat(stack, "Yaw", player.field_70177_z);
                    ItemNBTHelper.setFloat(stack, "Pitch", player.field_70125_A);
                    ItemNBTHelper.setInteger(stack, "Dimension", player.field_71093_bK);
                    ItemNBTHelper.setBoolean(stack, "IsSet", true);
                    ItemNBTHelper.setString(stack, "DimentionName", BrandonsCore.proxy.getMCServer().func_71218_a(player.field_71093_bK).field_73011_w.func_186058_p().func_186065_b());
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
            if (world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterAlreadySet.txt", new Object[0]));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        else {
            if (this.getLocation(stack, world) == null) {
                if (world.field_72995_K) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterUnSet.txt", new Object[0]));
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
            if (player.func_110143_aJ() > 2.0f || player.field_71075_bZ.field_75098_d) {
                if (!world.field_72995_K) {
                    DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
                this.getLocation(stack, world).teleport((Entity)player);
                if (!world.field_72995_K) {
                    DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
                stack.func_77972_a(1, (EntityLivingBase)player);
                if (!player.field_71075_bZ.field_75098_d) {
                    player.func_70606_j(player.func_110143_aJ() - 2.0f);
                }
            }
            else if (world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterLowHealth.txt", new Object[0]));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        if (!ItemNBTHelper.getBoolean(stack, "IsSet", false)) {
            tooltip.add(TextFormatting.RED + I18n.func_135052_a("info.teleporterInfUnset1.txt", new Object[0]));
            tooltip.add(TextFormatting.WHITE + I18n.func_135052_a("info.teleporterInfUnset2.txt", new Object[0]));
            tooltip.add(TextFormatting.WHITE + I18n.func_135052_a("info.teleporterInfUnset3.txt", new Object[0]));
            tooltip.add(TextFormatting.WHITE + I18n.func_135052_a("info.teleporterInfUnset4.txt", new Object[0]));
            tooltip.add(TextFormatting.WHITE + I18n.func_135052_a("info.teleporterInfUnset5.txt", new Object[0]));
        }
        else {
            tooltip.add(TextFormatting.GREEN + I18n.func_135052_a("info.teleporterInfSet1.txt", new Object[0]));
            tooltip.add(TextFormatting.WHITE + "{x:" + (int)ItemNBTHelper.getDouble(stack, "X", 0.0) + " y:" + (int)ItemNBTHelper.getDouble(stack, "Y", 0.0) + " z:" + (int)ItemNBTHelper.getDouble(stack, "Z", 0.0) + " Dim:" + this.getLocation(stack, world).getDimensionName() + "}");
            tooltip.add(TextFormatting.BLUE + String.valueOf(stack.func_77958_k() - stack.func_77952_i() + 1) + " " + I18n.func_135052_a("info.teleporterInfSet2.txt", new Object[0]));
        }
    }
    
    public Teleporter.TeleportLocation getLocation(final ItemStack stack, final World world) {
        if (!ItemNBTHelper.getBoolean(stack, "IsSet", false)) {
            return null;
        }
        final Teleporter.TeleportLocation location = new Teleporter.TeleportLocation();
        location.readFromNBT(stack.func_77978_p());
        return location;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return repair != null && repair.func_77973_b() == DEFeatures.draconiumIngot;
    }
}
