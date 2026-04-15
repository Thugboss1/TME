// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.util;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.ai.EntityAIBase;
import cpw.mods.ironchest.common.ai.IronChestAIOcelotSit;
import net.minecraft.entity.ai.EntityAIOcelotSit;
import net.minecraft.entity.ai.EntityAITasks;
import java.util.HashSet;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraftforge.event.entity.living.LivingEvent;

public class OcelotsSitOnChestsHandler
{
    @SubscribeEvent
    public void changeSittingTaskForOcelots(final LivingEvent.LivingUpdateEvent evt) {
        if (evt.getEntityLiving().field_70173_aa < 5 && evt.getEntityLiving() instanceof EntityOcelot) {
            final HashSet<EntityAITasks.EntityAITaskEntry> hashset = new HashSet<EntityAITasks.EntityAITaskEntry>();
            final EntityOcelot ocelot = (EntityOcelot)evt.getEntityLiving();
            for (final EntityAITasks.EntityAITaskEntry task : ocelot.field_70714_bg.field_75782_a) {
                if (task.field_75733_a.getClass() == EntityAIOcelotSit.class) {
                    hashset.add(task);
                }
            }
            for (final EntityAITasks.EntityAITaskEntry task : hashset) {
                ocelot.field_70714_bg.func_85156_a(task.field_75733_a);
                ocelot.field_70714_bg.func_75776_a(task.field_75731_b, (EntityAIBase)new IronChestAIOcelotSit(ocelot, 0.4f));
            }
        }
    }
}
