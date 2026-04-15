// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.init;

import java.util.List;
import net.minecraftforge.items.IItemHandler;
import thecodex6824.thaumicaugmentation.common.entity.EntityPrimalWisp;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thaumcraft.api.capabilities.IPlayerWarp;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.MobEffects;
import thecodex6824.thaumicaugmentation.api.entity.PrimalWispAttackRegistry;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.SharedMonsterAttributes;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.fml.common.registry.GameRegistry;
import thaumcraft.api.blocks.BlocksTC;
import thecodex6824.thaumicaugmentation.api.entity.AutocasterFocusRegistry;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.api.augment.AugmentAPI;
import java.util.Collections;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectWater;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectVoidShield;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectWard;
import thaumcraft.api.casters.FocusEngine;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.item.foci.FocusEffectLight;

public final class MiscHandler
{
    private MiscHandler() {
    }
    
    public static void preInit() {
    }
    
    public static void init() {
        FocusEngine.registerElement((Class)FocusEffectLight.class, new ResourceLocation("thaumicaugmentation", "textures/foci/light.png"), Aspect.LIGHT.getColor());
        FocusEngine.registerElement((Class)FocusEffectWard.class, new ResourceLocation("thaumicaugmentation", "textures/foci/ward.png"), Aspect.PROTECT.getColor());
        FocusEngine.registerElement((Class)FocusEffectVoidShield.class, new ResourceLocation("thaumicaugmentation", "textures/foci/shield.png"), 5243080);
        FocusEngine.registerElement((Class)FocusEffectWater.class, new ResourceLocation("thaumicaugmentation", "textures/foci/water.png"), Aspect.WATER.getColor());
        AugmentAPI.addAugmentableItemSource(new ResourceLocation("thaumicaugmentation", "default"), entity -> {
            if (entity instanceof EntityLivingBase) {
                return ((EntityLivingBase)entity).func_184209_aF();
            }
            else {
                return (Iterable<ItemStack>)Collections.emptyList();
            }
        });
        AugmentAPI.addAugmentableItemSource(new ResourceLocation("thaumicaugmentation", "baubles"), entity -> {
            if (entity instanceof EntityPlayer) {
                final IBaublesItemHandler handler = BaublesApi.getBaublesHandler((EntityPlayer)entity);
                final ArrayList stacks = new ArrayList<ItemStack>(Collections.nCopies(((IItemHandler)handler).getSlots(), ItemStack.field_190927_a));
                for (int i = 0; i < stacks.size(); ++i) {
                    stacks.set(i, (Object)((IItemHandler)handler).getStackInSlot(i));
                }
                return (List<ItemStack>)stacks;
            }
            else {
                return Collections.emptyList();
            }
        });
        AutocasterFocusRegistry.registerMaxDistance("thaumcraft.BOLT", 16.0);
        AutocasterFocusRegistry.registerMaxDistance("thaumcraft.TOUCH", 4.0);
        registerWispAttacks();
        BlocksTC.stairsAncient.func_149663_c("thaumcraft.stairs_ancient_tile");
        GameRegistry.addShapedRecipe(new ResourceLocation("thaumcraft", "StairsAncient"), new ResourceLocation(""), new ItemStack(BlocksTC.stairsAncient, 4, 0), new Object[] { "S  ", "SS ", "SSS", 'S', BlocksTC.stoneAncientTile });
    }
    
    protected static void registerWispAttacks() {
        PrimalWispAttackRegistry.registerAttack(Aspect.AIR, (wisp, target, aspect, total) -> {
            final float damage = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage);
            target.func_70653_a((Entity)wisp, damage * 0.15f, Math.sin(wisp.field_70177_z * 0.015f), -Math.cos(wisp.field_70177_z * 0.015f));
            wisp.func_184185_a(SoundEvents.field_187524_aN, 0.5f, 0.66f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), false);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.AVERSION, (wisp, target, aspect, total) -> {
            final float damage2 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage2 * 1.5f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.COLD, (wisp, target, aspect, total) -> {
            final float damage3 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage3);
            final PotionEffect slow = new PotionEffect(MobEffects.field_76421_d, MathHelper.func_76125_a(total / 10, 1, 20));
            if (target.func_70687_e(slow)) {
                target.func_70690_d(slow);
            }
            wisp.func_184185_a(SoundEvents.field_187942_hp, 0.2f, 1.0f + (float)wisp.func_70681_au().nextGaussian() * 0.05f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), false);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.DARKNESS, (wisp, target, aspect, total) -> {
            final float damage4 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage4);
            final PotionEffect blind = new PotionEffect(MobEffects.field_76440_q, MathHelper.func_76125_a(total / 10, 1, 20));
            if (target.func_70687_e(blind)) {
                target.func_70690_d(blind);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.DEATH, (wisp, target, aspect, total) -> {
            final float damage5 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage5);
            final PotionEffect wither = new PotionEffect(MobEffects.field_82731_v, MathHelper.func_76125_a(total / 10, 1, 20));
            if (target.func_70687_e(wither)) {
                target.func_70690_d(wither);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.DESIRE, (wisp, target, aspect, total) -> {
            final float damage6 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage6);
            final PotionEffect haste = new PotionEffect(MobEffects.field_76422_e, MathHelper.func_76125_a(total / 10, 1, 20));
            if (target.func_70687_e(haste)) {
                target.func_70690_d(haste);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.EARTH, (wisp, target, aspect, total) -> {
            final float damage7 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage7 * 1.2f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.FIRE, (wisp, target, aspect, total) -> {
            final float damage8 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage8);
            if (!target.func_70045_F()) {
                target.func_70015_d(MathHelper.func_76125_a(total / 10, 1, 20));
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.FLIGHT, (wisp, target, aspect, total) -> {
            final float damage9 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage9);
            final PotionEffect levitate = new PotionEffect(MobEffects.field_82731_v, MathHelper.func_76125_a(total / 20, 1, 10));
            if (target.func_70687_e(levitate)) {
                target.func_70690_d(levitate);
            }
            wisp.func_184185_a(SoundEvents.field_187524_aN, 0.5f, 0.66f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), false);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.FLUX, (wisp, target, aspect, total) -> {
            final float damage10 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p().func_76348_h(), damage10);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.LIFE, (wisp, target, aspect, total) -> {
            final float damage11 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage11 * 0.8f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.MOTION, (wisp, target, aspect, total) -> {
            final float damage12 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage12);
            final PotionEffect effect = new PotionEffect(MobEffects.field_188423_x, MathHelper.func_76125_a(total / 20, 1, 10));
            if (target.func_70687_e(effect)) {
                target.func_70690_d(effect);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.MIND, (wisp, target, aspect, total) -> {
            final float damage13 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage13);
            if (target instanceof EntityPlayer && wisp.func_70681_au().nextBoolean()) {
                final IPlayerWarp warp = (IPlayerWarp)target.getCapability(ThaumcraftCapabilities.WARP, (EnumFacing)null);
                if (warp != null && warp.get(IPlayerWarp.EnumWarpType.TEMPORARY) > 0) {
                    ThaumcraftApi.internalMethods.addWarpToPlayer((EntityPlayer)target, -warp.get(IPlayerWarp.EnumWarpType.TEMPORARY), IPlayerWarp.EnumWarpType.TEMPORARY);
                }
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.MOTION, (wisp, target, aspect, total) -> {
            final float damage14 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage14);
            new PotionEffect(wisp.func_70681_au().nextBoolean() ? MobEffects.field_76424_c : MobEffects.field_76430_j, MathHelper.func_76125_a(total / 20, 1, 10));
            final PotionEffect potionEffect;
            final PotionEffect effect2 = potionEffect;
            if (target.func_70687_e(effect2)) {
                target.func_70690_d(effect2);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.SENSES, (wisp, target, aspect, total) -> {
            final float damage15 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage15);
            new PotionEffect(wisp.func_70681_au().nextBoolean() ? MobEffects.field_76439_r : MobEffects.field_76431_k, MathHelper.func_76125_a(total / 20, 1, 10));
            final PotionEffect potionEffect2;
            final PotionEffect effect3 = potionEffect2;
            if (target.func_70687_e(effect3)) {
                target.func_70690_d(effect3);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.TRAP, (wisp, target, aspect, total) -> {
            final float damage16 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage16);
            final PotionEffect effect4 = new PotionEffect(MobEffects.field_76421_d, MathHelper.func_76125_a(total / 20, 1, 10));
            if (target.func_70687_e(effect4)) {
                target.func_70690_d(effect4);
            }
            final PotionEffect effect5 = new PotionEffect(MobEffects.field_76437_t, MathHelper.func_76125_a(total / 20, 1, 10));
            if (target.func_70687_e(effect5)) {
                target.func_70690_d(effect5);
            }
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), true);
            return;
        });
        PrimalWispAttackRegistry.registerAttack(Aspect.WATER, (wisp, target, aspect, total) -> {
            final float damage17 = (float)wisp.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
            target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)wisp).func_82726_p(), damage17);
            target.func_70015_d(0);
            wisp.func_184185_a(SoundEvents.field_187547_bF, 0.2f, 1.2f);
            PrimalWispAttackRegistry.createWispZap((Entity)wisp, (Entity)target, aspect.getColor(), false);
        });
    }
}
