// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.entity;

import net.minecraft.entity.player.EntityPlayerMP;
import de.teamlapen.lib.network.UpdateEntityPacket;
import de.teamlapen.lib.lib.network.ISyncable;
import net.minecraft.entity.EntityCreature;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.lib.network.RequestPlayerUpdatePacket;
import de.teamlapen.lib.VampLib;
import de.teamlapen.lib.HelperRegistry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.EnumFacing;
import de.teamlapen.lib.lib.entity.IPlayerEventListener;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.common.capabilities.Capability;

public class EntityEventHandler
{
    private final Capability[] listeners;
    
    public EntityEventHandler(final Capability[] listeners) {
        this.listeners = listeners;
    }
    
    @SubscribeEvent
    public void onChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent event) {
        for (final Capability listener : this.listeners) {
            ((IPlayerEventListener)event.player.getCapability(listener, (EnumFacing)null)).onChangedDimension(event.fromDim, event.toDim);
        }
    }
    
    @SubscribeEvent
    public void onEntityJoinWorld(final EntityJoinWorldEvent event) {
        if (event.getEntity().func_130014_f_().field_72995_K && event.getEntity() instanceof EntityPlayer && ((EntityPlayer)event.getEntity()).func_175144_cb() && HelperRegistry.getSyncablePlayerCaps().size() > 0) {
            VampLib.dispatcher.sendToServer((IMessage)new RequestPlayerUpdatePacket());
        }
        if (event.getEntity() instanceof EntityPlayer) {
            for (final Capability listener : this.listeners) {
                ((IPlayerEventListener)event.getEntity().getCapability(listener, (EnumFacing)null)).onJoinWorld();
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingAttack(final LivingAttackEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            for (final Capability listener : this.listeners) {
                final boolean cancel = ((IPlayerEventListener)event.getEntity().getCapability(listener, (EnumFacing)null)).onEntityAttacked(event.getSource(), event.getAmount());
                if (cancel) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingDeath(final LivingDeathEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            for (final Capability listener : this.listeners) {
                ((IPlayerEventListener)event.getEntity().getCapability(listener, (EnumFacing)null)).onDeath(event.getSource());
            }
        }
    }
    
    @SubscribeEvent
    public void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity() instanceof EntityPlayer) {
            for (final Capability listener : this.listeners) {
                ((IPlayerEventListener)event.getEntity().getCapability(listener, (EnumFacing)null)).onUpdate();
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        for (final Capability listener : this.listeners) {
            ((IPlayerEventListener)event.getEntity().getCapability(listener, (EnumFacing)null)).onPlayerClone(event.getOriginal(), event.isWasDeath());
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        for (final Capability listener : this.listeners) {
            ((IPlayerEventListener)event.player.getCapability(listener, (EnumFacing)null)).onPlayerLoggedIn();
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        for (final Capability listener : this.listeners) {
            ((IPlayerEventListener)event.player.getCapability(listener, (EnumFacing)null)).onPlayerLoggedOut();
        }
    }
    
    @SubscribeEvent
    public void onPlayerUpdate(final TickEvent.PlayerTickEvent event) {
        for (final Capability listener : this.listeners) {
            ((IPlayerEventListener)event.player.getCapability(listener, (EnumFacing)null)).onUpdatePlayer(event.phase);
        }
    }
    
    @SubscribeEvent
    public void onStartTracking(final net.minecraftforge.event.entity.player.PlayerEvent.StartTracking event) {
        if ((event.getTarget() instanceof EntityCreature && HelperRegistry.getSyncableEntityCaps().size() > 0) || event.getTarget() instanceof ISyncable || (event.getTarget() instanceof EntityPlayer && HelperRegistry.getSyncablePlayerCaps().size() > 0)) {
            final UpdateEntityPacket packet = UpdateEntityPacket.createJoinWorldPacket(event.getTarget());
            VampLib.dispatcher.sendTo((IMessage)packet, (EntityPlayerMP)event.getEntityPlayer());
        }
    }
}
