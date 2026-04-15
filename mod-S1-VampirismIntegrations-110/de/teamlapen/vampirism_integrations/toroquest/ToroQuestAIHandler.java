// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.toroquest;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.torocraft.toroquest.entities.EntitySentry;
import net.torocraft.toroquest.entities.EntityGuard;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import java.util.Iterator;
import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism_integrations.util.EntityAINearestVampireSmart;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.EntityCreature;

public class ToroQuestAIHandler
{
    private static void addAttackVampire(final EntityCreature entity) {
        int prio = -1;
        for (final EntityAITasks.EntityAITaskEntry task : entity.field_70715_bh.field_75782_a) {
            if (task.field_75733_a.getClass().equals(EntityAINearestAttackableTarget.class)) {
                prio = task.field_75731_b;
                break;
            }
        }
        if (prio != -1) {
            entity.field_70715_bh.func_75776_a(prio, (EntityAIBase)new EntityAINearestVampireSmart(entity, true, true));
        }
    }
    
    @SubscribeEvent
    public void onEntityCreated(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityGuard || event.getEntity() instanceof EntitySentry) {
            addAttackVampire((EntityCreature)event.getEntity());
        }
    }
}
