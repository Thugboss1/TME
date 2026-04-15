// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.common.network.internal.FMLNetworkHandler;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.entity.EntityLiving;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.IHudDisplay;

public class DislocatorAdvanced extends Dislocator implements IHudDisplay
{
    public DislocatorAdvanced() {
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    @Override
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        final Teleporter.TeleportLocation location = this.getLocation(stack, player.field_70170_p);
        if (location == null) {
            if (player.field_70170_p.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterUnSet.txt", new Object[0]));
            }
            return true;
        }
        final int fuel = ItemNBTHelper.getInteger(stack, "Fuel", 0);
        final World world = player.field_70170_p;
        if (!player.field_71075_bZ.field_75098_d && fuel <= 0) {
            if (world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterOutOfFuel.txt", new Object[0]));
            }
            return true;
        }
        if (entity instanceof EntityPlayer) {
            if (entity.func_70093_af()) {
                location.teleport(entity);
                if (!player.field_71075_bZ.field_75098_d && fuel > 0) {
                    ItemNBTHelper.setInteger(stack, "Fuel", fuel - 1);
                }
            }
            else if (world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterPlayerConsent.txt", new Object[0]));
            }
            return true;
        }
        if (!entity.func_184222_aU() || !(entity instanceof EntityLiving)) {
            return true;
        }
        if (!entity.field_70170_p.field_72995_K) {
            DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
        }
        location.teleport(entity);
        if (!entity.field_70170_p.field_72995_K) {
            DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
        }
        if (player.field_70170_p.field_72995_K) {
            player.func_145747_a((ITextComponent)new TextComponentString(new TextComponentTranslation("msg.teleporterSentMob.txt", new Object[0]).func_150254_d() + " x:" + (int)location.getXCoord() + " y:" + (int)location.getYCoord() + " z:" + (int)location.getZCoord() + " Dimension: " + location.getDimensionName()));
        }
        if (!player.field_71075_bZ.field_75098_d && fuel > 0) {
            ItemNBTHelper.setInteger(stack, "Fuel", fuel - 1);
        }
        return true;
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int fuel = ItemNBTHelper.getInteger(stack, "Fuel", 0);
        if (player.func_70093_af()) {
            if (world.field_72995_K) {
                FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 3, world, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
            }
        }
        else {
            if (this.getLocation(stack, world) == null) {
                if (world.field_72995_K) {
                    FMLNetworkHandler.openGui(player, (Object)DraconicEvolution.instance, 3, world, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
            if (!player.field_71075_bZ.field_75098_d && fuel <= 0) {
                if (world.field_72995_K) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterOutOfFuel.txt", new Object[0]));
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
            }
            if (!player.field_71075_bZ.field_75098_d && fuel > 0) {
                ItemNBTHelper.setInteger(stack, "Fuel", fuel - 1);
            }
            if (!world.field_72995_K) {
                DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
            }
            this.getLocation(stack, world).teleport((Entity)player);
            if (!world.field_72995_K) {
                DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @Override
    public Teleporter.TeleportLocation getLocation(final ItemStack stack, final World world) {
        final short selected = ItemNBTHelper.getShort(stack, "Selection", (short)0);
        final int selrctionOffset = ItemNBTHelper.getInteger(stack, "SelectionOffset", 0);
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound == null) {
            return null;
        }
        final NBTTagList list = compound.func_150295_c("Locations", 10);
        final Teleporter.TeleportLocation destination = new Teleporter.TeleportLocation();
        destination.readFromNBT(list.func_150305_b(selected + selrctionOffset));
        if (destination.getName().isEmpty()) {
            return null;
        }
        return destination;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        final short selected = ItemNBTHelper.getShort(stack, "Selection", (short)0);
        final int selrctionOffset = ItemNBTHelper.getInteger(stack, "SelectionOffset", 0);
        final NBTTagCompound compound = ItemNBTHelper.getCompound(stack);
        final NBTTagList list = compound.func_150295_c("Locations", 10);
        final String selectedDest = list.func_150305_b(selected + selrctionOffset).func_74779_i("Name");
        tooltip.add(TextFormatting.GOLD + "" + selectedDest);
        if (InfoHelper.holdShiftForDetails((List)tooltip)) {
            tooltip.add(TextFormatting.WHITE + I18n.func_135052_a("info.teleporterInfFuel.txt", new Object[0]) + " " + ItemNBTHelper.getInteger(stack, "Fuel", 0));
            tooltip.add(TextFormatting.DARK_PURPLE + "" + TextFormatting.ITALIC + I18n.func_135052_a("info.teleporterInfGUI.txt", new Object[0]));
            tooltip.add(TextFormatting.DARK_PURPLE + "" + TextFormatting.ITALIC + I18n.func_135052_a("info.teleporterInfScroll.txt", new Object[0]));
        }
    }
    
    @Override
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    @Override
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    @Override
    public void addDisplayData(@Nullable final ItemStack stack, final World world, @Nullable final BlockPos pos, final List<String> displayData) {
        final Teleporter.TeleportLocation location = this.getLocation(stack, world);
        if (location != null) {
            displayData.add(location.getName());
        }
        displayData.add(I18n.func_135052_a("info.teleporterInfFuel.txt", new Object[0]) + " " + ItemNBTHelper.getInteger(stack, "Fuel", 0));
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return false;
    }
}
