// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.events;

import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraft.util.EnumHand;
import com.zeitheron.thaumicadditions.items.armor.ItemMithminiteDress;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import com.zeitheron.hammercore.utils.SoundUtil;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import com.zeitheron.thaumicadditions.utils.Foods;
import net.minecraft.entity.player.EntityPlayerMP;
import com.zeitheron.hammercore.event.FoodEatenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.common.lib.research.ResearchManager;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.HashMap;
import com.zeitheron.hammercore.annotations.MCFBus;

@MCFBus
public class LivingEventsTAR
{
    public static HashMap<Integer, Float> prevStep;
    
    @SubscribeEvent
    public void playerTick(final TickEvent.PlayerTickEvent e) {
        if (e.phase != TickEvent.Phase.END) {
            return;
        }
        final NBTTagCompound nbt = e.player.getEntityData();
        if (nbt.func_74767_n("TAR_Flight")) {
            e.player.field_71075_bZ.field_75101_c = true;
            nbt.func_74757_a("TAR_Flight", false);
        }
        else if (nbt.func_74764_b("TAR_Flight")) {
            if (!e.player.field_71075_bZ.field_75098_d) {
                e.player.field_71075_bZ.field_75101_c = false;
                e.player.field_71075_bZ.field_75100_b = false;
            }
            nbt.func_82580_o("TAR_Flight");
        }
        if (nbt.func_74762_e("TAR_LockFOV") > 0) {
            final int nl;
            nbt.func_74768_a("TAR_LockFOV", nl = nbt.func_74762_e("TAR_LockFOV") - 1);
            if (nl == 0) {
                nbt.func_82580_o("TAR_LockFOV");
            }
        }
        handleSpeedMods(e.player);
        final IPlayerKnowledge ipk = ThaumcraftCapabilities.getKnowledge(e.player);
        if (ipk.isResearchComplete("BASEELDRITCH") && !ipk.isResearchComplete("TAR_ELDRITCH")) {
            ResearchManager.completeResearch(e.player, "TAR_ELDRITCH", true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void foodEaten(final FoodEatenEvent e) {
        if (e.getEntityPlayer() instanceof EntityPlayerMP) {
            final EntityPlayerMP mp = (EntityPlayerMP)e.getEntityPlayer();
            final ItemStack item = e.getOriginStack();
            final AspectList al;
            if (!item.func_190926_b() && Foods.isFood(item.func_77973_b()) && (al = EdibleAspect.getSalt(item)).visSize() > 0) {
                EdibleAspect.execute((EntityLivingBase)mp, al);
            }
        }
    }
    
    @SubscribeEvent
    public void itemPickupEvent(final EntityItemPickupEvent ev) {
        final float fall = ev.getEntityPlayer().field_70143_R;
        if (ev.getEntityPlayer() instanceof EntityPlayerMP) {
            final EntityPlayerMP mp = (EntityPlayerMP)ev.getEntityPlayer();
            if (mp.func_174813_aQ() != null && fall >= 3.0f && ThaumcraftCapabilities.knowsResearch((EntityPlayer)mp, new String[] { "TAR_ESSENCE_SALT@2" })) {
                final EntityItem e = ev.getItem();
                final ItemStack stack = e.func_92059_d();
                if (!stack.func_190926_b() && stack.func_77973_b() == ItemsTC.crystalEssence) {
                    final NBTTagCompound nbt = e.getEntityData();
                    float crack = nbt.func_74760_g("CrystalCrack");
                    crack += fall - 1.0f;
                    int shrinks = 0;
                    while (crack > 4.0f && !stack.func_190926_b()) {
                        ++shrinks;
                        crack -= 4.0f;
                        stack.func_190918_g(1);
                        final ItemStack salt = new ItemStack((Item)ItemsTAR.SALT_ESSENCE);
                        salt.func_77982_d(stack.func_77978_p().func_74737_b());
                        final EntityItem ni = new EntityItem(e.field_70170_p, e.field_70165_t, e.field_70163_u, e.field_70161_v, salt);
                        ni.field_70159_w = e.field_70159_w;
                        ni.field_70181_x = e.field_70181_x;
                        ni.field_70179_y = e.field_70179_y;
                        if (stack.func_190926_b()) {
                            e.func_70106_y();
                            return;
                        }
                        e.field_70170_p.func_72838_d((Entity)ni);
                        SoundUtil.playSoundEffect(e.field_70170_p, SoundsTC.crystal.getRegistryName().toString(), e.func_180425_c(), 1.0f, 0.8f, SoundCategory.PLAYERS);
                    }
                    nbt.func_74776_a("CrystalCrack", crack);
                    if (shrinks == 0) {
                        SoundUtil.playSoundEffect(e.field_70170_p, SoundsTC.crystal.getRegistryName().toString(), e.func_180425_c(), 1.0f, 0.2f, SoundCategory.PLAYERS);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void livingDeath(final LivingDeathEvent lde) {
        final EntityLivingBase el = lde.getEntityLiving();
        if (el instanceof EntityPlayerMP) {
            final EntityPlayerMP mp = (EntityPlayerMP)el;
            if (mp.func_146103_bH().getName().equalsIgnoreCase("zeitheron")) {
                final int scales = 1 + mp.field_70170_p.field_73012_v.nextInt(6);
                final EntityItem func_146097_a;
                final EntityItem ei = func_146097_a = mp.func_146097_a(new ItemStack((Item)ItemsTAR.ZEITH_SCALES, scales), true, false);
                func_146097_a.field_70159_w *= 0.2;
                final EntityItem entityItem = ei;
                entityItem.field_70179_y *= 0.2;
            }
        }
    }
    
    @SubscribeEvent
    public void pickupXP(final PlayerPickupXpEvent e) {
        final EntityPlayerMP mp = (EntityPlayerMP)Cast.cast((Object)e.getEntityPlayer(), (Class)EntityPlayerMP.class);
        if (mp != null && !mp.field_70170_p.field_72995_K && e.getOrb() != null) {
            final int xp = e.getOrb().func_70526_d();
            final ItemStack stack = mp.func_184582_a(EntityEquipmentSlot.HEAD);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemMithminiteDress) {
                for (final EnumHand hand : EnumHand.values()) {
                    final ItemStack held = mp.func_184586_b(hand);
                    if (!held.func_190926_b() && held.func_77973_b().func_77645_m() && held.func_77973_b().isDamaged(held)) {
                        held.func_77964_b(Math.max(0, held.func_77952_i() - xp));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void fall(final LivingFallEvent e) {
        final ItemStack boots = e.getEntityLiving().func_184582_a(EntityEquipmentSlot.FEET);
        if (!boots.func_190926_b() && boots.func_77973_b() instanceof ItemMithminiteDress) {
            e.setDamageMultiplier(0.0f);
            e.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void hurt(final LivingHurtEvent e) {
        final DamageSource ds = e.getSource();
        if (ds != null && ds.func_76347_k()) {
            final ItemStack chest = e.getEntityLiving().func_184582_a(EntityEquipmentSlot.CHEST);
            if (!chest.func_190926_b() && chest.func_77973_b() instanceof ItemMithminiteDress) {
                e.setCanceled(true);
                e.getEntityLiving().func_70690_d(new PotionEffect(MobEffects.field_76426_n, 119, 0, true, false));
            }
        }
    }
    
    @SubscribeEvent
    public void playerJumps(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof EntityPlayer && ((EntityPlayer)event.getEntity()).func_184582_a(EntityEquipmentSlot.FEET).func_77973_b() instanceof ItemMithminiteDress) {
            final EntityLivingBase entityLiving = event.getEntityLiving();
            entityLiving.field_70181_x += 0.2750000059604645;
        }
    }
    
    private static void handleSpeedMods(final EntityPlayer player) {
        if (player.field_70170_p.field_72995_K && (player.func_70093_af() || !(player.func_184582_a(EntityEquipmentSlot.FEET).func_77973_b() instanceof ItemMithminiteDress)) && LivingEventsTAR.prevStep.containsKey(player.func_145782_y())) {
            player.field_70138_W = LivingEventsTAR.prevStep.get(player.func_145782_y());
            LivingEventsTAR.prevStep.remove(player.func_145782_y());
        }
    }
    
    static {
        LivingEventsTAR.prevStep = new HashMap<Integer, Float>();
    }
}
