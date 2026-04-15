// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import com.zeitheron.thaumicadditions.init.KnowledgeTAR;
import java.util.HashMap;
import net.minecraft.util.DamageSource;
import com.zeitheron.thaumicadditions.init.PotionsTAR;
import thaumcraft.common.lib.potions.PotionWarpWard;
import net.minecraft.util.math.MathHelper;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.research.ResearchCategories;
import thaumcraft.api.research.ResearchCategory;
import thaumcraft.api.capabilities.IPlayerKnowledge;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.api.potions.PotionFluxTaint;
import thaumcraft.api.capabilities.IPlayerWarp;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.utils.Foods;
import net.minecraft.item.ItemStack;
import java.util.Objects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.Potion;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.BiFunction;
import thaumcraft.api.aspects.Aspect;
import java.util.Map;

public class EdibleAspect
{
    public static final int MAX_ESSENTIA = 32;
    public static final Map<Aspect, BiFunction<EntityLivingBase, Integer, Boolean>> EAT_FUNCTIONS;
    public static final Map<AspectList, BiFunction<EntityLivingBase, AspectList, Boolean>> COMPLEX_FUNCTIONS;
    
    public static boolean addPotionEffect(final EntityLivingBase elb, final Potion potion, final int timeInSec, final int amplifier) {
        final PotionEffect pe = elb.func_70660_b(potion);
        if (pe != null) {
            if (potion != MobEffects.field_76439_r || pe.func_76459_b() >= 300) {
                if (pe.func_76459_b() > 40) {
                    return false;
                }
            }
        }
        elb.func_70690_d(new PotionEffect(potion, timeInSec, amplifier, false, false));
        return true;
    }
    
    public static AspectList execute(final EntityLivingBase ent, AspectList al) {
        if (ent == null || al == null || al.visSize() == 0) {
            return new AspectList();
        }
        final AspectList alt;
        al = (alt = al.copy());
        final AspectList origin = al.copy();
        final AspectList used = new AspectList();
        Aspect a = null;
        EdibleAspect.COMPLEX_FUNCTIONS.keySet().stream().filter(a -> AspectUtil.containsAll(alt, a)).forEach(a -> {
            final BiFunction<EntityLivingBase, AspectList, Boolean> bi = EdibleAspect.COMPLEX_FUNCTIONS.get(alt);
            if (bi != null) {
                if (Objects.equals(bi.apply(ent, alt), Boolean.TRUE)) {
                    used.add(a);
                }
                alt.remove(a);
            }
            return;
        });
        final Aspect[] aspectsSortedByAmount = alt.getAspectsSortedByAmount();
        for (int length = aspectsSortedByAmount.length, i = 0; i < length; ++i) {
            a = aspectsSortedByAmount[i];
            final BiFunction<EntityLivingBase, Integer, Boolean> cons = EdibleAspect.EAT_FUNCTIONS.get(a);
            if (cons != null && Objects.equals(cons.apply(ent, alt.getAmount(a)), Boolean.TRUE)) {
                used.add(a, alt.getAmount(a));
            }
        }
        return used;
    }
    
    public static void addComplexCall(final AspectList list, final BiFunction<EntityLivingBase, AspectList, Boolean> c) {
        EdibleAspect.COMPLEX_FUNCTIONS.put(list, c);
    }
    
    public static void addEatCall(final Aspect asp, final BiFunction<EntityLivingBase, Integer, Boolean> c) {
        BiFunction<EntityLivingBase, Integer, Boolean> ef = EdibleAspect.EAT_FUNCTIONS.get(asp);
        if (ef != null) {
            ef = aor(c, ef);
        }
        EdibleAspect.EAT_FUNCTIONS.put(asp, c);
    }
    
    private static <A1, A2> BiFunction<A1, A2, Boolean> aor(final BiFunction<A1, A2, Boolean> a, final BiFunction<A1, A2, Boolean> b) {
        return (BiFunction<A1, A2, Boolean>)((k, u) -> a.apply(k, u) || b.apply(k, u));
    }
    
    public static ItemStack withoutSalt(ItemStack stack) {
        stack = stack.func_77946_l();
        if (stack.func_190926_b()) {
            return stack;
        }
        if (!Foods.isFood(stack.func_77973_b())) {
            return stack;
        }
        if (stack.func_77942_o()) {
            stack.func_77978_p().func_82580_o("TARSalt");
        }
        if (stack.func_77978_p().func_82582_d()) {
            stack.func_77982_d((NBTTagCompound)null);
        }
        return stack;
    }
    
    public static ItemStack applyToFoodStack(ItemStack stack, final AspectList aspects) {
        stack = stack.func_77946_l();
        if (stack.func_190926_b()) {
            return stack;
        }
        if (!Foods.isFood(stack.func_77973_b())) {
            return stack;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final AspectList fin = new AspectList();
        fin.add(aspects);
        fin.add(getSalt(stack));
        final NBTTagCompound anbt = new NBTTagCompound();
        fin.writeToNBT(anbt);
        stack.func_77978_p().func_74782_a("TARSalt", (NBTBase)anbt);
        return stack;
    }
    
    public static AspectList getSalt(final ItemStack stack) {
        NBTTagCompound anbt = stack.func_77978_p();
        if (anbt == null) {
            return new AspectList();
        }
        if (!anbt.func_150297_b("TARSalt", 10)) {
            return new AspectList();
        }
        anbt = anbt.func_74775_l("TARSalt");
        final AspectList nal = new AspectList();
        nal.readFromNBT(anbt);
        return nal;
    }
    
    static {
        EAT_FUNCTIONS = new HashMap<Aspect, BiFunction<EntityLivingBase, Integer, Boolean>>();
        COMPLEX_FUNCTIONS = new HashMap<AspectList, BiFunction<EntityLivingBase, AspectList, Boolean>>();
        addEatCall(Aspect.FIRE, (player, count) -> addPotionEffect(player, MobEffects.field_76426_n, 10 + count * count, 0));
        addEatCall(Aspect.WATER, (player, count) -> addPotionEffect(player, MobEffects.field_76427_o, 10 + count * count, 0));
        addEatCall(Aspect.TRAP, (player, count) -> addPotionEffect(player, MobEffects.field_76421_d, 20 + count * count * 20, 1));
        addEatCall(Aspect.SENSES, (player, count) -> addPotionEffect(player, MobEffects.field_76439_r, 400 + count * count, 0));
        addEatCall(Aspect.DARKNESS, (player, count) -> addPotionEffect(player, MobEffects.field_76440_q, 10 + count * count, 0));
        addEatCall(Aspect.ALCHEMY, (player, count) -> addPotionEffect(player, MobEffects.field_76431_k, 10 + count * count, 0));
        addEatCall(Aspect.ENERGY, (player, count) -> addPotionEffect(player, MobEffects.field_76420_g, 20 + count * count, (int)Math.sqrt(count)));
        addEatCall(Aspect.TOOL, (player, count) -> addPotionEffect(player, MobEffects.field_76422_e, 20 + count * count, (int)Math.sqrt(count)));
        addEatCall(Aspect.DEATH, (player, count) -> player.func_70097_a(DamageSource.field_76376_m, 1.0f + (float)Math.sqrt(count)));
        addEatCall(Aspect.MOTION, (player, count) -> addPotionEffect(player, MobEffects.field_76424_c, 10 + count * count, count * 3 / 32));
        addEatCall(KnowledgeTAR.SONUS, (player, count) -> addPotionEffect(player, PotionsTAR.SOUND_SENSIVITY, 120 + count * count, count * 21 / 32));
        addEatCall(Aspect.DESIRE, (player, count) -> addPotionEffect(player, MobEffects.field_76438_s, 100 + count * count, count * 5 / 32));
        addEatCall(Aspect.PROTECT, (player, count) -> addPotionEffect(player, MobEffects.field_76429_m, 200 + count * count * 2, count * 10 / 32));
        addEatCall(Aspect.AURA, (player, count) -> addPotionEffect(player, PotionWarpWard.instance, 1200 + count * 200, 0));
        addEatCall(Aspect.MIND, (player, count) -> {
            if (player instanceof EntityPlayer) {
                player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundsTC.learn, SoundCategory.NEUTRAL, 0.5f, 0.4f / (player.func_70681_au().nextFloat() * 0.4f + 0.8f));
                if (player instanceof EntityPlayerMP && !player.field_70170_p.field_72995_K) {
                    final EntityPlayerMP mp = (EntityPlayerMP)player;
                    count = (int)(Math.sqrt(count) * 2.0);
                    final int oProg = IPlayerKnowledge.EnumKnowledgeType.OBSERVATION.getProgression() * count;
                    final int tProg = IPlayerKnowledge.EnumKnowledgeType.THEORY.getProgression() * count;
                    final ResearchCategory[] rc = (ResearchCategory[])ResearchCategories.researchCategories.values().toArray(new ResearchCategory[0]);
                    ThaumcraftApi.internalMethods.addKnowledge((EntityPlayer)mp, IPlayerKnowledge.EnumKnowledgeType.OBSERVATION, rc[player.func_70681_au().nextInt(rc.length)], MathHelper.func_76136_a(player.func_70681_au(), oProg / 10, oProg / 8));
                    ThaumcraftApi.internalMethods.addKnowledge((EntityPlayer)mp, IPlayerKnowledge.EnumKnowledgeType.THEORY, rc[player.func_70681_au().nextInt(rc.length)], MathHelper.func_76136_a(player.func_70681_au(), tProg / 20, tProg / 16));
                }
                return Boolean.valueOf(true);
            }
            else {
                return Boolean.valueOf(false);
            }
        });
        addEatCall(Aspect.FLUX, (player, count) -> {
            if (player instanceof EntityPlayerMP && !player.field_70170_p.field_72995_K) {
                final EntityPlayerMP mp2 = (EntityPlayerMP)player;
                final IPlayerWarp warp = ThaumcraftCapabilities.getWarp((EntityPlayer)mp2);
                warp.add(IPlayerWarp.EnumWarpType.TEMPORARY, (int)Math.ceil(Math.sqrt(count)));
                warp.sync(mp2);
            }
            return Boolean.valueOf(addPotionEffect(player, PotionFluxTaint.instance, 10 + count * count, 0));
        });
        addEatCall(Aspect.LIFE, (player, count) -> {
            final boolean healthy = player.func_110138_aP() - player.func_110143_aJ() < 0.5f;
            if (!healthy) {
                player.func_70691_i(1.0f + (float)Math.sqrt(count));
            }
            return Boolean.valueOf(!healthy);
        });
    }
}
