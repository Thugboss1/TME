// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight;

import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.entity.AbstractClientPlayer;
import me.paulf.wings.server.flight.AttachFlightCapabilityEvent;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.util.CapabilityHolder;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings", value = { Side.CLIENT })
public final class FlightViews
{
    private static final CapabilityHolder<EntityLivingBase, FlightView, CapabilityHolder.State<EntityLivingBase, FlightView>> HOLDER;
    
    private FlightViews() {
    }
    
    public static boolean has(final EntityLivingBase player) {
        return FlightViews.HOLDER.state().has(player, null);
    }
    
    @Nullable
    public static FlightView get(final EntityLivingBase player) {
        return FlightViews.HOLDER.state().get(player, null);
    }
    
    @CapabilityInject(FlightView.class)
    static void inject(final Capability<FlightView> capability) {
        FlightViews.HOLDER.inject(capability);
    }
    
    @SubscribeEvent
    public static void onAttachCapabilities(final AttachFlightCapabilityEvent event) {
        final Entity entity = event.getObject();
        if (entity instanceof AbstractClientPlayer) {
            event.addCapability(new ResourceLocation("wings", "flight_view"), FlightViews.HOLDER.state().providerBuilder(new FlightViewDefault((EntityPlayer)entity, event.getInstance())).build());
        }
    }
    
    @SubscribeEvent
    public static void onAttachCapabilities(final AttachCapabilitiesEvent<Entity> event) {
        final Entity entity = (Entity)event.getObject();
        if (entity instanceof EntityLivingBase && !(entity instanceof AbstractClientPlayer)) {
            event.addCapability(new ResourceLocation("wings", "flight_view"), FlightViews.HOLDER.state().providerBuilder(new FlightViewStatic((EntityLivingBase)entity)).build());
        }
    }
    
    static {
        HOLDER = CapabilityHolder.create();
    }
}
