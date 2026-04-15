// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.parser.distribution;

import javax.annotation.Nonnull;
import cofh.cofhworld.world.distribution.DistributionUniform;
import cofh.cofhworld.parser.variables.NumberData;
import cofh.cofhworld.world.distribution.Distribution;
import org.apache.logging.log4j.Logger;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;
import cofh.shade.com.typesafe.config.Config;
import cofh.cofhworld.parser.distribution.base.AbstractStoneDistParser;

public class DistParserUniform extends AbstractStoneDistParser
{
    private final String[] FIELDS;
    
    public DistParserUniform() {
        this.FIELDS = new String[] { "generator", "cluster-count", "min-height", "max-height" };
    }
    
    @Override
    public String[] getRequiredFields() {
        return this.FIELDS;
    }
    
    @Nonnull
    @Override
    protected Distribution getFeature(final String featureName, final Config genObject, final WorldGenerator gen, final INumberProvider numClusters, final boolean retrogen, final Logger log) {
        final INumberProvider minHeight = NumberData.parseNumberValue(genObject.getValue("min-height"));
        final INumberProvider maxHeight = NumberData.parseNumberValue(genObject.getValue("max-height"));
        return new DistributionUniform(featureName, gen, numClusters, minHeight, maxHeight, retrogen);
    }
}
