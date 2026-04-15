// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.core.utils.DamageSourceForestry;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.monster.EntityMob;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.DamageSource;

public class AlleleEffectHeroic extends AlleleEffectThrottled
{
    private static final DamageSource damageSourceBeeHeroic;
    
    public AlleleEffectHeroic() {
        super("heroic", false, 40, true, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityMob> mobs = AlleleEffect.getEntitiesInRange(genome, housing, EntityMob.class);
        for (final EntityMob mob : mobs) {
            mob.func_70097_a(AlleleEffectHeroic.damageSourceBeeHeroic, 2.0f);
        }
        return storedData;
    }
    
    static {
        damageSourceBeeHeroic = new DamageSourceForestry("bee.heroic");
    }
}
