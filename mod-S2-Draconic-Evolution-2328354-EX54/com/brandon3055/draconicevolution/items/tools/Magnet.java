// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items.tools;

import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Optional;
import baubles.api.IBauble;
import com.brandon3055.brandonscore.items.ItemBCore;

@Optional.Interface(iface = "baubles.api.IBauble", modid = "baubles")
public class Magnet extends ItemBCore implements IBauble
{
    public Magnet() {
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this, 1, 0));
            list.add((Object)new ItemStack((Item)this, 1, 1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return isEnabled(stack);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + ((stack.func_77952_i() == 0) ? ".basic" : ".advanced");
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean hotbar) {
        this.updateMagnet(stack, entity);
    }
    
    private void updateMagnet(final ItemStack stack, final Entity entity) {
        if (!entity.func_70093_af() && entity.field_70173_aa % 10 == 0 && isEnabled(stack) && entity instanceof EntityPlayer) {
            final World world = entity.func_130014_f_();
            final int range = (stack.func_77952_i() == 0) ? 8 : 32;
            final List<EntityItem> items = world.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_72314_b((double)range, (double)range, (double)range));
            boolean flag = false;
            for (final EntityItem itemEntity : items) {
                final ItemStack item = itemEntity.func_92059_d();
                final String name = item.func_77973_b().getRegistryName().toString();
                if (!itemEntity.field_70128_L) {
                    if (DEConfig.itemDislocatorBlacklistMap.containsKey(name)) {
                        if (DEConfig.itemDislocatorBlacklistMap.get(name) == -1) {
                            continue;
                        }
                        if (DEConfig.itemDislocatorBlacklistMap.get(name) == item.func_77952_i()) {
                            continue;
                        }
                    }
                    final NBTTagCompound itemTag = itemEntity.getEntityData();
                    if (itemTag != null && itemTag.func_74764_b("PreventRemoteMovement")) {
                        continue;
                    }
                    if (itemEntity.func_145800_j() != null && itemEntity.func_145800_j().equals(entity.func_70005_c_()) && itemEntity.field_145804_b > 0) {
                        continue;
                    }
                    final EntityPlayer closest = world.func_72890_a((Entity)itemEntity, 4.0);
                    if (closest != null && closest != entity) {
                        continue;
                    }
                    final BlockPos pos = new BlockPos((Entity)itemEntity);
                    boolean blocked = false;
                    for (final BlockPos checkPos : BlockPos.func_177980_a(pos.func_177982_a(-5, -5, -5), pos.func_177982_a(5, 5, 5))) {
                        if (world.func_180495_p(checkPos).func_177230_c() == DEFeatures.itemDislocationInhibitor) {
                            blocked = true;
                            break;
                        }
                    }
                    if (blocked) {
                        continue;
                    }
                    flag = true;
                    if (world.field_72995_K) {
                        continue;
                    }
                    if (itemEntity.field_145804_b > 0) {
                        itemEntity.field_145804_b = 0;
                    }
                    final EntityItem entityItem = itemEntity;
                    final EntityItem entityItem2 = itemEntity;
                    final EntityItem entityItem3 = itemEntity;
                    final double field_70159_w = 0.0;
                    entityItem3.field_70179_y = field_70159_w;
                    entityItem2.field_70181_x = field_70159_w;
                    entityItem.field_70159_w = field_70159_w;
                    itemEntity.func_70107_b(entity.field_70165_t - 0.2 + world.field_73012_v.nextDouble() * 0.4, entity.field_70163_u - 0.6, entity.field_70161_v - 0.2 + world.field_73012_v.nextDouble() * 0.4);
                }
            }
            final List<EntityLootCore> cores = world.func_72872_a((Class)EntityLootCore.class, new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_72314_b((double)range, (double)range, (double)range));
            for (final EntityLootCore core : cores) {
                final EntityPlayer closest2 = world.func_72890_a((Entity)core, 4.0);
                if (closest2 != null && closest2 != entity) {
                    continue;
                }
                flag = true;
                if (world.field_72995_K) {
                    continue;
                }
                core.func_70107_b(entity.field_70165_t - 0.2 + world.field_73012_v.nextDouble() * 0.4, entity.field_70163_u - 0.6, entity.field_70161_v - 0.2 + world.field_73012_v.nextDouble() * 0.4);
            }
            if (flag && !DEConfig.disableDislocatorSound) {
                world.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.1f, 0.5f * ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.7f + 2.0f));
            }
            final List<EntityXPOrb> xp = world.func_72872_a((Class)EntityXPOrb.class, new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_72314_b(4.0, 4.0, 4.0));
            final EntityPlayer player = (EntityPlayer)entity;
            for (final EntityXPOrb orb : xp) {
                if (!world.field_72995_K && !orb.field_70128_L && orb.field_70532_c == 0) {
                    if (MinecraftForge.EVENT_BUS.post((Event)new PlayerPickupXpEvent(player, orb))) {
                        continue;
                    }
                    if (!DEConfig.disableDislocatorSound) {
                        world.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, SoundEvents.field_187604_bf, SoundCategory.PLAYERS, 0.1f, 0.5f * ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.7f + 1.8f));
                    }
                    player.func_71001_a((Entity)orb, 1);
                    player.func_71023_q(orb.field_70530_e);
                    orb.func_70106_y();
                }
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            toggleEnabled(stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World p_77624_2_, final List list, final ITooltipFlag p_77624_4_) {
    }
    
    public static boolean isEnabled(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "IsActive", false);
    }
    
    public static void toggleEnabled(final ItemStack stack) {
        ItemNBTHelper.setBoolean(stack, "IsActive", !isEnabled(stack));
    }
    
    @Optional.Method(modid = "baubles")
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.TRINKET;
    }
    
    @Optional.Method(modid = "baubles")
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (!(player instanceof EntityPlayer)) {
            return;
        }
        this.updateMagnet(itemstack, (Entity)player);
    }
}
