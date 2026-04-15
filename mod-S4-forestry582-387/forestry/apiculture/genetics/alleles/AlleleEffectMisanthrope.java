// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.core.utils.DamageSourceForestry;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.BeeManager;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.DamageSource;

public class AlleleEffectMisanthrope extends AlleleEffectThrottled
{
    private static final DamageSource damageSourceBeeEnd;
    
    public AlleleEffectMisanthrope() {
        super("misanthrope", true, 20, false, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityPlayer> players = AlleleEffect.getEntitiesInRange(genome, housing, EntityPlayer.class);
        for (final EntityPlayer player : players) {
            int damage = 4;
            final int count = BeeManager.armorApiaristHelper.wearsItems((EntityLivingBase)player, this.getUID(), true);
            damage -= count;
            if (damage <= 0) {
                continue;
            }
            player.func_70097_a(AlleleEffectMisanthrope.damageSourceBeeEnd, (float)damage);
        }
        return storedData;
    }
    
    static {
        damageSourceBeeEnd = new DamageSourceForestry("bee.end");
    }
}
