// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.core.utils.DamageSourceForestry;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.BeeManager;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.DamageSource;

public class AlleleEffectAggressive extends AlleleEffectThrottled
{
    private static final DamageSource damageSourceBeeAggressive;
    
    public AlleleEffectAggressive() {
        super("aggressive", true, 40, false, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityLivingBase> entities = AlleleEffect.getEntitiesInRange(genome, housing, EntityLivingBase.class);
        for (final EntityLivingBase entity : entities) {
            int damage = 4;
            final int count = BeeManager.armorApiaristHelper.wearsItems(entity, this.getUID(), true);
            damage -= count;
            if (damage <= 0) {
                continue;
            }
            entity.func_70097_a(AlleleEffectAggressive.damageSourceBeeAggressive, (float)damage);
        }
        return storedData;
    }
    
    static {
        damageSourceBeeAggressive = new DamageSourceForestry("bee.aggressive");
    }
}
