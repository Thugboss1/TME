// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.tan;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import toughasnails.api.stat.capability.IThirst;
import toughasnails.api.thirst.ThirstHelper;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEvent;

public class ThirstHandler
{
    @SubscribeEvent
    public void onPlayerUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity().field_70173_aa % 32 == 0 && event.getEntity() instanceof EntityPlayer && Helper.isVampire(event.getEntity())) {
            final IThirst thirst = ThirstHelper.getThirstData((EntityPlayer)event.getEntity());
            if (thirst.getThirst() < 2) {
                thirst.setThirst(2);
            }
        }
    }
}
