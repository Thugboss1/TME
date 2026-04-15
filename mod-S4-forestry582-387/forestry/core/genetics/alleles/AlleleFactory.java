// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.apiculture.genetics.alleles.AlleleFlowers;
import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IFlowerProvider;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleArea;
import net.minecraft.util.math.Vec3i;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IAlleleFactory;

public class AlleleFactory implements IAlleleFactory
{
    @Override
    public IAlleleFloat createFloat(final String modId, final String category, final String valueName, final float value, final boolean isDominant, final IChromosomeType... types) {
        final IAlleleFloat alleleFloat = new AlleleFloat(modId, category, valueName, value, isDominant);
        AlleleManager.alleleRegistry.registerAllele(alleleFloat, types);
        return alleleFloat;
    }
    
    @Override
    public IAlleleArea createArea(final String modId, final String category, final String valueName, final Vec3i value, final boolean isDominant, final IChromosomeType... types) {
        final IAlleleArea alleleArea = new AlleleArea(modId, category, valueName, value, isDominant);
        AlleleManager.alleleRegistry.registerAllele(alleleArea, types);
        return alleleArea;
    }
    
    @Override
    public IAlleleInteger createInteger(final String modId, final String category, final String valueName, final int value, final boolean isDominant, final IChromosomeType... types) {
        final IAlleleInteger alleleInteger = new AlleleInteger(modId, category, valueName, value, isDominant);
        AlleleManager.alleleRegistry.registerAllele(alleleInteger, types);
        return alleleInteger;
    }
    
    @Override
    public IAlleleBoolean createBoolean(final String modId, final String category, final boolean value, final boolean isDominant, final IChromosomeType... types) {
        final IAlleleBoolean alleleBoolean = new AlleleBoolean(modId, category, value, isDominant);
        AlleleManager.alleleRegistry.registerAllele(alleleBoolean, types);
        return alleleBoolean;
    }
    
    @Override
    public IAlleleFlowers createFlowers(final String modId, final String category, final String valueName, final IFlowerProvider value, final boolean isDominant, final IChromosomeType... types) {
        final IAlleleFlowers alleleFlowers = new AlleleFlowers(modId, category, valueName, value, isDominant);
        AlleleManager.alleleRegistry.registerAllele(alleleFlowers, types);
        return alleleFlowers;
    }
}
