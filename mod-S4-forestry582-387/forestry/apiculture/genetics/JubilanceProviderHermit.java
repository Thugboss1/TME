// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import java.util.List;
import forestry.apiculture.genetics.alleles.AlleleEffect;
import net.minecraft.entity.EntityLiving;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IAlleleBeeSpecies;

public class JubilanceProviderHermit extends JubilanceDefault
{
    @Override
    public boolean isJubilant(final IAlleleBeeSpecies species, final IBeeGenome genome, final IBeeHousing housing) {
        final List<EntityLiving> list = AlleleEffect.getEntitiesInRange(genome, housing, EntityLiving.class);
        return list.size() <= 0;
    }
}
