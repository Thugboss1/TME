// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.animation;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.ilexiconn.llibrary.server.event.AnimationEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.ilexiconn.llibrary.server.network.AnimationMessage;
import org.apache.commons.lang3.ArrayUtils;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.Entity;

public enum AnimationHandler
{
    INSTANCE;
    
    public <T extends Entity & IAnimatedEntity> void sendAnimationMessage(final T entity, final Animation animation) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        entity.setAnimation(animation);
        for (final EntityPlayer trackingPlayer : ((WorldServer)entity.field_70170_p).func_73039_n().getTrackingPlayers((Entity)entity)) {
            LLibrary.NETWORK_WRAPPER.sendTo((IMessage)new AnimationMessage(entity.func_145782_y(), ArrayUtils.indexOf((Object[])entity.getAnimations(), (Object)animation)), (EntityPlayerMP)trackingPlayer);
        }
    }
    
    public <T extends Entity & IAnimatedEntity> void updateAnimations(final T entity) {
        if (entity.getAnimation() == null) {
            entity.setAnimation(IAnimatedEntity.NO_ANIMATION);
        }
        else if (entity.getAnimation() != IAnimatedEntity.NO_ANIMATION) {
            if (entity.getAnimationTick() == 0) {
                final AnimationEvent event = new AnimationEvent.Start(entity, entity.getAnimation());
                if (!MinecraftForge.EVENT_BUS.post((Event)event)) {
                    this.sendAnimationMessage(entity, event.getAnimation());
                }
            }
            if (entity.getAnimationTick() < entity.getAnimation().getDuration()) {
                entity.setAnimationTick(entity.getAnimationTick() + 1);
                MinecraftForge.EVENT_BUS.post((Event)new AnimationEvent.Tick<Object>(entity, entity.getAnimation(), entity.getAnimationTick()));
            }
            if (entity.getAnimationTick() == entity.getAnimation().getDuration()) {
                if (!entity.getAnimation().doesLoop()) {
                    entity.setAnimation(IAnimatedEntity.NO_ANIMATION);
                }
                entity.setAnimationTick(0);
            }
        }
    }
}
