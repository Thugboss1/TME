// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.teamlapen.vampirism_integrations.VampirismIntegrationsMod;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import mca.entity.EntityVillagerMCA;
import de.teamlapen.vampirism.api.event.VampirismVillageEvent;

class EventHandlerMCA
{
    @SubscribeEvent
    public void onCreateAggressiveVillager(final VampirismVillageEvent.MakeAggressive event) {
        try {
            if (event.getOldVillager() instanceof EntityVillagerMCA) {
                final EntityAngryVillagerMCA angry = EntityAngryVillagerMCA.makeAngry((EntityVillagerMCA)event.getOldVillager());
                event.setAgressiveVillager((IVillageCaptureEntity)angry);
                event.setCanceled(true);
            }
        }
        catch (final Exception e) {
            VampirismIntegrationsMod.log.e("MCA_Events", (Throwable)e, "Failed to make villager aggressive", new Object[0]);
        }
    }
    
    @SubscribeEvent
    public void onSpawnNewVillager(final VampirismVillageEvent.SpawnNewVillager event) {
        try {
            final EntityVillagerMCA villager = new EntityVillagerMCA(event.getSeedVillager().func_130014_f_());
            villager.attributes.assignRandomName();
            villager.attributes.assignRandomGender();
            villager.attributes.assignRandomPersonality();
            villager.attributes.assignRandomSkin();
            villager.func_82149_j((Entity)event.getSeedVillager());
            event.setNewVillager((EntityVillager)villager);
            event.setResult(Event.Result.ALLOW);
        }
        catch (final Exception e) {
            VampirismIntegrationsMod.log.e("MCA_Events", (Throwable)e, "Failed to spawn new MCA villager", new Object[0]);
        }
    }
}
