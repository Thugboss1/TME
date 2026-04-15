// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraft.entity.ai.EntityAITasks;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import forestry.apiculture.entities.AIAvoidPlayers;
import net.minecraft.entity.monster.EntityMob;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;

public class AlleleEffectRepulsion extends AlleleEffectThrottled
{
    public AlleleEffectRepulsion() {
        super("repulsion", false, 100, true, true);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityMob> mobs = AlleleEffect.getEntitiesInRange(genome, housing, EntityMob.class);
        for (final EntityMob mob : mobs) {
            if (!this.isMobAvoidingPlayers(mob)) {
                mob.field_70714_bg.func_75776_a(3, (EntityAIBase)new AIAvoidPlayers((EntityCreature)mob, 6.0f, 0.25f, 0.3f));
                mob.field_70714_bg.func_75774_a();
            }
        }
        return storedData;
    }
    
    private boolean isMobAvoidingPlayers(final EntityMob mob) {
        for (final Object objT : mob.field_70714_bg.field_75782_a) {
            final EntityAITasks.EntityAITaskEntry task = (EntityAITasks.EntityAITaskEntry)objT;
            if (task.field_75733_a instanceof AIAvoidPlayers) {
                return true;
            }
        }
        return false;
    }
}
