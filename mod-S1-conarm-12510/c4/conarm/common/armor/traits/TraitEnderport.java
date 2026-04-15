// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitEnderport extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.25f;
    
    public TraitEnderport() {
        super("enderport", TextFormatting.DARK_AQUA);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onLivingHurt(final LivingHurtEvent evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer && this.isStuck(evt.getSource())) {
            final int level = (int)ArmorHelper.getArmorAbilityLevel((EntityPlayer)evt.getEntityLiving(), this.getModifierIdentifier());
            if (level > 0 && TraitEnderport.random.nextFloat() < 0.25f * level) {
                for (int i = 0; i < 64; ++i) {
                    if (this.teleportRandomly(evt.getEntityLiving())) {
                        return;
                    }
                }
            }
        }
    }
    
    protected boolean isStuck(final DamageSource source) {
        return source == DamageSource.field_76371_c || source == DamageSource.field_76369_e || source == DamageSource.field_76368_d;
    }
    
    protected boolean teleportRandomly(final EntityLivingBase entity) {
        final double x = entity.field_70165_t + (TraitEnderport.random.nextDouble() - 0.5) * 64.0;
        final double y = entity.field_70163_u + (TraitEnderport.random.nextInt(64) - 32);
        final double z = entity.field_70161_v + (TraitEnderport.random.nextDouble() - 0.5) * 64.0;
        final EnderTeleportEvent evt = new EnderTeleportEvent(entity, x, y, z, 0.0f);
        if (MinecraftForge.EVENT_BUS.post((Event)evt)) {
            return false;
        }
        final boolean flag = this.attemptTeleport(entity, evt.getTargetX(), evt.getTargetY(), evt.getTargetZ());
        if (flag) {
            entity.field_70170_p.func_184148_a((EntityPlayer)null, entity.field_70169_q, entity.field_70167_r, entity.field_70166_s, SoundEvents.field_187534_aX, entity.func_184176_by(), 1.0f, 1.0f);
            entity.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
        }
        return flag;
    }
    
    private boolean attemptTeleport(final EntityLivingBase entity, final double x, final double y, final double z) {
        final double d0 = entity.field_70165_t;
        final double d2 = entity.field_70163_u;
        final double d3 = entity.field_70161_v;
        entity.field_70165_t = x;
        entity.field_70163_u = y;
        entity.field_70161_v = z;
        boolean flag = false;
        BlockPos blockpos = new BlockPos((Entity)entity);
        final World world = entity.field_70170_p;
        final Random random = entity.func_70681_au();
        if (world.func_175667_e(blockpos)) {
            boolean flag2 = false;
            while (!flag2 && blockpos.func_177956_o() > 0) {
                final BlockPos blockpos2 = blockpos.func_177977_b();
                final IBlockState iblockstate = world.func_180495_p(blockpos2);
                if (iblockstate.func_185904_a().func_76230_c()) {
                    flag2 = true;
                }
                else {
                    --entity.field_70163_u;
                    blockpos = blockpos2;
                }
            }
            if (flag2) {
                entity.func_70634_a(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
                if (world.func_184144_a((Entity)entity, entity.func_174813_aQ()).isEmpty() && !world.func_72953_d(entity.func_174813_aQ())) {
                    flag = (!world.func_72953_d(entity.func_174813_aQ()) || (entity.func_70055_a(Material.field_151586_h) && world.func_175623_d(entity.func_180425_c().func_177984_a())));
                }
            }
        }
        if (!flag) {
            entity.func_70634_a(d0, d2, d3);
            return false;
        }
        final int i = 128;
        for (int j = 0; j < 128; ++j) {
            final double d4 = j / 127.0;
            final float f = (random.nextFloat() - 0.5f) * 0.2f;
            final float f2 = (random.nextFloat() - 0.5f) * 0.2f;
            final float f3 = (random.nextFloat() - 0.5f) * 0.2f;
            final double d5 = d0 + (entity.field_70165_t - d0) * d4 + (random.nextDouble() - 0.5) * entity.field_70130_N * 2.0;
            final double d6 = d2 + (entity.field_70163_u - d2) * d4 + random.nextDouble() * entity.field_70131_O;
            final double d7 = d3 + (entity.field_70161_v - d3) * d4 + (random.nextDouble() - 0.5) * entity.field_70130_N * 2.0;
            world.func_175688_a(EnumParticleTypes.PORTAL, d5, d6, d7, (double)f, (double)f2, (double)f3, new int[0]);
        }
        if (entity instanceof EntityCreature) {
            ((EntityCreature)entity).func_70661_as().func_75499_g();
        }
        return true;
    }
}
