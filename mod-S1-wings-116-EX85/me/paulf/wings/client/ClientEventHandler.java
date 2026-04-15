// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client;

import me.paulf.wings.server.apparatus.FlightApparatuses;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.client.audio.ISound;
import me.paulf.wings.client.audio.WingsSound;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import me.paulf.wings.server.asm.EmptyOffHandPresentEvent;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import me.paulf.wings.client.flight.FlightView;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.client.flight.FlightViews;
import net.minecraft.client.entity.AbstractClientPlayer;
import me.paulf.wings.server.asm.GetCameraEyeHeightEvent;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.ilexiconn.llibrary.client.event.ApplyRenderRotationsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.model.ModelBiped;
import me.paulf.wings.server.flight.Flight;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelBase;
import me.paulf.wings.util.Mth;
import me.paulf.wings.server.flight.Flights;
import net.ilexiconn.llibrary.client.event.PlayerModelEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "wings")
public final class ClientEventHandler
{
    private ClientEventHandler() {
    }
    
    @SubscribeEvent
    public static void onSetRotationAngles(final PlayerModelEvent.SetRotationAngles event) {
        final EntityPlayer player = event.getEntityPlayer();
        final float delta = event.getRotation() - player.field_70173_aa;
        final Flight flight = Flights.get(player);
        final float amt;
        if (flight != null && (amt = flight.getFlyingAmount(delta)) > 0.0f) {
            final ModelBiped model = event.getModel();
            final float pitch = event.getRotationPitch();
            model.field_78116_c.field_78795_f = Mth.toRadians(Mth.lerp(pitch, pitch / 4.0f - 90.0f, amt));
            model.field_178724_i.field_78795_f = Mth.lerp(model.field_178724_i.field_78795_f, -3.2f, amt);
            model.field_178723_h.field_78795_f = Mth.lerp(model.field_178723_h.field_78795_f, -3.2f, amt);
            model.field_178722_k.field_78795_f = Mth.lerp(model.field_178722_k.field_78795_f, 0.0f, amt);
            model.field_178721_j.field_78795_f = Mth.lerp(model.field_178721_j.field_78795_f, 0.0f, amt);
            ModelBase.func_178685_a(model.field_78116_c, model.field_178720_f);
            if (model instanceof ModelPlayer) {
                final ModelPlayer playerModel = (ModelPlayer)model;
                ModelBase.func_178685_a(playerModel.field_178722_k, playerModel.field_178733_c);
                ModelBase.func_178685_a(playerModel.field_178721_j, playerModel.field_178731_d);
                ModelBase.func_178685_a(playerModel.field_178724_i, playerModel.field_178734_a);
                ModelBase.func_178685_a(playerModel.field_178723_h, playerModel.field_178732_b);
            }
        }
    }
    
    @SubscribeEvent
    public static void onApplyRenderRotations(final ApplyRenderRotationsEvent.Post event) {
        Flights.ifPlayer((Entity)event.getEntity(), (player, flight) -> {
            final float delta = event.getPartialTicks();
            final float amt = flight.getFlyingAmount(delta);
            if (amt > 0.0f) {
                final float roll = Mth.lerpDegrees(player.field_70760_ar - player.field_70126_B, player.field_70761_aq - player.field_70177_z, delta);
                final float pitch = -Mth.lerpDegrees(player.field_70127_C, player.field_70125_A, delta) - 90.0f;
                GlStateManager.func_179114_b(Mth.lerpDegrees(0.0f, roll, amt), 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(Mth.lerpDegrees(0.0f, pitch, amt), 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -1.2f * Mth.easeInOut(amt), 0.0f);
            }
        });
    }
    
    @SubscribeEvent
    public static void onGetCameraEyeHeight(final GetCameraEyeHeightEvent event) {
        final Entity entity = event.getEntity();
        final FlightView flight;
        if (entity instanceof AbstractClientPlayer && (flight = FlightViews.get((EntityLivingBase)entity)) != null) {
            flight.tickEyeHeight(event.getValue(), event.getDelta(), event::setValue);
        }
    }
    
    @SubscribeEvent
    public static void onCameraSetup(final EntityViewRenderEvent.CameraSetup event) {
        Flights.ifPlayer(event.getEntity(), (player, flight) -> {
            final float delta = (float)event.getRenderPartialTicks();
            final float amt = flight.getFlyingAmount(delta);
            if (amt > 0.0f) {
                final float roll = Mth.lerpDegrees(player.field_70760_ar - player.field_70126_B, player.field_70761_aq - player.field_70177_z, delta);
                event.setRoll(Mth.lerpDegrees(0.0f, -roll * 0.25f, amt));
            }
        });
    }
    
    @SubscribeEvent
    public static void onEmptyOffHandPresentEvent(final EmptyOffHandPresentEvent event) {
        final Flight flight = Flights.get((EntityPlayer)event.getPlayer());
        if (flight != null && flight.getFlyingAmount(1.0f) > 0.0f) {
            event.setResult(Event.Result.ALLOW);
        }
    }
    
    @SubscribeEvent
    public static void onEntityJoinWorld(final EntityJoinWorldEvent event) {
        Flights.ifPlayer(event.getEntity(), EntityPlayer::func_175144_cb, (player, flight) -> Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)new WingsSound(player, flight)));
    }
    
    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        final EntityPlayer entity;
        if (event.phase == TickEvent.Phase.END && (entity = event.player) instanceof AbstractClientPlayer) {
            final AbstractClientPlayer player = (AbstractClientPlayer)entity;
            final FlightView flight = FlightViews.get((EntityLivingBase)player);
            if (flight != null) {
                flight.tick(FlightApparatuses.find((EntityLivingBase)player));
            }
        }
    }
}
