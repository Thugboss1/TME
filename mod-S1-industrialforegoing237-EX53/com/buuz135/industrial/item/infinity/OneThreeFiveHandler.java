// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.infinity;

import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.buuz135.industrial.proxy.network.SpecialParticleMessage;
import com.buuz135.industrial.IndustrialForegoing;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.Entity;
import com.buuz135.industrial.proxy.client.particle.ParticleVex;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.UUID;
import java.util.HashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "industrialforegoing")
public class OneThreeFiveHandler
{
    public static final String SPECIAL = "135135";
    public static HashMap<UUID, Long> SPECIAL_ENTITIES;
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        if (Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71439_g.field_70170_p != null && !Minecraft.func_71410_x().func_147113_T() && Minecraft.func_71410_x().field_71439_g.field_70170_p.func_82737_E() % 2L == 0L) {
            final BlockPos pos = new BlockPos(Minecraft.func_71410_x().field_71439_g.field_70165_t, Minecraft.func_71410_x().field_71439_g.field_70163_u, Minecraft.func_71410_x().field_71439_g.field_70161_v);
            Minecraft.func_71410_x().field_71439_g.field_70170_p.func_175647_a((Class)EntityLiving.class, new AxisAlignedBB(pos.func_177982_a(32, 32, 32), pos.func_177982_a(-32, -32, -32)), input -> input.func_110124_au().toString().contains("135135")).forEach(living -> Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleVex((Entity)living)));
            Minecraft.func_71410_x().field_71439_g.field_70170_p.func_175647_a((Class)EntityPlayer.class, new AxisAlignedBB(pos.func_177982_a(32, 32, 32), pos.func_177982_a(-32, -32, -32)), input -> OneThreeFiveHandler.SPECIAL_ENTITIES.containsKey(input.func_110124_au())).forEach(living -> Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleVex((Entity)living)));
        }
        final List<UUID> toRemove = new ArrayList<UUID>();
        final Iterator<UUID> iterator = OneThreeFiveHandler.SPECIAL_ENTITIES.keySet().iterator();
        UUID uuid = null;
        while (iterator.hasNext()) {
            uuid = iterator.next();
            if (System.currentTimeMillis() >= OneThreeFiveHandler.SPECIAL_ENTITIES.get(uuid) + 1000L) {
                toRemove.add(uuid);
            }
        }
        toRemove.forEach(uuid -> {
            final Long n = OneThreeFiveHandler.SPECIAL_ENTITIES.remove(uuid);
        });
    }
    
    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        if (event.player.field_70170_p.func_82737_E() % 20L == 0L) {
            for (final ItemStack stack : event.player.field_71071_by.field_70462_a) {
                if (stack.func_77973_b().equals(ItemRegistry.itemInfinityDrill) && ItemRegistry.itemInfinityDrill.isSpecial(stack)) {
                    IndustrialForegoing.NETWORK.sendToAllAround((IMessage)new SpecialParticleMessage(event.player.func_110124_au()), new NetworkRegistry.TargetPoint(event.player.field_71093_bK, event.player.field_70165_t, event.player.field_70163_u, event.player.field_70161_v, 64.0));
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onEntityKill(final LivingDeathEvent event) {
        if (event.getEntityLiving().func_110124_au().toString().contains("135135") && event.getSource().func_76346_g() instanceof EntityPlayer && !(event.getSource().func_76346_g() instanceof FakePlayer)) {
            final EntityPlayer player = (EntityPlayer)event.getSource().func_76346_g();
            if (player.func_184614_ca().func_77973_b().equals(ItemRegistry.itemInfinityDrill)) {
                player.func_184614_ca().func_77978_p().func_74757_a("Special", true);
            }
        }
    }
    
    static {
        OneThreeFiveHandler.SPECIAL_ENTITIES = new HashMap<UUID, Long>();
    }
}
