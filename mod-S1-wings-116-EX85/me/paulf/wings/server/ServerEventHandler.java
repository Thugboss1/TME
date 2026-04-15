// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server;

import me.paulf.wings.util.ItemPlacing;
import net.minecraft.inventory.EntityEquipmentSlot;
import me.paulf.wings.server.flight.ConstructWingsAccessorEvent;
import me.paulf.wings.server.asm.GetLivingHeadLimitEvent;
import me.paulf.wings.server.asm.PlayerFlownEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import me.paulf.wings.server.asm.PlayerFlightCheckEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import me.paulf.wings.server.flight.Flight;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.server.apparatus.FlightApparatuses;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import me.paulf.wings.server.flight.Flights;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.stats.StatBase;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.item.ItemStack;
import me.paulf.wings.server.item.WingsItems;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Items;
import net.minecraft.entity.passive.EntityBat;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class ServerEventHandler
{
    private ServerEventHandler() {
    }
    
    @SubscribeEvent
    public static void onPlayerEntityInteract(final PlayerInteractEvent.EntityInteract event) {
        final EntityPlayer player = event.getEntityPlayer();
        final EnumHand hand = event.getHand();
        final ItemStack stack = player.func_184586_b(hand);
        if (event.getTarget() instanceof EntityBat && stack.func_77973_b() == Items.field_151069_bo) {
            player.field_70170_p.func_184148_a(player, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187615_H, SoundCategory.NEUTRAL, 1.0f, 1.0f);
            final ItemStack destroyed = stack.func_77946_l();
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            final StatBase useStat = StatList.func_188057_b(Items.field_151069_bo);
            if (useStat != null) {
                player.func_71029_a(useStat);
            }
            final ItemStack batBlood = new ItemStack(WingsItems.BAT_BLOOD);
            if (stack.func_190926_b()) {
                ForgeEventFactory.onPlayerDestroyItem(player, destroyed, hand);
                player.func_184611_a(hand, batBlood);
            }
            else if (!player.field_71071_by.func_70441_a(batBlood)) {
                player.func_71019_a(batBlood, false);
            }
            event.setCancellationResult(EnumActionResult.SUCCESS);
        }
    }
    
    @SubscribeEvent
    public static void onEntityMount(final EntityMountEvent event) {
        if (event.isMounting()) {
            Flights.ifPlayer(event.getEntityMounting(), (player, flight) -> {
                if (flight.isFlying()) {
                    event.setCanceled(true);
                }
            });
        }
    }
    
    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        final Flight flight;
        if (event.phase == TickEvent.Phase.END && (flight = Flights.get(event.player)) != null) {
            flight.tick(event.player, FlightApparatuses.find((EntityLivingBase)event.player));
        }
    }
    
    @SubscribeEvent
    public static void onLivingDeath(final LivingDeathEvent event) {
        Flights.ifPlayer((Entity)event.getEntityLiving(), (player, flight) -> flight.setIsFlying(false, Flight.PlayerSet.ofAll()));
    }
    
    @SubscribeEvent
    public static void onPlayerFlightCheck(final PlayerFlightCheckEvent event) {
        final Flight flight = Flights.get(event.getEntityPlayer());
        if (flight != null && flight.isFlying()) {
            event.setResult(Event.Result.ALLOW);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerFlown(final PlayerFlownEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        final Flight flight = Flights.get(player);
        if (flight != null) {
            flight.onFlown(player, FlightApparatuses.find((EntityLivingBase)event.getEntityPlayer()), event.getDirection());
        }
    }
    
    @SubscribeEvent
    public static void onGetLivingHeadLimit(final GetLivingHeadLimitEvent event) {
        Flights.ifPlayer((Entity)event.getEntityLiving(), (player, flight) -> {
            if (flight.isFlying()) {
                event.setHardLimit(50.0f);
                event.disableSoftLimit();
            }
        });
    }
    
    @SubscribeEvent
    public static void onConstructWingsAccessor(final ConstructWingsAccessorEvent event) {
        event.addPlacing(ItemPlacing.forArmor(EntityEquipmentSlot.CHEST));
    }
}
