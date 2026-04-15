// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Iterator;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.advancements.Advancement;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CustomCriteriaTriggers;
import net.darkhax.gamestages.event.GameStageEvent;

public class GamestagesEventHandler
{
    @SubscribeEvent
    public void addedGameStage(final GameStageEvent.Added event) {
        if (!event.getEntityPlayer().field_70170_p.field_72995_K) {
            CustomCriteriaTriggers.GAME_STAGE.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getStageName());
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
            final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
            for (final Advancement advancement : manager.func_192780_b()) {
                final PlayerAdvancements playerAdvancements = player.func_192039_O();
                final boolean flag = playerAdvancements.func_192738_c(advancement);
                final boolean flag2 = playerAdvancements.field_192759_g.contains(advancement);
                if (flag && !flag2) {
                    playerAdvancements.field_192759_g.add(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
                else {
                    if (flag || !flag2) {
                        continue;
                    }
                    playerAdvancements.field_192759_g.remove(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void removedGameStage(final GameStageEvent.Removed event) {
        if (!event.getEntityPlayer().field_70170_p.field_72995_K) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
            final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
            for (final Advancement advancement : manager.func_192780_b()) {
                final PlayerAdvancements playerAdvancements = player.func_192039_O();
                final boolean flag = playerAdvancements.func_192738_c(advancement);
                final boolean flag2 = playerAdvancements.field_192759_g.contains(advancement);
                if (flag && !flag2) {
                    playerAdvancements.field_192759_g.add(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
                else {
                    if (flag || !flag2) {
                        continue;
                    }
                    playerAdvancements.field_192759_g.remove(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
            }
        }
    }
}
