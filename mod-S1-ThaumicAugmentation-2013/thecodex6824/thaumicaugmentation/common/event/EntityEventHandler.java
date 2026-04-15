// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketLivingEquipmentChange;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityThrowable;
import thecodex6824.thaumicaugmentation.common.entity.EntityFocusShield;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thecodex6824.thaumicaugmentation.api.entity.PortalStateManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.entity.CapabilityPortalState;
import thecodex6824.thaumicaugmentation.api.entity.IPortalState;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class EntityEventHandler
{
    @SubscribeEvent
    public static void onEntityJoinWorld(final EntityJoinWorldEvent event) {
        final IPortalState state = (IPortalState)event.getEntity().getCapability((Capability)CapabilityPortalState.PORTAL_STATE, (EnumFacing)null);
        if (state != null && state.isInPortal()) {
            PortalStateManager.markEntityInPortal(event.getEntity());
        }
    }
    
    @SubscribeEvent
    public static void onProjectileCollide(final ProjectileImpactEvent event) {
        if (event.getRayTraceResult().field_72308_g instanceof EntityFocusShield) {
            final EntityFocusShield s = (EntityFocusShield)event.getRayTraceResult().field_72308_g;
            if (s.func_70902_q() != null) {
                final Entity projectile = event.getEntity();
                if (projectile instanceof EntityThrowable && s.func_70902_q().equals((Object)((EntityThrowable)projectile).func_85052_h())) {
                    event.setCanceled(true);
                    return;
                }
                if (projectile instanceof EntityArrow && s.func_70902_q().equals((Object)((EntityArrow)projectile).field_70250_c)) {
                    event.setCanceled(true);
                    return;
                }
                if (projectile instanceof EntityFireball && s.func_70902_q().equals((Object)((EntityFireball)projectile).field_70235_a)) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            PortalStateManager.tick();
        }
    }
    
    @SubscribeEvent
    public static void onLivingEquipmentChange(final LivingEquipmentChangeEvent event) {
        final EntityLivingBase entity = event.getEntityLiving();
        if (!entity.func_130014_f_().field_72995_K) {
            final PacketLivingEquipmentChange packet = new PacketLivingEquipmentChange(entity.func_145782_y(), event.getSlot(), event.getTo());
            TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)entity);
            if (entity instanceof EntityPlayerMP) {
                TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)entity);
            }
        }
    }
}
