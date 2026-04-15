// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fluids.Fluid;
import java.util.HashSet;
import java.util.HashMap;

public class ChemthrowerHandler
{
    public static HashMap<String, ChemthrowerEffect> effectMap;
    public static HashSet<String> flammableList;
    public static HashSet<String> gasList;
    
    public static void registerEffect(final Fluid fluid, final ChemthrowerEffect effect) {
        if (fluid != null) {
            registerEffect(fluid.getName(), effect);
        }
    }
    
    public static void registerEffect(final String fluidName, final ChemthrowerEffect effect) {
        ChemthrowerHandler.effectMap.put(fluidName, effect);
    }
    
    public static ChemthrowerEffect getEffect(final Fluid fluid) {
        if (fluid != null) {
            return getEffect(fluid.getName());
        }
        return null;
    }
    
    public static ChemthrowerEffect getEffect(final String fluidName) {
        return ChemthrowerHandler.effectMap.get(fluidName);
    }
    
    public static void registerFlammable(final Fluid fluid) {
        if (fluid != null) {
            registerFlammable(fluid.getName());
        }
    }
    
    public static void registerFlammable(final String fluidName) {
        ChemthrowerHandler.flammableList.add(fluidName);
    }
    
    public static boolean isFlammable(final Fluid fluid) {
        return fluid != null && ChemthrowerHandler.flammableList.contains(fluid.getName());
    }
    
    public static boolean isFlammable(final String fluidName) {
        return ChemthrowerHandler.flammableList.contains(fluidName);
    }
    
    public static void registerGas(final Fluid fluid) {
        if (fluid != null) {
            registerGas(fluid.getName());
        }
    }
    
    public static void registerGas(final String fluidName) {
        ChemthrowerHandler.gasList.add(fluidName);
    }
    
    public static boolean isGas(final Fluid fluid) {
        return fluid != null && ChemthrowerHandler.gasList.contains(fluid.getName());
    }
    
    public static boolean isGas(final String fluidName) {
        return ChemthrowerHandler.gasList.contains(fluidName);
    }
    
    static {
        ChemthrowerHandler.effectMap = new HashMap<String, ChemthrowerEffect>();
        ChemthrowerHandler.flammableList = new HashSet<String>();
        ChemthrowerHandler.gasList = new HashSet<String>();
    }
    
    public abstract static class ChemthrowerEffect
    {
        public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
            this.applyToEntity(target, shooter, thrower, fluid.getFluid());
        }
        
        public abstract void applyToEntity(final EntityLivingBase p0, @Nullable final EntityPlayer p1, final ItemStack p2, final Fluid p3);
        
        public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
            this.applyToBlock(world, mop, shooter, thrower, fluid.getFluid());
        }
        
        public abstract void applyToBlock(final World p0, final RayTraceResult p1, @Nullable final EntityPlayer p2, final ItemStack p3, final Fluid p4);
    }
    
    public static class ChemthrowerEffect_Damage extends ChemthrowerEffect
    {
        DamageSource source;
        float damage;
        
        public ChemthrowerEffect_Damage(final DamageSource source, final float damage) {
            this.source = source;
            this.damage = damage;
        }
        
        @Override
        public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            if (this.source != null && target.func_70097_a(this.source, this.damage)) {
                target.field_70172_ad *= (int)0.75;
                if (this.source.func_76347_k() && !target.func_70045_F()) {
                    target.func_70015_d(fluid.isGaseous() ? 2 : 5);
                }
            }
        }
        
        @Override
        public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
        }
    }
    
    public static class ChemthrowerEffect_Potion extends ChemthrowerEffect_Damage
    {
        PotionEffect[] potionEffects;
        float[] effectChances;
        boolean isNegative;
        
        public ChemthrowerEffect_Potion(final DamageSource source, final float damage, final PotionEffect... effects) {
            super(source, damage);
            this.isNegative = false;
            this.potionEffects = effects;
            this.effectChances = new float[this.potionEffects.length];
            for (int i = 0; i < this.effectChances.length; ++i) {
                this.effectChances[i] = 1.0f;
                if (this.potionEffects[i] != null && this.potionEffects[i].func_188419_a() != null) {
                    this.isNegative |= this.potionEffects[i].func_188419_a().func_76398_f();
                }
            }
        }
        
        public ChemthrowerEffect_Potion(final DamageSource source, final float damage, final Potion potion, final int duration, final int amplifier) {
            this(source, damage, new PotionEffect[] { new PotionEffect(potion, duration, amplifier) });
        }
        
        public ChemthrowerEffect_Potion setEffectChance(final int effectIndex, final float chance) {
            if (effectIndex >= 0 && effectIndex < this.effectChances.length) {
                this.effectChances[effectIndex] = chance;
            }
            return this;
        }
        
        public boolean getIsNegative() {
            return this.isNegative;
        }
        
        @Override
        public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            super.applyToEntity(target, shooter, thrower, fluid);
            if (this.potionEffects != null && this.potionEffects.length > 0) {
                for (int iEffect = 0; iEffect < this.potionEffects.length; ++iEffect) {
                    if (target.func_70681_au().nextFloat() < this.effectChances[iEffect]) {
                        final PotionEffect e = this.potionEffects[iEffect];
                        final PotionEffect newEffect = new PotionEffect(e.func_188419_a(), e.func_76459_b(), e.func_76458_c());
                        newEffect.setCurativeItems((List)new ArrayList(e.getCurativeItems()));
                        target.func_70690_d(newEffect);
                    }
                }
            }
        }
    }
    
    public static class ChemthrowerEffect_Extinguish extends ChemthrowerEffect
    {
        private static DamageSource getPlayerDrownDamage(final EntityPlayer player) {
            if (player == null) {
                return DamageSource.field_76369_e;
            }
            return new EntityDamageSource(DamageSource.field_76369_e.func_76355_l(), (Entity)player).func_76348_h();
        }
        
        @Override
        public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            if (target.func_70027_ad()) {
                target.func_70066_B();
            }
            if ((target instanceof EntityBlaze || target instanceof EntityEnderman) && target.func_70097_a(getPlayerDrownDamage(shooter), 3.0f)) {
                target.field_70172_ad *= (int)0.75;
            }
        }
        
        @Override
        public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            final Block b = world.func_180495_p(mop.func_178782_a().func_177972_a(mop.field_178784_b)).func_177230_c();
            if (b instanceof BlockFire) {
                world.func_175698_g(mop.func_178782_a().func_177972_a(mop.field_178784_b));
            }
        }
    }
    
    public static class ChemthrowerEffect_RandomTeleport extends ChemthrowerEffect_Damage
    {
        float chance;
        
        public ChemthrowerEffect_RandomTeleport(final DamageSource source, final float damage, final float chance) {
            super(source, damage);
            this.chance = chance;
        }
        
        @Override
        public void applyToEntity(final EntityLivingBase target, final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            super.applyToEntity(target, shooter, thrower, fluid);
            if (Utils.RAND.nextFloat() < this.chance) {
                final double x = target.field_70165_t - 8.0 + Utils.RAND.nextInt(17);
                final double y = target.field_70163_u + Utils.RAND.nextInt(8);
                final double z = target.field_70161_v - 8.0 + Utils.RAND.nextInt(17);
                if (!target.field_70170_p.func_180495_p(new BlockPos(x, y, z)).func_185904_a().func_76220_a()) {
                    final EnderTeleportEvent event = new EnderTeleportEvent(target, x, y, z, 0.0f);
                    if (MinecraftForge.EVENT_BUS.post((Event)event)) {
                        return;
                    }
                    target.func_70634_a(event.getTargetX(), event.getTargetY(), event.getTargetZ());
                    target.field_70170_p.func_184134_a(target.field_70165_t, target.field_70163_u, target.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
                }
            }
        }
    }
}
