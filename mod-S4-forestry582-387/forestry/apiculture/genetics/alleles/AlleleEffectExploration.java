// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;

public class AlleleEffectExploration extends AlleleEffectThrottled
{
    public AlleleEffectExploration() {
        super("exploration", false, 80, true, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final List<EntityPlayer> players = AlleleEffect.getEntitiesInRange(genome, housing, EntityPlayer.class);
        for (final EntityPlayer player : players) {
            player.func_71023_q(2);
        }
        return storedData;
    }
}
