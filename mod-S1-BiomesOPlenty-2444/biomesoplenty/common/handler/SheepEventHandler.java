// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import biomesoplenty.common.entities.ai.EntityAIEatBOPGrass;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;

public class SheepEventHandler
{
    @SubscribeEvent
    public void onEntityJoin(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntitySheep) {
            final EntitySheep sheep = (EntitySheep)event.getEntity();
            sheep.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIEatBOPGrass((EntityLiving)sheep));
        }
    }
}
