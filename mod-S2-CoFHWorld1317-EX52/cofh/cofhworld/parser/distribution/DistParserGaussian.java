// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.distribution.DistributionGaussian;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.distribution.base.AbstractStoneDistParser;

public class DistParserGaussian extends AbstractStoneDistParser
{
    private final String[] FIELDS;
    
    public DistParserGaussian() {
        this.FIELDS = new String[] { "generator", "cluster-count", "center-height", "spread" };
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genData, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        final INumberProvider centerHeight = NumberData.parseNumberValue(genData.getValue("center-height"));
        final INumberProvider spread = NumberData.parseNumberValue(genData.getValue("spread"));
        final INumberProvider rolls = genData.hasPath("smoothness") ? NumberData.parseNumberValue(genData.getValue("smoothness")) : new ConstantProvider(2);
        return new DistributionGaussian(featureName, gen, numClusters, rolls, centerHeight, spread, retrogen);
    }
}
